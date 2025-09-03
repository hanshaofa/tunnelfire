package com.lkt.tunnelFire.web.websocket;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @description:
 * @author: lyj
 * @date: Created in 2022-09-20 14:39
 * @version:
 * @modified By:
 */
@ApiModel(value = "websocket消息体")
@Data
@Accessors(chain = true)
public class WsMsg {
    /**
     * 数据
     */
    private Object data;
    /**
     * plc类型
     */
    private String modelType;

    /**
     * plc ip
     */
    private String ip;

    /**
     * plc名称
     */
    private String name;
}
