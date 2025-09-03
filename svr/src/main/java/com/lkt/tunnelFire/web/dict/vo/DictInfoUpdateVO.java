package com.lkt.tunnelFire.web.dict.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class DictInfoUpdateVO {
    /**
     * 字典id
     */
    @ApiModelProperty(value = "字典id", required = true)
    private Integer id;
    /**
     * 字典名称
     */
    @ApiModelProperty(value = "字典名称", required = true)
    private String name;
    /**
     * 字典编码
     */
    @ApiModelProperty(value = "字典编码", required = true)
    private String code;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述", required = true)
    private String des;
}
