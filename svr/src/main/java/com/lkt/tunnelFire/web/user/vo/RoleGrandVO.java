package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class RoleGrandVO {

    @ApiModelProperty("角色id")

    @NotNull(message = "code为必填项")
    private Integer roleId;


    @ApiModelProperty("权限id")
    private List<Integer> permissionIds;

}
