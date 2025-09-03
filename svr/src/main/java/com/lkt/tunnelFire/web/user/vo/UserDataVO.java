package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class UserDataVO {


    /**
     * 用户菜单(树)
     */
    @ApiModelProperty("用户菜单(树)")
    private List<MenuTreeVO> menus;

    /**
     * 用户权限列表
     */
    @ApiModelProperty("用户权限列表")
    private List<UserPermissionDataVO> permissions;


    @ApiModelProperty("是否最后一级机构 1 是 0 否")
    private Boolean lastFlag;


    @ApiModelProperty("是否是管理员 1 是 0 否")
    private Boolean managerFlag;

}
