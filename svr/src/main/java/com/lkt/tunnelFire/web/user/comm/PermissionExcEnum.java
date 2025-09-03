package com.lkt.tunnelFire.web.user.comm;

import com.lkt.tunnelFire.common.result.BizErrWrapper;

public enum PermissionExcEnum {
    MENU_PATH_IS_NULL(new BizErrWrapper(3001,"菜单路径不能为空")),

    MENU_COMPONENT_IS_NULL(new BizErrWrapper(3002,"前端组件不能为空")),
    MENU_PARENT_IS_NULL(new BizErrWrapper(3003,"上级菜单不能为空")),
    MENU_CHILDREN_NOT_NULL(new BizErrWrapper(3003,"该菜单下级菜单，不能删除")),
    MENU_NOT_EXIST_NULL(new BizErrWrapper(3004,"菜单不存在"));


    private BizErrWrapper wrapper;

    PermissionExcEnum(BizErrWrapper wrapper) {

        this.wrapper = wrapper;
    }

    public BizErrWrapper getWrapper() {
        return wrapper;
    }

    public void setWrapper(BizErrWrapper wrapper) {
        this.wrapper = wrapper;
    }

}
