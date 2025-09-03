package com.lkt.tunnelFire.web.common.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.text.DecimalFormat;

@Data
public class StatisticalVO {
    /**
     * 告警数量
     */
    @ApiModelProperty(value = "标题")
    private String title;
    @ApiModelProperty(value = "总数")
    private Integer total;
    @ApiModelProperty(value = "数量")
    private Integer amount;
    @ApiModelProperty(value = "占比")
    private Double percent;
    @ApiModelProperty(value = "颜色")
    private String color;
    @ApiModelProperty(value = "图标")
    private String icon;

    public void setPercent(Double percent) {
        percent= percent*100;
        String format = new DecimalFormat("#.0").format(percent);
        this.percent = Double.parseDouble(format);
    }
}
