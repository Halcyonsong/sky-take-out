package com.sky.employee.service;

import com.sky.admin.dto.EmployeeDTO;
import com.sky.admin.dto.EmployeeLoginDTO;
import com.sky.admin.dto.EmployeePageQueryDTO;
import com.sky.admin.vo.EmployeeLoginVO;
import com.sky.admin.vo.EmployeeVO;
import com.sky.pojo.PageResult;
import jakarta.servlet.http.HttpServletRequest;

public interface EmployeeService {

    EmployeeLoginVO login(EmployeeLoginDTO employeeLoginDTO);

    void logout(HttpServletRequest request);

    void save(EmployeeDTO employeeDTO);

    PageResult<EmployeeVO> pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    void startOrStop(Integer status, Long id);

    EmployeeVO getById(Long id);

    void update(EmployeeDTO employeeDTO);
}
