package com.lkt.tunnelFire.common.model;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author：dcy
 * @Description: 分页类
 * @Date: 2020/11/26 8:33
 */
@Data
public class PageModel {

    @ApiModelProperty(value = "当前页面", notes = "默认1", example = "1")
    private long current = 1;

    @ApiModelProperty(value = "每页显示条数", notes = "默认30", example = "30")
    private long size = 30;

    @ApiModelProperty(value = "排序字段", notes = "对于model字段")
    private String sort;

    @ApiModelProperty(value = "排序类型", notes = "asc 或者 desc", allowableValues = "asc,desc")
    private String order;

    /**
     * 自定义分页条数
     *
     * @param start 开始条数
     * @param limit 每一页条数
     * @param clazz 实体类.class
     * @param <T>   实体类
     * @return IPage<T>
     */
    public static <T> IPage<T> getModelIPage(Integer start, Integer limit, Class<T> clazz) {
        PageModel pageModel = new PageModel();
        pageModel.setCurrent(start);
        pageModel.setSize(limit);
        return new Page<T>(pageModel.getCurrent(), pageModel.getSize());
    }

    /**
     * 默认分页条数
     *
     * @param clazz 实体类.class
     * @param <T>   实体类
     * @return IPage<T>
     */
    public static <T> IPage<T> getModelIPage(Class<T> clazz) {
        PageModel pageModel = new PageModel();
        return new Page<T>(pageModel.getCurrent(), pageModel.getSize());
    }

    /**
     * 默认分页条数
     *
     * @param pageModel 分页model
     * @param clazz     实体类.class
     * @param <T>       实体类
     * @return IPage<T>
     */
    public static <T> IPage<T> getModelIPage(PageModel pageModel, Class<T> clazz) {
        if (ObjectUtil.isEmpty(pageModel)) {
            pageModel = new PageModel();
        }
        return new Page<T>(pageModel.getCurrent(), pageModel.getSize());
    }

}
