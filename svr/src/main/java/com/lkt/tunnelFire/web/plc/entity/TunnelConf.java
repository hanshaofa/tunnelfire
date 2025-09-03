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
 * 隧道配置表(TunnelConf)实体类
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "隧道配置表")
@Accessors(chain = true)
@TableName("tunnel_conf")
public class TunnelConf implements Serializable {
    private static final long serialVersionUID = -54738907874880314L;
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 隧道名称
     */
    @ApiModelProperty("隧道名称")
    @TableField(value = "tunnel_name")
    private String tunnelName;

    /**
     * plc模型id
     */
    @ApiModelProperty("plc模型id")
    @TableField(value = "model_id")
    private Integer modelId;

    /**
     * plc模块ip
     */
    @ApiModelProperty("plc模块ip")
    @TableField(value = "plc_ip")
    private String plcIp;

    /**
     * plc模块port
     */
    @ApiModelProperty("plc模块port")
    @TableField(value = "plc_port")
    private String plcPort;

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

    /**
     * 隧道id
     */
    @ApiModelProperty("隧道id")
    @TableField(value = "tunnel_id")
    private Integer tunnelId;
}
