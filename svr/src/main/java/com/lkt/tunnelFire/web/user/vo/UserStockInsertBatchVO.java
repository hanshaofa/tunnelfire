package com.lkt.tunnelFire.web.user.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 用户仓库关联表 新增vo
 *
 * @author Administrator
 */
@Data
public class UserStockInsertBatchVO {

    /**
     * 库房id
     */
    @NotNull
    @ApiModelProperty("库房id")
    @TableField(value = "stock_id")
    private Integer stockId;

    @NotEmpty
    @ApiModelProperty("用户id")
    private List<Integer> userIds;
}
