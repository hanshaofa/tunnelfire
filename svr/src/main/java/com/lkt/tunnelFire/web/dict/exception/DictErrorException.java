package com.lkt.tunnelFire.web.dict.exception;

import com.lkt.tunnelFire.common.exception.BaseException;
import com.lkt.tunnelFire.web.dict.result.DictExceptionEnum;

public class DictErrorException  extends BaseException {
    public DictErrorException(Integer code, String msg) {
        super(code, msg);
    }

    public DictErrorException(DictExceptionEnum e) {
        super(e.getCode(), e.getMsg());
    }
}
