package com.sky.category.service;

import com.sky.category.entity.CategoryEntity;
import com.sky.category.dto.CategoryDTO;
import com.sky.category.dto.CategoryPageQueryDTO;
import com.sky.pojo.PageResult;

import java.util.List;

public interface CategoryService {

    void save(CategoryDTO categoryDTO);

    PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    void deleteById(Long id);

    void update(CategoryDTO categoryDTO);

    void startOrStop(Integer status, Long id);

    List<CategoryEntity> list(Integer type);
}
