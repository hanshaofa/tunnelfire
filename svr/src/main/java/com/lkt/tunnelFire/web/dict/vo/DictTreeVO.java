package com.lkt.tunnelFire.web.dict.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import java.util.List;
import javax.validation.constraints.NotBlank;

@Data
public class DictTreeVO {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    private Integer id;

    /**
     * 父级id
     */
    @ApiModelProperty(value = "父级id", required = true)
    private Integer parentId;

    /**
     * 名称
     */

    @ApiModelProperty(value = "名称", required = true)
    @NotBlank(message = "名称为必填项")
    @Length(max = 50, message = "名称度必须位于50之内")
    private String label;

    /**
     * 编码
     */
    @ApiModelProperty(value = "编码", required = true)
    @NotBlank(message = "编码为必填项")
    @Length(max = 50, message = "编码度必须位于50之内")
    private String code;

    /**
     * 值
     */
    @ApiModelProperty(value = "值", required = true)
    private String value;
    /**
     * 描述
     */
    @ApiModelProperty(value = "描述", required = true)
    @Length(max = 500, message = "描述度必须位于500之内")
    private String des;


    /**
     * 下级节点
     */
    @ApiModelProperty(value = "下级节点", required = true)
    private List<DictTreeVO> children;


}
