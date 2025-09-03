package com.lkt.tunnelFire.common.exception;

import com.lkt.tunnelFire.common.result.SysErrorEnum;

public class SysException extends BaseException {
    public SysException(SysErrorEnum e) {
        super(e.getCode(), e.getMessage());
    }

    public SysException(int code,String msg){
        super(code, msg);
    }
}
