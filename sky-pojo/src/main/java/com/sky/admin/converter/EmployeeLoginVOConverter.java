package com.sky.admin.converter;

import com.sky.admin.entity.Employee;
import com.sky.admin.vo.EmployeeLoginVO;
import com.sky.converter.BaseConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeLoginVOConverter extends BaseConverter<Employee, EmployeeLoginVO> {
}
