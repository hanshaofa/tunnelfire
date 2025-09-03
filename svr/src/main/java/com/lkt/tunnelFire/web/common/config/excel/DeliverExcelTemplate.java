package com.lkt.tunnelFire.web.common.config.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.lkt.tunnelFire.web.common.annotation.ExcelTempProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeliverExcelTemplate extends ExcelTemplate{

    @ColumnWidth(20)
    @ExcelProperty(value = {"快递单号"},index = 1)
    @ExcelTempProperty(type = 1, name = "快递单号" )
    private String code;

    @ColumnWidth(20)
    @ExcelProperty(value = {"寄件人姓名"},index = 2)
    @ExcelTempProperty(type = 1, name = "寄件人姓名")
    private String sender;

    @ColumnWidth(20)
    @ExcelProperty(value = {"寄件人手机号码"},index = 3)
    @ExcelTempProperty(type = 1, name = "寄件人手机号码")
    private String sendTel;

    @ColumnWidth(20)
    @ExcelProperty(value = {"寄件人地址"},index = 4)
    @ExcelTempProperty(type = 1, name = "寄件人地址")
    private String sendAddress;

    @ColumnWidth(20)
    @ExcelProperty(value = {"寄件时间: 例如:2022/11/11"},index = 5)
    @ExcelTempProperty(type = 1, name = "寄件时间: 例如:2022/11/11")
    private String sendTime;

    @ColumnWidth(20)
    @ExcelProperty(value = {"收件人姓名"},index = 6)
    @ExcelTempProperty(type = 1, name = "收件人姓名")
    private String receiver;

    @ColumnWidth(20)
    @ExcelProperty(value = {"件人手机号码"},index = 7)
    @ExcelTempProperty(type = 1, name = "件人手机号码")
    private String receiveTel;

    @ColumnWidth(20)
    @ExcelProperty(value = {"收件人地址"},index = 8)
    @ExcelTempProperty(type = 1, name = "收件人地址")
    private String receiveAddress;

    @ColumnWidth(20)
    @ExcelProperty(value = {"签收时间 例如:2022/11/11"},index = 9)
    @ExcelTempProperty(type = 1, name = "签收时间 例如:2022/11/11")
    private String signTime;

    @ColumnWidth(20)
    @ExcelProperty(value = {"签收状态"},index = 10)
    @ExcelTempProperty(type = 1, name = "签收状态")
    private String signStatus;


    @ColumnWidth(20)
    @ExcelProperty(value = {"备注"},index = 11)
    @ExcelTempProperty(type = 1, name = "备注")
    private String remark;
}
