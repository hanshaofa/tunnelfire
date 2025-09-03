package com.lkt.tunnelFire.web.dict.result;


public enum DictExceptionEnum {
    DICT_NOT_EXIST(2001,"该字典已不存在");
    private Integer code;
    private String msg;

    DictExceptionEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
