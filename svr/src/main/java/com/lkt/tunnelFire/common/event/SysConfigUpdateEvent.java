package com.lkt.tunnelFire.common.event;

public class SysConfigUpdateEvent {

    /**
     * 字典类型
     */
    private String type;

    public SysConfigUpdateEvent(String type) {
        this.type=type;
    }

    public String getType() {
        return type;
    }
}
