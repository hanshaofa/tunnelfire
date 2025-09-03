package com.lkt.tunnelFire.web.dict.exception;

import com.lkt.tunnelFire.common.result.BizErrWrapper;

public enum DictExcEnum {
    DICT_NOT_EXIST(new BizErrWrapper(2001,"该字典不存在")),
    DICT_ITEM_EXIST(new BizErrWrapper(2002,"同名字典项已经存在")),
    DICT_CODE_EXIST(new BizErrWrapper(2004,"同编码字典项已经存在")),
    DICT_ITEM_NOT_EXIST(new BizErrWrapper(2003,"该字典项不存在")),
    DICT_ITEM_CHILDREN_EXIST(new BizErrWrapper(2005,"该字典项存在子级"));

    private BizErrWrapper wrapper;

    DictExcEnum(BizErrWrapper wrapper) {

        this.wrapper = wrapper;
    }

    public BizErrWrapper getWrapper() {
        return wrapper;
    }

    public void setWrapper(BizErrWrapper wrapper) {
        this.wrapper = wrapper;
    }
}
