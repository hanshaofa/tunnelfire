package com.lkt.tunnelFire.common.result;

import lombok.Data;

/**
 * 请求结果封装
 */
@Data
public class Result<T> {
    private int code;
    private String msg;
    private T data;

    public Result() {
    }

    public Result(int code, String message) {
        this.code = code;
        this.msg = message;
    }

    /**
     * 成功
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<T>();
        result.setCode(SysErrorEnum.SUCCESS.getCode());
        result.setMsg(SysErrorEnum.SUCCESS.getMessage());
        result.setData(data);
        return result;
    }

    /**
     * 失败
     */
    public static <T> Result<T> error(int code, String message) {
        Result<T> result = new Result<T>();
        result.setCode(code);
        result.setMsg(message);
        return result;
    }

    /**
     * 按照枚举类别生成结果
     */
    public static <T> Result<T> error(SysErrorEnum msgEnum) {
        Result<T> result = new Result<T>();
        result.setCode(msgEnum.getCode());
        result.setMsg(msgEnum.getMessage());
        return result;
    }
}

