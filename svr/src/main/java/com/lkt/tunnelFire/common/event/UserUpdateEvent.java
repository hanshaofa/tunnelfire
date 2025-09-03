package com.lkt.tunnelFire.common.event;

/**
 * 用户信息改变事件
 */

public class UserUpdateEvent {
    /**
     * 字典类型
     */
    private Integer userId;



    public UserUpdateEvent(Integer userId) {
        this.userId=userId;
    }

    public Integer getUserId() {
        return userId;
    }
}
