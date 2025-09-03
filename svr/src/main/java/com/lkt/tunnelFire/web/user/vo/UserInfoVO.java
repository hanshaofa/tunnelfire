package com.lkt.tunnelFire.web.user.vo;


import com.lkt.tunnelFire.web.user.entity.SysUser;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
@ApiModel(description = "用户信息返回")
public class UserInfoVO {
    @ApiModelProperty(value = "用户id", required = true, notes = "用户id")
    private Integer userId;
    //角色id
    @ApiModelProperty("角色id集合List<Integer>")
    private List<Integer> roleIds;
    //角色名称
    @ApiModelProperty("角色名称")
    private String roleName;

    //部门id
    @ApiModelProperty("部门id")
    private Integer deptId;


    //部门name
    @ApiModelProperty("部门name")
    private String deptName;

    @ApiModelProperty("岗位名称")
    private String postName;

    @ApiModelProperty("token")
    private String token;
    /**
     * 数据权限用(本级以及下级人员)
     */
    private List<Integer> userIds;

    /**
     * 数据权限用(上级人员id)
     */
    private List<Integer> upUserIds;

    /**
     * 管理员标记
     */
    private Boolean isManager;

    /**
     * 超级管理员标记
     */
    private Boolean isSuperManager;

    private SysUser sysUser;


    private List<Integer> stockIds;

}
