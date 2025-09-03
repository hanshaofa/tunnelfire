package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class UserRoleDataVO {
    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    private Integer id;

    /**
     * 角色名称
     */
    @ApiModelProperty(value = "角色名称", required = true)
    private String name;

    /**
     * 角色代码
     */
    @ApiModelProperty(value = "角色代码", required = true)
    private String code;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述", required = true)
    private String des;


}
