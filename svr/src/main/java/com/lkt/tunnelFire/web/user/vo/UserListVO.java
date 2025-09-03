package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class UserListVO {


    /**
     * 用户名称
     */
    @ApiModelProperty(" 用户名称")
    private String name;

    /**
     * 用户id
     */
    @ApiModelProperty(" 用户id")
    private Integer id;

}
