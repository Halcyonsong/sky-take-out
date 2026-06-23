package com.sky.admin.converter;

import com.sky.admin.entity.EmployeeEntity;
import com.sky.admin.vo.EmployeeVO;
import com.sky.converter.BaseConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeVoConverter extends BaseConverter<EmployeeEntity, EmployeeVO> {
}
