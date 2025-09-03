package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@ApiModel(description = "菜单信息")
@Data
public class MenuVO {

    @ApiModelProperty("修改操作时必传")
    private Integer id;

    @ApiModelProperty("菜单类别 1.一级菜单 2.子菜单 3.按钮/权限")
    @NotNull(message = "type为必填项")
    private String type;

    @ApiModelProperty("菜单名称 200")
    @NotNull(message = "name为必填项")
    private  String name;

    @ApiModelProperty("菜单路径 200")
    private  String path;

    @ApiModelProperty("前端组件 90")
    private  String component;

    @ApiModelProperty("菜单图标 200")
    private  String icon;

    @ApiModelProperty("排序")
    private  Integer sortNo;

    @ApiModelProperty("是否路由菜单 1.是 0.否")
    private  boolean route;

    @ApiModelProperty("隐藏路由 1.是 0.否")
    private  boolean hidden;

    @ApiModelProperty("是否缓存路由 1.是 0.否")
    private  boolean keepAlive;

    @ApiModelProperty("聚合路由 1.是 0.否")
    private  boolean alwaysShow;

    @ApiModelProperty("上级菜单")
    private  Integer parentId;

    @ApiModelProperty("默认跳转地址 200")
    private  String redirect;

    @ApiModelProperty("授权标识 50")
    private  String grand;


    @ApiModelProperty("授权状态 1有效 0无效")
    private  String status;
}
