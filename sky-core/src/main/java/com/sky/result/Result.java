package com.sky.result;

import com.sky.enums.ResultCodeEnum;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Result<T> {

    private Integer code;
    private String msg;
    private T data;
    private LocalDateTime timestamp; // 新增：响应时间戳

    // 私有构建方法
    private static <T> Result<T> build(Integer code, String message, T data) {
        return new Result<>(code, message, data, LocalDateTime.now());
    }


    public static <T> Result<T> success() {
        return build(ResultCodeEnum.SUCCESS.getCode(), ResultCodeEnum.SUCCESS.getMessage(), null);
    }

    public static <T> Result<T> success(T data) {
        return build(ResultCodeEnum.SUCCESS.getCode(), ResultCodeEnum.SUCCESS.getMessage(), data);
    }

    public static <T> Result<T> success(String message, T data) {
        return build(ResultCodeEnum.SUCCESS.getCode(), message, data);
    }


    public static <T> Result<T> error(String message) {
        return build(ResultCodeEnum.ERROR.getCode(), message, null);
    }

    public static <T> Result<T> error(String message, T data) {
        return build(ResultCodeEnum.ERROR.getCode(), message, data);
    }
}

