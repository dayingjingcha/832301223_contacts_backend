package com.contact.common;

import lombok.Data;

/**
 * 全局统一响应格式
 * @param <T> 响应数据类型
 */
@Data
public class Result<T> {
    private int code; // 响应码：200=成功，500=失败
    private String msg; // 响应信息
    private T data; // 响应数据（泛型支持任意类型）

    // 成功响应（带数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 成功响应（无数据）
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 失败响应
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }
}