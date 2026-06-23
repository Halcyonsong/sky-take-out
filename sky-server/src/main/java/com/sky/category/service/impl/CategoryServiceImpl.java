package com.sky.category.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sky.category.converter.CategoryDtoConverter;
import com.sky.category.converter.CategoryVoConverter;
import com.sky.category.entity.CategoryEntity;
import com.sky.category.dto.CategoryDTO;
import com.sky.category.dto.CategoryPageQueryDTO;
import com.sky.category.mapper.CategoryMapper;
import com.sky.category.service.CategoryService;
import com.sky.category.vo.CategoryVO;
import com.sky.dish.mapper.DishMapper;
import com.sky.exception.BusinessException;
import com.sky.pojo.PageResult;
import com.sky.setmeal.mapper.SetmealMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

import static com.sky.constant.GlobalConstant.Message.CATEGORY_BE_RELATED_BY_DISH;
import static com.sky.constant.GlobalConstant.Message.CATEGORY_BE_RELATED_BY_SETMEAL;
import static com.sky.constant.GlobalConstant.Status.DISABLE;

/**
 * 分类业务层
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final DishMapper dishMapper;
    private final SetmealMapper setmealMapper;
    private final CategoryDtoConverter categoryDtoConverter;
    private final CategoryVoConverter categoryVoConverter;

    @Override
    public void save(CategoryDTO categoryDTO) {
        CategoryEntity categoryEntity = categoryDtoConverter.toSource(categoryDTO);
        //分类状态默认为禁用状态0
        categoryEntity.setStatus(DISABLE);
        categoryMapper.insert(categoryEntity);
    }

    @Override
    public PageResult<CategoryVO> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO) {
        IPage<CategoryEntity> pageParam = new Page<>(categoryPageQueryDTO.getPage(),categoryPageQueryDTO.getPageSize());
        LambdaQueryWrapper<CategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(categoryPageQueryDTO.getName()),
                CategoryEntity::getName,categoryPageQueryDTO.getName());
        wrapper.like(StringUtils.hasText(categoryPageQueryDTO.getName()),
                CategoryEntity::getType,categoryPageQueryDTO.getType());
        categoryMapper.selectPage(pageParam, wrapper);
        IPage<CategoryVO> voPage = new Page<>(pageParam.getCurrent(), pageParam.getSize(), pageParam.getTotal());
        voPage.setRecords(categoryVoConverter.toTarget(pageParam.getRecords()));
        return PageResult.of(voPage);
    }

    @Override
    public void deleteById(Long id) {
        //查询当前分类是否关联了菜品，如果关联了就抛出业务异常
        Integer count = dishMapper.countByCategoryId(id);
        if(count > 0){
            //当前分类下有菜品，不能删除
            throw new BusinessException(CATEGORY_BE_RELATED_BY_DISH);
        }
        //查询当前分类是否关联了套餐，如果关联了就抛出业务异常
        count = setmealMapper.countByCategoryId(id);
        if(count > 0){
            //当前分类下有菜品，不能删除
            throw new BusinessException(CATEGORY_BE_RELATED_BY_SETMEAL);
        }
        //删除分类数据
        categoryMapper.deleteById(id);
    }

    @Override
    public void update(CategoryDTO categoryDTO) {
        CategoryEntity categoryEntity = categoryDtoConverter.toSource(categoryDTO);
        categoryMapper.updateById(categoryEntity);
    }

    @Override
    public void startOrStop(Integer status, Long id) {
        CategoryEntity categoryEntity = CategoryEntity.builder()
                .id(id)
                .status(status)
                .build();
        categoryMapper.updateById(categoryEntity);
    }

    @Override
    public List<CategoryEntity> list(Integer type) {
        return null;
    }
}
