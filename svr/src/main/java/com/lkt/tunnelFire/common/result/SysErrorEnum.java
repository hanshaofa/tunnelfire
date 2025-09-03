package com.lkt.tunnelFire.common.result;

public enum SysErrorEnum {
    SUCCESS(0, "成功"),
    FAIL(-1, "失败"),
    INNER_ERROR(500, "服务器内部错误"),
    LOGIN_ERROR(401, "用户认证失败,请重新登录!"),
    KICK_OUT_ERROR(402, "token已被踢下线"),
    SIGN_ERROR(403, "参数校验不过请检查sign！"),
    PARAM_VALID(503, "参数非法请检查必填字段！"),
    DATABASE_OPERATION_FAILED(504, "数据库操作失败"),
    PERMISSION_DENIED(601,"对不起，您没有权限访问，请联系管理员！"),
    FILE_UPLOAD_ERROR(701,"文件上传失败");
    private final int code;
    private final String message;
    SysErrorEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

}
