package com.lkt.tunnelFire.common.result;


/**
 * 错误码
 */
public enum ErrorCode {

    SUCCESS(200, "操作成功"),
    FAIL(500, "服务器异常"),
    LOGIN_ERROR(501, "用户名或密码错误"),
    REGISTER_ERROR(502, "用户名已存在"),
    OPERATION_FAIL(503, "操作失败"),
    PARAM_NOT_RIGHT(504, "参数不合法"),
    NO_PERMISSION(505, "没有权限"),
    NOT_LOGIN(506, "用户未登录"),
    FILE_PACKAGE_UPLOAD_SUCCESS(800,"文件切片上传成功"),
    FILE_UPLOAD_FINISH(801,"文件上传完成"),
    CUSTOMIZE(999,"自定义");

    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
