package com.lkt.tunnelFire.web.plc.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "隧道配置表")
@Accessors(chain = true)
public class TunnelConfVO {
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Integer id;

    /**
     * 隧道名称
     */
    @ApiModelProperty("隧道名称")
    private String tunnelName;

    /**
     * plc模型id
     */
    @ApiModelProperty("plc模型id")
    private Integer modelId;

    /**
     * plc模块ip
     */
    @ApiModelProperty("plc模块ip")
    private String plcIp;

    /**
     * plc模块port
     */
    @ApiModelProperty("plc模块port")
    private String plcPort;

    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;

    /**
     * 是否删除;删除状态（0，正常，1已删除）
     */
    @ApiModelProperty("是否删除;删除状态（0，正常，1已删除）")
    private Boolean isDel;

    /**
     * 创建人
     */
    @ApiModelProperty("创建人")
    private Integer createBy;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private Long createTime;

    /**
     * 更新人
     */
    @ApiModelProperty("更新人")
    private Integer updateBy;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    private Long updateTime;

    /**
     * 隧道id
     */
    @ApiModelProperty("隧道id")
    private Integer tunnelId;

    /**
     * plc名称
     */
    @ApiModelProperty("plc名称")
    private String plcName;

    /**
     * plc类型
     */
    @ApiModelProperty("plc类型")
    private String plcType;
}
