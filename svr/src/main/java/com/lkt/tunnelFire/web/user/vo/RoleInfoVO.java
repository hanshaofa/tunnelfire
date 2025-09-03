package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Data
public class RoleInfoVO {

    @ApiModelProperty("id修改操作时必传")
    private Integer id;

    @ApiModelProperty("角色编码")
    @Length(max = 90, message = "code长度必须位于90之内")
//    @NotBlank(message = "code为必填项")
    private String code;

    @ApiModelProperty("角色名称")
    @Length(max = 90, message = "name长度必须位于90之内")
    @NotBlank(message = "name为必填项")
    private String name;


    @ApiModelProperty("角色描述")
    @Length(max = 500, message = "角色描述长度必须位于500之内")

    private String des;

}
