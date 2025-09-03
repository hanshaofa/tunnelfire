package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class SysConfigVO {
    @ApiModelProperty("频率(天数)")
    @NotBlank(message = "频率(天数)不爲空")
    private String frequency;


    @ApiModelProperty("保留文件数")
    @NotBlank(message = "保留文件数不爲空")
    private String files;
}
