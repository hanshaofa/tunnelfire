package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysBakVO {
    @ApiModelProperty("备份文件名称")
    private String name;

    @ApiModelProperty("创建备份时间")
    private Long createTime;



    @ApiModelProperty("下载地址")
    private String url;
}
