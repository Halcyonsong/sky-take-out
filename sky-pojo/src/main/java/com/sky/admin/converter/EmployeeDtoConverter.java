package com.sky.admin.converter;

import com.sky.admin.dto.EmployeeDTO;
import com.sky.admin.entity.Employee;
import com.sky.converter.BaseConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeDtoConverter extends BaseConverter<Employee,EmployeeDTO> {
}
