package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 用户登录传参
 */
@Data
public class UpdatePwdVO {


    /**
     * 用户密码
     */

    @ApiModelProperty(value = "用户密码", required = true)
    @NotBlank(message = "用户密码")
    private String password;

    /**
     * 用户新密码
     */

    @ApiModelProperty(value = "用户新密码", required = true)
    @NotBlank(message = "用户新密码")
    private String newPassword;


}
