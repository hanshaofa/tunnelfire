package com.lkt.tunnelFire.web.syslog.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysLogVO {

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Integer id;

    /**
     * 日志类型
     */
    @ApiModelProperty("主键")
    private Integer module;

    /**
     * 日志内容
     */
    @ApiModelProperty("日志内容")
    private String param;

    /**
     * 操作类型
     */
    @ApiModelProperty("操作类型")
    private String operateType;


    /**
     * 操作用户
     */
    @ApiModelProperty("操作用户")
    private String userName;

    /**
     * ip地址
     */
    @ApiModelProperty("ip地址")
    private String ip;

    /**
     * 操作结果
     */
    @ApiModelProperty("操作结果")
    private Boolean isSuccess;
    /**
     * 操作结果
     */
    @ApiModelProperty("操作耗时")
    private Long times;

    /**
     * 创建时间
     */
    @ApiModelProperty("操作时间")
    private Long createTime;

}
