package com.sky.employee.service.impl.support;

import com.sky.admin.converter.EmployeeDtoConverter;
import com.sky.admin.dto.EmployeeDTO;
import com.sky.admin.entity.EmployeeEntity;
import com.sky.exception.BusinessException;
import com.sky.employee.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.sky.constant.GlobalConstant.Password.DEFAULT_PASSWORD;

@Service
@RequiredArgsConstructor
public class EmployeeWriteSupport {

    private final EmployeeMapper employeeMapper;
    private final EmployeeReadSupport employeeReadSupport;
    private final EmployeeDtoConverter employeeDtoConverter;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Transactional
    public void addUser(EmployeeDTO employeeDTO) {
        if (employeeReadSupport.findEntityByName(employeeDTO.getUsername()) != null) {
            throw new BusinessException( "该用户名已被占用");
        }
        EmployeeEntity employeeEntity = employeeDtoConverter.toSource(employeeDTO);
        String hash = bCryptPasswordEncoder.encode(DEFAULT_PASSWORD);
        employeeEntity.setPassword(hash);
        try {
            employeeMapper.insert(employeeEntity);
        } catch (DuplicateKeyException e) {
            // 兜底处理：防止并发导致的数据库唯一键冲突
            throw new BusinessException("该用户名已被占用");
        }
    }

}
