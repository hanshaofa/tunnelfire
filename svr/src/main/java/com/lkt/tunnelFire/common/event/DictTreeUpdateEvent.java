package com.lkt.tunnelFire.common.event;

public class DictTreeUpdateEvent {

    /**
     * 字典类型
     */
    private String code;

    public DictTreeUpdateEvent(String code) {
        this.code=code;
    }

    public String getCode() {
        return code;
    }
}
