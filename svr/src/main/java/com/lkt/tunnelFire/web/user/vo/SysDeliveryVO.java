package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysDeliveryVO {

    @ApiModelProperty("主键")
    private Integer id;

    /**
     * 单号
     */
    @ApiModelProperty("单号")
    private String code;

    /**
     * 寄件人姓名
     */
    @ApiModelProperty("寄件人姓名")
    private String sender;

    /**
     * 寄件人手机号码
     */
    @ApiModelProperty("寄件人手机号码")
    private String sendTel;

    /**
     * 寄件人地址
     */
    @ApiModelProperty("寄件人地址")
    private String sendAddress;

    /**
     * 寄件时间
     */
    @ApiModelProperty("寄件时间")
    private Long sendTime;

    /**
     * 收件人姓名
     */
    @ApiModelProperty("收件人姓名")
    private String receiver;

    /**
     * 件人手机号码
     */
    @ApiModelProperty("件人手机号码")
    private String receiveTel;

    /**
     * 收件人地址
     */
    @ApiModelProperty("收件人地址")
    private String receiveAddress;

    /**
     * 签收时间
     */
    @ApiModelProperty("签收时间")
    private Long signTime;

    /**
     * 签收状态
     */
    @ApiModelProperty("签收状态")
    private String signStatus;

    /**
     * 备注信息
     */
    @ApiModelProperty("备注信息")
    private String remark;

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
     * org
     */
    @ApiModelProperty("org")
    private Integer org;
}
