package com.sky.category.converter;

import com.sky.category.entity.CategoryEntity;
import com.sky.category.dto.CategoryDTO;
import com.sky.converter.BaseConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryDtoConverter extends BaseConverter<CategoryEntity,CategoryDTO> {
}
