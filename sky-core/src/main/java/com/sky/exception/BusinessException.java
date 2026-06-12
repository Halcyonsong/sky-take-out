package com.sky.exception;

import com.sky.enums.ResultCodeEnum;
import lombok.Getter;

/**
 * 统一业务异常类
 */
@Getter
public class BusinessException extends RuntimeException {
    private final Integer code;

    public BusinessException(String message) {
        super(message);
        this.code = ResultCodeEnum.ERROR.getCode();
    }

}