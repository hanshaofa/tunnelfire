package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class UserPermissionDataVO {
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Integer id;


    /**
     * 菜单名称
     */
    @ApiModelProperty("菜单名称")
    private String name;

    /**
     * 路径
     */
    @ApiModelProperty("路径")
    private String path;

    /**
     * 组件
     */
    @ApiModelProperty("组件")
    private String component;

    /**
     * 组件名称
     */
    @ApiModelProperty("组件名称")
    private String componentName;

    /**
     * 菜单类型
     */
    @ApiModelProperty("菜单类型")
    private String type;

    /**
     * 菜单权限编码
     */
    @ApiModelProperty("菜单权限编码")
    private String perms;

    /**
     * 权限策略1显示2禁用
     */
    @ApiModelProperty("权限策略1显示2禁用")
    private String permsType;

    /**
     * 菜单排序
     */
    @ApiModelProperty("菜单排序")
    private Integer sortNo;

    /**
     * 总是展示
     */
    @ApiModelProperty("总是展示")
    private Boolean alwaysShow;

    /**
     * 图片
     */
    @ApiModelProperty("图片")
    private String icon;

    /**
     * 是否路由菜单
     */
    @ApiModelProperty("是否路由菜单")
    private Boolean isRoute;

    /**
     * 是否叶子节点
     */
    @ApiModelProperty("是否叶子节点")
    private Boolean isLeaf;

    /**
     * 是否缓存该页面
     */
    @ApiModelProperty("是否缓存该页面")
    private Boolean keepAlive;

    /**
     * 是否隐藏路由
     */
    @ApiModelProperty("是否隐藏路由")
    private Boolean hidden;

    /**
     * 是否隐藏tab
     */
    @ApiModelProperty("是否隐藏tab")
    private Boolean hideTab;

    /**
     * 描述
     */
    @ApiModelProperty("描述")
    private String description;

    /**
     * 状态 1有效 0无效
     */
    @ApiModelProperty("状态 1有效 0无效")
    private String status;

    /**
     * 授权标识
     */
    @ApiModelProperty("授权标识")
    private String grand;


}
