package com.sky.service.impl.support;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sky.admin.entity.Employee;
import com.sky.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeReadSupport {
    private final EmployeeMapper employeeMapper;

    // 内部使用，返回 Entity（含 password）
    public Employee findEntityByName(String name) {
        LambdaQueryWrapper<Employee> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Employee::getName, name);
        return employeeMapper.selectOne(lqw);
    }
    public Employee findEntityById(Long id) {
        LambdaQueryWrapper<Employee> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Employee::getId, id);
        return employeeMapper.selectOne(lqw);
    }
}
