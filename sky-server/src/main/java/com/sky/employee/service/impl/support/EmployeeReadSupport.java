package com.sky.employee.service.impl.support;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sky.admin.entity.EmployeeEntity;
import com.sky.employee.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeReadSupport {
    private final EmployeeMapper employeeMapper;

    // 内部使用，返回 Entity（含 password）
    public EmployeeEntity findEntityByName(String name) {
        LambdaQueryWrapper<EmployeeEntity> lqw = new LambdaQueryWrapper<>();
        lqw.eq(EmployeeEntity::getName, name);
        return employeeMapper.selectOne(lqw);
    }

    public EmployeeEntity findEntityByUserName(String userName) {
        LambdaQueryWrapper<EmployeeEntity> lqw = new LambdaQueryWrapper<>();
        lqw.eq(EmployeeEntity::getUsername, userName);
        return employeeMapper.selectOne(lqw);
    }

}
