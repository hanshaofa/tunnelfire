package com.lkt.tunnelFire.web.dict.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Data
public class DictInfoSaveVO {

    /**
     * 字典名称
     */
    @ApiModelProperty(value = "字典名称", required = true)
    @NotBlank(message = "字典名称为必填项")
    @Length(max = 90,message = "name长度必须位于90之内")
    private String name;
    /**
     * 字典编码
     */
    @NotBlank(message = "字典编码为必填项")
    @Length(max = 20,message = "code长度必须位于20之内")
    @ApiModelProperty(value = "字典编码", required = true)
    private String code;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述", required = true)
    @Length(max = 500,message = "des长度必须位于500之内")
    private String des;
}
