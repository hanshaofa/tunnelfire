package com.lkt.tunnelFire.web.user.comm;

import com.lkt.tunnelFire.common.result.BizErrWrapper;

public enum RoleExcEnum {
    SAME_NAME_EXIST(new BizErrWrapper(5001, "同名的角色已经存在")),
    SAME_CODE_EXIST(new BizErrWrapper(5002, "相同编码的角色已经存在"));

    private BizErrWrapper wrapper;

    RoleExcEnum(BizErrWrapper wrapper) {

        this.wrapper = wrapper;
    }

    public BizErrWrapper getWrapper() {
        return wrapper;
    }

    public void setWrapper(BizErrWrapper wrapper) {
        this.wrapper = wrapper;
    }
}
