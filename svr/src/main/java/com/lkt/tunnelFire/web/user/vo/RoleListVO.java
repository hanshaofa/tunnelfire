package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
public class RoleListVO {


    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    private Integer id;

    /**
     * 角色名称
     */
    @ApiModelProperty(value = "角色名称", required = true)
    private String name;

    /**
     * 角色代码
     */
    @ApiModelProperty(value = "角色代码", required = true)
    private String code;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述", required = true)
    private String des;

    /**
     * 是否删除
     */

    @ApiModelProperty(value = "是否删除", required = true)
    private String isDel;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人", required = true)
    private Integer createBy;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
    private Long createTime;

    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人", required = true)
    private Integer updateBy;

    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = true)
    private Long updateTime;

    /**
     * 是否预置
     */
    @ApiModelProperty(value = "是否预置", required = true)
    private Boolean isPre;
}
