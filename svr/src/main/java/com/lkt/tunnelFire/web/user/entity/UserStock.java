package com.lkt.tunnelFire.web.user.entity;


import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 人员仓库关联表(UserStock)实体类
 *
 * @author makejava
 * @since 2023-09-01 16:34:31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "人员仓库关联表")
@Accessors(chain = true)
@TableName("user_stock")
public class UserStock implements Serializable {
    private static final long serialVersionUID = 133933454652128744L;
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    @TableField(value = "user_id")
    private Integer userId;

    /**
     * 库房id
     */
    @ApiModelProperty("库房id")
    @TableField(value = "stock_id")
    private Integer stockId;

    /**
     * 删除标记
     */
    @ApiModelProperty("删除标记")
    @TableField(value = "is_del", fill = FieldFill.INSERT)
    private Boolean isDel;

    /**
     * 创建人
     */
    @ApiModelProperty("创建人")
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private Integer createBy;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Long createTime;

    /**
     * 更新人
     */
    @ApiModelProperty("更新人")
    @TableField(value = "update_by", fill = FieldFill.INSERT)
    private Integer updateBy;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    @TableField(value = "update_time", fill = FieldFill.INSERT)
    private Long updateTime;
}
