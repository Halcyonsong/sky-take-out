package com.sky.category.converter;

import com.sky.category.entity.CategoryEntity;
import com.sky.category.vo.CategoryVO;
import com.sky.converter.BaseConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryVoConverter extends BaseConverter<CategoryEntity, CategoryVO> {
}
