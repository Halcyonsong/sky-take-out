package com.sky.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCodeEnum {

    // 基础状态
    SUCCESS(1, "成功"),
    ERROR(0, "失败"),

    // 员工登录与账号相关
    PASSWORD_ERROR(0, "密码错误"),
    ACCOUNT_NOT_FOUND(0, "账号不存在"),
    ACCOUNT_LOCKED(0, "账号被锁定"),
    UNKNOWN_ERROR(0, "未知错误"),
    USER_NOT_LOGIN(0, "用户未登录"),
    LOGIN_FAILED(0, "登录失败"),
    PASSWORD_EDIT_FAILED(0, "密码修改失败"),

    // 业务逻辑限制相关
    ALREADY_EXISTS(0, "已存在"),
    CATEGORY_BE_RELATED_BY_SETMEAL(0, "当前分类关联了套餐,不能删除"),
    CATEGORY_BE_RELATED_BY_DISH(0, "当前分类关联了菜品,不能删除"),
    SHOPPING_CART_IS_NULL(0, "购物车数据为空，不能下单"),
    ADDRESS_BOOK_IS_NULL(0, "用户地址为空，不能下单"),
    DISH_ON_SALE(0, "起售中的菜品不能删除"),
    SETMEAL_ON_SALE(0, "起售中的套餐不能删除"),
    DISH_BE_RELATED_BY_SETMEAL(0, "当前菜品关联了套餐,不能删除"),
    ORDER_STATUS_ERROR(0, "订单状态错误"),
    ORDER_NOT_FOUND(0, "订单不存在");

    private final Integer code;
    private final String message;

}
