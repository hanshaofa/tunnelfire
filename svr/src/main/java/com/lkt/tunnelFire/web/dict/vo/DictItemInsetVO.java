package com.lkt.tunnelFire.web.dict.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 数据字典项
 */
@Accessors(chain = true)
@Data
public class DictItemInsetVO  {

    @ApiModelProperty(value = "字典id", required = true)
    @NotNull(message = "字典id为必填项")
    private Integer dictId;

    @ApiModelProperty(value = "名称", required = true)
    @NotBlank(message = "名称为必填项")
    @Length(max = 500, message = "text长度必须位于90之内")
    private String text;

    @ApiModelProperty(value = "数据值", required = true)
    @NotBlank(message = "数据值为必填项")
    @Length(max = 100, message = "value长度必须位于100之内")
    private String value;

    @ApiModelProperty(value = "描述")
    @Length(max = 500, message = "des长度必须位于500之内")
    private String des;

    @ApiModelProperty(value = "排序值")
    private Integer sort;

    @ApiModelProperty(value = "是否启用 1 启用 0 禁用")
    private Boolean status;
}
