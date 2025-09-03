package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class UserStatusVO {
    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    @NotNull(message = "用户id必填")
    private Integer id;

    /**
     * 用户状态
     */
    @ApiModelProperty("用户状态 1 正常 2冻结")
    @NotBlank(message = "用户状态")
    private String status;
}
