package com.sky.constant;

/**
 * 全局统一常量类
 */
public interface GlobalConstant {

    /**
     * 状态常量
     */
    interface Status {
        Integer ENABLE = 1;  // 启用
        Integer DISABLE = 0; // 禁用
    }

    /**
     * 密码相关常量
     */
    interface Password {
        String DEFAULT_PASSWORD = "123456"; // 默认密码
    }

    /**
     * JWT Claims 字段名常量
     */
    interface JwtClaims {
        String EMP_ID = "empId";     // 员工ID
        String EMP_USERNAME = "empUserName";     // 员工username
        String EMP_NAME = "empName";     // 员工name

        String USER_ID = "userId";   // 微信用户ID
        String PHONE = "phone";      // 手机号
        String USERNAME = "username";// 用户名
        String NAME = "name";        // 姓名
    }

    /**
     * 提示信息常量 (其实大部分建议移入 ResultCodeEnum, 这里保留是为了兼容有些不报错只是传参的地方)
     */
    interface Message {
        String PASSWORD_ERROR = "密码错误";
        String ACCOUNT_NOT_FOUND = "账号不存在";
        String ACCOUNT_LOCKED = "账号被锁定";
        String TOKEN_ERROR = "Token 无效或已过期";
        String UNKNOWN_ERROR = "未知错误";
        String USER_NOT_LOGIN = "用户未登录";
        String ALREADY_EXIST = "用户已存在";
        String CATEGORY_BE_RELATED_BY_SETMEAL = "当前分类关联了套餐,不能删除";
        String CATEGORY_BE_RELATED_BY_DISH = "当前分类关联了菜品,不能删除";
        String SHOPPING_CART_IS_NULL = "购物车数据为空，不能下单";
        String ADDRESS_BOOK_IS_NULL = "用户地址为空，不能下单";
        String LOGIN_FAILED = "登录失败";
        String UPLOAD_FAILED = "文件上传失败";
        String SETMEAL_ENABLE_FAILED = "套餐内包含未启售菜品，无法启售";
        String PASSWORD_EDIT_FAILED = "密码修改失败";
        String DISH_ON_SALE = "起售中的菜品不能删除";
        String SETMEAL_ON_SALE = "起售中的套餐不能删除";
        String DISH_BE_RELATED_BY_SETMEAL = "当前菜品关联了套餐,不能删除";
        String ORDER_STATUS_ERROR = "订单状态错误";
        String ORDER_NOT_FOUND = "订单不存在";
    }

}