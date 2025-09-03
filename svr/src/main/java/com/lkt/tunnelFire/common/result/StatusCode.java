package com.lkt.tunnelFire.common.result;


/**
 * 结果提示枚举
 *
 * @author:ytj
 */
public enum StatusCode {

    SUCCESS(200, "操作成功"),
    FAIL(500, "服务器异常"),
    LOGIN_ERROR(401, "用户名或密码错误"),
    REGISTER_ERROR(502, "用户名已存在"),
    OPERATION_FAIL(503, "操作失败"),
    PARAM_NOT_RIGHT(504, "参数不合法"),
    NO_PERMISSION(666, "没有权限"),
    NOT_LOGIN(506, "用户未登录"),
    ACCESS_DENY(777, "访问被拒绝,"),
    CUSTOMIZE(999, "自定义");

    private int code;
    private String message;

    StatusCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
