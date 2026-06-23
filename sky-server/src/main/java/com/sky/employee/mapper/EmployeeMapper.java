package com.sky.employee.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sky.admin.entity.EmployeeEntity;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface EmployeeMapper extends BaseMapper<EmployeeEntity> {

}
