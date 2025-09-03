package com.lkt.tunnelFire.web.user.comm;

import com.lkt.tunnelFire.common.result.BizErrWrapper;

public enum OrgExcEnum {
    SAME_ORG_EXIST(new BizErrWrapper(4001,"同名机构已经存在")),
    ORG_CHILDREN_NOT_NULL(new BizErrWrapper(4002,"该机构的存在下级机构不能删除"));

    private BizErrWrapper wrapper;

    OrgExcEnum(BizErrWrapper wrapper) {

        this.wrapper = wrapper;
    }

    public BizErrWrapper getWrapper() {
        return wrapper;
    }

    public void setWrapper(BizErrWrapper wrapper) {
        this.wrapper = wrapper;
    }
}
