package com.lkt.tunnelFire.web.common.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class RacksStatusVO {
    @ApiModelProperty(value = "闲置数量")
    private Integer unused;

    @ApiModelProperty(value = "使用中数量")
    private Integer inuse;

    @ApiModelProperty(value = "故障数量")
    private Integer fault;

    public RacksStatusVO(Integer unused, Integer inuse, Integer fault) {
        this.unused = unused;
        this.inuse = inuse;
        this.fault = fault;
    }
}
