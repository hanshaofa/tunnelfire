package com.lkt.tunnelFire.web.user.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户登录传参
 */
@Data
public class ReLoginVO {
    /**
     * 账号
     */
    @ApiModelProperty(value = "账号", required = true)
    @TableField("account")
    private String account;

    /**
     * 用户密码
     */

    @ApiModelProperty(value = "用户密码", required = true)
    @TableField("password")
    private String password;
}
