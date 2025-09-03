package com.lkt.tunnelFire.web.common.exception;

import com.lkt.tunnelFire.common.result.BizErrWrapper;

public enum CommonExcEnum {
    TEMPLATE_NO_EXIST(new BizErrWrapper(9001, "未找到匹配的模板")),
    EXCEL_CONTENT_OVER(new BizErrWrapper(9002, "导入数据请小于1000条")),
    EXCEL_CONTENT_NULL(new BizErrWrapper(9003, "导入数据为空"));


    private BizErrWrapper wrapper;

    CommonExcEnum(BizErrWrapper wrapper) {

        this.wrapper = wrapper;
    }

    public BizErrWrapper getWrapper() {
        return wrapper;
    }

    public void setWrapper(BizErrWrapper wrapper) {
        this.wrapper = wrapper;
    }
}
