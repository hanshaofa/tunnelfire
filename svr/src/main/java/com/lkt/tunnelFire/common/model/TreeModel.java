package com.lkt.tunnelFire.common.model;

import java.util.List;

/**
 * 树形
 *
 * @author Tango
 * @since 2020/11/11
 */
public interface TreeModel<T> {

    /**
     * 主键id
     *
     * @return
     */
    Integer getId();

    /**
     * 父id
     *
     * @return
     */
    Integer getParentId();

    /**
     * 设置子数据集
     *
     * @param children
     * @return
     */
    T setChildren(List<T> children);
}
