package com.lkt.tunnelFire.web.plc.entity;


import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * plc模型配置表(PlcModelConf)实体类
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "plc模型配置表")
@Accessors(chain = true)
@TableName("plc_model_conf")
public class PlcModelConf implements Serializable {
    private static final long serialVersionUID = -66819834419412564L;
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * plc模型id
     */
    @ApiModelProperty("plc模型id")
    @TableField(value = "model_id")
    private Integer modelId;

    /**
     * s7地址
     */
    @ApiModelProperty("s7地址")
    @TableField(value = "s7_address")
    private String s7Address;

    /**
     * 数据名称
     */
    @ApiModelProperty("数据名称")
    @TableField(value = "data_name")
    private String dataName;

    /**
     * 数据类型 1数值 2码值（需转换）
     */
    @ApiModelProperty("数据类型 1数值 2码值（需转换）")
    @TableField(value = "data_type")
    private String dataType;

    /**
     * 数据长度（位数）
     */
    @ApiModelProperty("数据长度（位数）")
    @TableField(value = "data_length")
    private String dataLength;

    /**
     * 备注
     */
    @ApiModelProperty("备注")
    @TableField(value = "remark")
    private String remark;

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
