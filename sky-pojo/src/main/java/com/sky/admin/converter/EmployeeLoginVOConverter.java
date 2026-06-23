package com.sky.admin.converter;

import com.sky.admin.entity.EmployeeEntity;
import com.sky.admin.vo.EmployeeLoginVO;
import com.sky.converter.BaseConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeLoginVOConverter extends BaseConverter<EmployeeEntity, EmployeeLoginVO> {
    // 指定不一致字段名映射
    @Mapping(source = "username", target = "userName")
    EmployeeLoginVO toTarget(EmployeeEntity entity);
}
