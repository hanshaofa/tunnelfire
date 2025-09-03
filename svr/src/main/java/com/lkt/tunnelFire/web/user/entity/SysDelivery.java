package com.lkt.tunnelFire.web.user.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author 肖强
 * @since 2023-09-21
 */
@Data
public class SysDelivery implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 单号
     */
    @TableField("code")
    private String code;

    /**
     * 寄件人姓名
     */
    @TableField("sender")
    private String sender;

    /**
     * 寄件人手机号码
     */
    @TableField("send_tel")
    private String sendTel;

    /**
     * 寄件人地址
     */
    @TableField("send_address")
    private String sendAddress;

    /**
     * 寄件时间
     */
    @TableField("send_time")
    private Long sendTime;

    /**
     * 收件人姓名
     */
    @TableField("receiver")
    private String receiver;

    /**
     * 件人手机号码
     */
    @TableField("receive_tel")
    private String receiveTel;

    /**
     * 收件人地址
     */
    @TableField("receive_address")
    private String receiveAddress;

    /**
     * 签收时间
     */
    @TableField("sign_time")
    private Long signTime;

    /**
     * 签收状态
     */
    @TableField("sign_status")
    private String signStatus;

    /**
     * 备注信息
     */
    @TableField("remark")
    private String remark;

    /**
     * 创建人
     */
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private Integer createBy;


    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Long createTime;


    /**
     * org
     */
    @TableField(value = "org", fill = FieldFill.INSERT)
    private Integer org;



}
