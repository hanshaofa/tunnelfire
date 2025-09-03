package com.lkt.tunnelFire.web.plc.entity;


import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * plc模型表(PlcModel)实体类
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "plc模型表")
@Accessors(chain = true)
@TableName("plc_model")
public class PlcModel implements Serializable {
    private static final long serialVersionUID = -61694331683376919L;
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * plc名称
     */
    @ApiModelProperty("plc名称")
    @TableField(value = "plc_name")
    private String plcName;

    /**
     * plc类型 A主泵 B排污&稳压泵控制 C深井控制泵
     */
    @ApiModelProperty("plc类型 A主泵 B排污&稳压泵控制 C深井控制泵")
    @TableField(value = "plc_type")
    private String plcType;

    /**
     * 备注
     */
    @ApiModelProperty("备注")
    @TableField(value = "remark")
    private String remark;

    /**
     * 状态;状态（1启用，0不启用）
     */
    @ApiModelProperty("状态;状态（1启用，0不启用）")
    @TableField(value = "status")
    private String status;

    /**
     * 是否删除;删除状态（0，正常，1已删除）
     */
    @ApiModelProperty("是否删除;删除状态（0，正常，1已删除）")
    @TableField(value = "is_del")
    private Boolean isDel;

    /**
     * 创建人
     */
    @ApiModelProperty("创建人")
    @TableField(value = "create_by")
    private Integer createBy;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    private Long createTime;

    /**
     * 更新人
     */
    @ApiModelProperty("更新人")
    @TableField(value = "update_by")
    private Integer updateBy;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    @TableField(value = "update_time",fill = FieldFill.INSERT_UPDATE)
    private Long updateTime;
}
