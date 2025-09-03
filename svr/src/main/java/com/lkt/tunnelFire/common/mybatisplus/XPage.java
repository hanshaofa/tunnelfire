package com.lkt.tunnelFire.common.mybatisplus;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class XPage<T> extends Page<T> {
    public XPage(long current, long size, String column, String order) {
        super(current, size, 0);
        List<OrderItem> orderItems = new ArrayList<>();
        OrderItem orderItem = new OrderItem();
        orderItems.add(orderItem);


        if (!StringUtils.isEmpty(column)) {
            orderItem.setAsc(true);
            orderItem.setColumn(column);
            if (!StringUtils.isEmpty(order)) {
                if ("desc".equals(order)) {
                    orderItem.setAsc(false);
                } else {
                    orderItem.setAsc(true);
                }
            }
            super.addOrder(orderItems);
        }

    }
}
