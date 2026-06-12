package com.sky.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sky.admin.converter.EmployeeDtoConverter;
import com.sky.admin.converter.EmployeeLoginVOConverter;
import com.sky.admin.converter.EmployeeVoConverter;
import com.sky.admin.dto.EmployeeDTO;
import com.sky.admin.dto.EmployeeLoginDTO;
import com.sky.admin.dto.EmployeePageQueryDTO;
import com.sky.admin.entity.Employee;
import com.sky.admin.vo.EmployeeLoginVO;
import com.sky.admin.vo.EmployeeVO;
import com.sky.exception.BusinessException;
import com.sky.mapper.EmployeeMapper;
import com.sky.pojo.PageResult;
import com.sky.service.EmployeeService;
import com.sky.service.impl.support.EmployeeWriteSupport;
import com.sky.utils.ThreadLocalUtil;
import com.sky.utils.context.UserContext;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Objects;

import static com.sky.constant.GlobalConstant.Message.*;
import static com.sky.constant.GlobalConstant.Password.DEFAULT_PASSWORD;
import static com.sky.constant.GlobalConstant.Status.DISABLE;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeMapper employeeMapper;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final EmployeeVoConverter employeeVoConverter;
    private final EmployeeLoginVOConverter employeeLoginVOConverter;
    private final EmployeeDtoConverter employeeDtoConverter;
    private final EmployeeWriteSupport employeeWriteSupport;


    public EmployeeLoginVO login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        LambdaQueryWrapper<Employee> lambdaWrapper = new LambdaQueryWrapper<>();
        lambdaWrapper.eq(Employee::getName, username);
        Employee employee = employeeMapper.selectOne(lambdaWrapper);
        if (employee == null){
            throw new BusinessException(ACCOUNT_NOT_FOUND);
        }

        //密码比对
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(employee.getPassword())) {
            //密码错误
            throw new BusinessException(PASSWORD_ERROR);
        }

        if (Objects.equals(employee.getStatus(), DISABLE)) {
            //账号被锁定
            throw new BusinessException(ACCOUNT_LOCKED);
        }

        //3、返回实体对象
        return employeeLoginVOConverter.toTarget(employee);
    }

    @Override
    public void save(EmployeeDTO employeeDTO) {
        Employee employee = employeeDtoConverter.toSource(employeeDTO);
        String hash = bCryptPasswordEncoder.encode(DEFAULT_PASSWORD);
        employee.setPassword(hash);
        UserContext userContext = ThreadLocalUtil.get();
        employee.setCreateUser(userContext.getUserId());
        employee.setUpdateUser(userContext.getUserId());
        employeeWriteSupport.addUser(employeeDTO);
    }

    @Override
    public PageResult<EmployeeVO> pageQuery(EmployeePageQueryDTO employeePageQueryDTO) {
        IPage<Employee> pageParam = new Page<>(employeePageQueryDTO.getPage(), employeePageQueryDTO.getPageSize());
        LambdaQueryWrapper<Employee> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Employee::getName, employeePageQueryDTO.getName());
        employeeMapper.selectPage(pageParam, wrapper);
        IPage<EmployeeVO> voPage = new Page<>(pageParam.getCurrent(), pageParam.getSize(), pageParam.getTotal());
        voPage.setRecords(employeeVoConverter.toTarget(pageParam.getRecords()));
        return PageResult.of(voPage);
    }

    @Override
    public void startOrStop(Integer status, Long id) {

    }

}
