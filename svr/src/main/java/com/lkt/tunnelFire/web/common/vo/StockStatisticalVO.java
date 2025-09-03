package com.lkt.tunnelFire.web.common.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StockStatisticalVO {
    @ApiModelProperty(value = "时间")
    private String date;
    @ApiModelProperty(value = "入库数量")
    private Integer inTotal;

    @ApiModelProperty(value = "出库数量")
    private Integer outTotal;

}
