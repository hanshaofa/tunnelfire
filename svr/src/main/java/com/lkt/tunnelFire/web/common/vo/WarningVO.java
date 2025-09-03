package com.lkt.tunnelFire.web.common.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class WarningVO {
    @ApiModelProperty(value = "预警时间")
    private Long createTime;
    @ApiModelProperty(value = "预警标题")
    private String title;
    @ApiModelProperty(value = "预警内容")
    private String content;


}
