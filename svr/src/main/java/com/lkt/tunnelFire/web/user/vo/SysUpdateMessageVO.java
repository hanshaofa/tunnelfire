package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysUpdateMessageVO {
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Integer id;



    /**
     * 状态
     */
    @ApiModelProperty("状态 0 未读,1 已读")
    private Integer status;




}
