package com.lkt.tunnelFire.web.dict.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class DictItemVO {
    @ApiModelProperty(value = "显示信息", required = true)
    private String label;
    @ApiModelProperty(value = "显示值", required = true)
    private String value;
}
