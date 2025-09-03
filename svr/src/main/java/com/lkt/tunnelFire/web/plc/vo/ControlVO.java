package com.lkt.tunnelFire.web.plc.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ControlVO {

    @ApiModelProperty(value = "泵所属ip")
    private String ip;

    @ApiModelProperty(value = "工作模式（手自动） 0手动 1自动")
    private Integer workMode;

    @ApiModelProperty(value = "压力过高值")
    private Float high;

    @ApiModelProperty(value = "压力过低值")
    private Float low;

    @ApiModelProperty(value = "远程启停 0停止 1启动")
    private Integer power;

}
