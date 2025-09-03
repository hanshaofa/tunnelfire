package com.lkt.tunnelFire.web.user.comm;

import static com.lkt.tunnelFire.constant.BaseConstants.*;

public enum UserManageErrorEnum {
    USER_NOT_EXIST(1001,USER_NOT_EXIST_ERROR),
    USER_PASSWORD_VALID(1002,USER_PASSWORD_ERROR),
    CHECK_KEY_VALID(1003,USER_CHECK_CODE_ERROR),
    SAME_PASSWORD(1004,SAME_PASSWORD_ERROR),
    SAME_ACCOUNT_ERROR(1005,"系统用户账号重复"),
    USER_ACCOUNT_LOCKED(1007,"系统用户账号已锁定"),
    USER_FREEZE_ERROR(1006,"系统用户账号已冻结"),
    ORDINARY_USER_NOT_LOGIN(1008,"普通用户无法使用手持机"),
    ;

    private final int code;
    private final String message;
    UserManageErrorEnum(int code, String message) {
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
