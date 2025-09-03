package com.lkt.tunnelFire.web.syslog.enums;

public enum ModuleEnum {
    LOGIN(0, "用户登录"),
    SYS_SETTING(1, "系统设置"),
    DEVICE_MANAGER(2, "装备管理"),
    STOCK_MANAGER(3, "仓库管理"),
    SPARE_MANAGER(5, "物料管理"),
    SPECIAL_MANAGER(6, "特殊物料管理"),
    ARCHIVES_MANAGER(6, "档案管理");
    private Integer type;
    private String name;

    ModuleEnum(Integer type, String name) {
        this.type = type;
        this.name = name;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
