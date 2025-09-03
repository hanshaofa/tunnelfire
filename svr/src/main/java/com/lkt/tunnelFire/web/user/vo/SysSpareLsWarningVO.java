package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysSpareLsWarningVO {

    @ApiModelProperty("物品排除")
    private String name;

    @ApiModelProperty("物品型号")
    private String model;

    @ApiModelProperty("物品类别")
    private String type;

    @ApiModelProperty("计量单位")
    private String unit;


    @ApiModelProperty("品牌")
    private String brand;

    @ApiModelProperty("库存告警数量")
    private Integer stockTotal;

    @ApiModelProperty("物品过期告警数量")
    private Integer expireTotal;


    @ApiModelProperty("应回收告警数量")
    private Integer reTotal;


    @ApiModelProperty("报损收告警数量")
    private Integer lossTotal;


}
