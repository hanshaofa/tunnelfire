package com.lkt.tunnelFire.common.result;

import lombok.Data;

@Data
public class BizErrWrapper {
    private Integer code;

    private String msg;

    public BizErrWrapper(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
