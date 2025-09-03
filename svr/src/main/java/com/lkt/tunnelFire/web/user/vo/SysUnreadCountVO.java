package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysUnreadCountVO {
    @ApiModelProperty("类别 0:系统消息 1:寿命消息 2:库存消息 3:备件测试消息")
    private Integer type;
    @ApiModelProperty("未读消息条数")
    private Integer unreadCount;
}
