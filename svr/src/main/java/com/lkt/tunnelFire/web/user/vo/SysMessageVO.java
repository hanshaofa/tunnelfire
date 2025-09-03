package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysMessageVO {
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Integer id;

    /**
     * 标题
     */
    @ApiModelProperty("标题")
    private String title;

    /**
     * 内容
     */
    @ApiModelProperty("内容")
    private String content;

    /**
     * 类别
     */
    @ApiModelProperty("类别 1:库存不足 2:应回收物品 3:有效期到期 4:物品调拨 5：物品报损")
    private Integer type;

    /**
     * 状态
     */
    @ApiModelProperty("状态 0 未读,1 已读")
    private Integer status;

    /**
     * 参数
     */
    @ApiModelProperty("参数")
    private String param;


    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private Long createTime;
}
