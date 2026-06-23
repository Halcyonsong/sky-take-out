package com.sky.employee.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sky.admin.converter.EmployeeDtoConverter;
import com.sky.admin.converter.EmployeeLoginVOConverter;
import com.sky.admin.converter.EmployeeVoConverter;
import com.sky.admin.dto.EmployeeDTO;
import com.sky.admin.dto.EmployeeLoginDTO;
import com.sky.admin.dto.EmployeePageQueryDTO;
import com.sky.admin.entity.EmployeeEntity;
import com.sky.admin.vo.EmployeeLoginVO;
import com.sky.admin.vo.EmployeeVO;
import com.sky.enums.ResultCodeEnum;
import com.sky.exception.BusinessException;
import com.sky.employee.mapper.EmployeeMapper;
import com.sky.pojo.PageResult;
import com.sky.properties.JwtProperties;
import com.sky.employee.service.EmployeeService;
import com.sky.employee.service.impl.support.EmployeeReadSupport;
import com.sky.employee.service.impl.support.EmployeeWriteSupport;
import com.sky.utils.CommonCacheService;
import com.sky.utils.JwtUtil;
import com.sky.employee.rediskey.EmployeeIdCacheKey;
import com.sky.utils.rediskey.TokenCacheKey;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import static com.sky.constant.GlobalConstant.JwtClaims.*;
import static com.sky.constant.GlobalConstant.Message.*;
import static com.sky.constant.GlobalConstant.Status.DISABLE;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeMapper employeeMapper;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final EmployeeVoConverter employeeVoConverter;
    private final EmployeeLoginVOConverter employeeLoginVOConverter;
    private final EmployeeDtoConverter employeeDtoConverter;
    private final EmployeeWriteSupport employeeWriteSupport;
    private final CommonCacheService commonCacheService;
    private final EmployeeIdCacheKey employeeIdCacheKey;
    private final EmployeeReadSupport employeeReadSupport;
    private final StringRedisTemplate stringRedisTemplate;
    private final JwtUtil jwtUtil;
    private final JwtProperties jwtProperties;
    private final TokenCacheKey tokenCacheKey;


    public EmployeeLoginVO login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        EmployeeEntity employeeEntity =employeeReadSupport.findEntityByUserName(username);
        if (employeeEntity == null){
            throw new BusinessException(ACCOUNT_NOT_FOUND);
        }
        //密码比对
        if (!bCryptPasswordEncoder.matches(password, employeeEntity.getPassword())){ //验证密码
            throw new BusinessException(ResultCodeEnum.PASSWORD_ERROR.getMessage());
        }
        if (Objects.equals(employeeEntity.getStatus(), DISABLE)) {
            //账号被锁定
            throw new BusinessException(ACCOUNT_LOCKED);
        }
        EmployeeLoginVO employeeLoginVO = employeeLoginVOConverter.toTarget(employeeEntity);
        // 生成 Token
        Map<String, Object> claims = new HashMap<>();
        claims.put(EMP_ID, employeeEntity.getId());
        claims.put(EMP_USERNAME, employeeEntity.getUsername());
        claims.put(EMP_NAME,employeeEntity.getName());
        String token = jwtUtil.genToken(claims);
        // 把 Token 存进 Redis 里
        stringRedisTemplate.opsForValue().set(tokenCacheKey.getKey(token), "", jwtProperties.getAdminTtl(), TimeUnit.MILLISECONDS);
        employeeLoginVO.setToken(token);
        return employeeLoginVO;
    }

    @Override
    public void logout(HttpServletRequest request) {
        String token = request.getHeader(jwtProperties.getAdminTokenName());
        if (token != null) {
            // 从 Redis 删除 Token
            stringRedisTemplate.delete(tokenCacheKey.getKey(token));
        }
    }

    @Override
    public void save(EmployeeDTO employeeDTO) {
        employeeWriteSupport.addUser(employeeDTO);
    }

    @Override
    public PageResult<EmployeeVO> pageQuery(EmployeePageQueryDTO employeePageQueryDTO) {
        IPage<EmployeeEntity> pageParam = new Page<>(employeePageQueryDTO.getPage(), employeePageQueryDTO.getPageSize());
        LambdaQueryWrapper<EmployeeEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(
                StringUtils.hasText(employeePageQueryDTO.getName()),
                EmployeeEntity::getName,
                employeePageQueryDTO.getName()
        );
        employeeMapper.selectPage(pageParam, wrapper);
        IPage<EmployeeVO> voPage = new Page<>(pageParam.getCurrent(), pageParam.getSize(), pageParam.getTotal());
        voPage.setRecords(employeeVoConverter.toTarget(pageParam.getRecords()));
        return PageResult.of(voPage);
    }

    @Override
    public void startOrStop(Integer status, Long id) {
        EmployeeEntity employeeEntity = new EmployeeEntity();
        employeeEntity.setId(id);
        employeeEntity.setStatus(status);
        employeeMapper.updateById(employeeEntity);
        commonCacheService.deleteCache(employeeIdCacheKey.getKey(id));
    }

    @Override
    public EmployeeVO getById(Long id) {
        return commonCacheService.getWithCache(
                employeeIdCacheKey.getKey(id),      // Key前缀
                EmployeeVO.class,      // 返回类型
                () -> {            // Lambda表达式：告诉它怎么查库并转换
                    EmployeeEntity entity = employeeMapper.selectById(id);
                    return entity == null ? null : employeeVoConverter.toTarget(entity);
                }
        );
    }

    @Override
    public void update(EmployeeDTO employeeDTO) {
        if (employeeMapper.selectById(employeeDTO.getId())==null){
            log.info("用户不存在，修改操作失败");
            throw new BusinessException(ResultCodeEnum.ACCOUNT_NOT_FOUND.getMessage());
        }
        EmployeeEntity employeeEntity = employeeDtoConverter.toSource(employeeDTO);
        int rows = employeeMapper.updateById(employeeEntity);
        if (rows == 0) {
            log.warn("更新用户受影响行数为0，ID: {}, DTO: {}", employeeDTO.getId(), employeeDTO);
            throw new BusinessException(ResultCodeEnum.ERROR.getMessage());
        }
        Long employeeDTOId = employeeDTO.getId();
        commonCacheService.deleteCache(employeeIdCacheKey.getKey(employeeDTOId));
    }

}
