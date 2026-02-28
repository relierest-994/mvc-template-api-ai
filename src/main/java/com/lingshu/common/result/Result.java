package com.lingshu.common.result;

import lombok.Data;

@Data
public class Result<T> {

    private Integer code;    // 200-成功, 500-业务异常, 401-未授权
    private String msg;      // 提示消息
    private T data;          // 数据主体

    // 成功响应
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success(String msg, T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    // 业务异常响应
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    // 未授权响应
    public static <T> Result<T> unauth() {
        Result<T> result = new Result<>();
        result.setCode(401);
        result.setMsg("未授权");
        return result;
    }

}