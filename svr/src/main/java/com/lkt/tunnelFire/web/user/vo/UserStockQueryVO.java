package com.lkt.tunnelFire.web.user.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户仓库关联表
 * @author Administrator
 */
@Data
public class UserStockQueryVO {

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

    @ApiModelProperty("用户名称")
    private String userName;

    /**
     * 库房id
     */
    @ApiModelProperty("库房id")
    @TableField(value = "stock_id")
    private Integer stockId;

    @ApiModelProperty("库房名称")
    private String stockName;
}
