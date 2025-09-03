package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ResetPasswordVO {
    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    @NotNull(message = "用户id必填")
    private Integer id;

    /**
     * 密码
     */
    @ApiModelProperty("登录")
    @NotBlank(message = "密码必填")
    private String password;
}
