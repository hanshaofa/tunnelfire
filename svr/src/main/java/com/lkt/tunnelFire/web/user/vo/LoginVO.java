package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

/**
 * 用户登录传参
 */
@Data
public class LoginVO {
    /**
     * 账号
     */
    @ApiModelProperty(value = "账号", required = true)
    @NotBlank(message = "账号为必填项")
    @Length(max = 50,message = "账号长度必须位于50之内")
    private String account;

    /**
     * 用户密码
     */

    @ApiModelProperty(value = "用户密码", required = true)
    @NotBlank(message = "用户密码为必填项")
    private String password;

    /**
     * key （验证码）
     */
    @ApiModelProperty(value = "验证码KEY", required = true)
    private String key;

    /**
     * code （验证码code）
     */
    @ApiModelProperty(value = "验证码code", required = true)
    private String code;

    /**
     * type
     */
    @ApiModelProperty(value = "登录方式type，1pc,2手持终端", required = true)
    private String type;
}
