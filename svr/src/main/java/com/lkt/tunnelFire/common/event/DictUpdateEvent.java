package com.lkt.tunnelFire.common.event;

/**
 * 系统字典改变事件
 */

public class DictUpdateEvent  {
    /**
     * 字典类型
     */
    private Integer dictId;



    public DictUpdateEvent(Integer dictId) {
        this.dictId=dictId;
    }

    public Integer getDictId() {
        return dictId;
    }
}
