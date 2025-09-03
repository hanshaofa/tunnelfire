package com.lkt.tunnelFire.common.event;

/**
 * 系统字典改变事件
 */

public class OrgUpdateEvent {
    /**
     * 字典类型
     */
    private Integer id;



    public OrgUpdateEvent(Integer id) {
        this.id=id;
    }

    public Integer getId() {
        return id;
    }
}
