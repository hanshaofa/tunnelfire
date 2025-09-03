package com.lkt.tunnelFire.web.common.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class PageQueryVO {
    @ApiModelProperty(value = "当前页", required = true)
    @NotBlank(message = "当前页不能为空")
    private Integer current;

    @ApiModelProperty(value = "每页数量", required = true)
    @NotBlank(message = "每页数量不能为空")
    private Integer pageSize;

    @ApiModelProperty(value = "排序方式:asc desc")
    private String order;

    @ApiModelProperty(value = "排序字段")
    private String column;
}
