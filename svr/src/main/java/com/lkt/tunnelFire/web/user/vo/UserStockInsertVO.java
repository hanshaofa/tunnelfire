package com.lkt.tunnelFire.web.user.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 用户仓库关联表 新增vo
 *
 * @author Administrator
 */
@Data
public class UserStockInsertVO {

    /**
     * 用户id
     */
    @NotNull
    @ApiModelProperty("用户id")
    @TableField(value = "user_id")
    private Integer userId;


    /**
     * 库房id
     */
    @NotNull
    @ApiModelProperty("库房id")
    @TableField(value = "stock_id")
    private Integer stockId;
}
