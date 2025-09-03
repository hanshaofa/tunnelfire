package com.lkt.tunnelFire.common.exception;

import com.lkt.tunnelFire.common.result.BizErrWrapper;

public class BizException extends BaseException{
    public BizException(BizErrWrapper b) {
        super(b.getCode(), b.getMsg());
    }
}
