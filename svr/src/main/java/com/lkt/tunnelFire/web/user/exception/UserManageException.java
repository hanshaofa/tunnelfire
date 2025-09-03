package com.lkt.tunnelFire.web.user.exception;

import com.lkt.tunnelFire.common.exception.BaseException;
import com.lkt.tunnelFire.web.user.comm.UserManageErrorEnum;

public class UserManageException extends BaseException {
    public UserManageException(UserManageErrorEnum errorEnum) {
        super(errorEnum.getCode(), errorEnum.getMessage());
    }
}
