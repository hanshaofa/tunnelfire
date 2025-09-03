package com.lkt.tunnelFire.web.common.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class PageResultVO<T> {
    private Long total;
    private List<T> list;

    public PageResultVO() {
        this.total = 0L;
        this.list = new ArrayList<>();
    }
}
