package com.lkt.tunnelFire.web.common.config.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
public class StorageStockExport extends ExcelTemplate{

    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","库房名称"},index = 1)
    private String name;
    /**
     * 备件类别
     */
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","库房类型"},index = 2)
    private String type;
    /**
     * 备件型号
     */
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货架数量"},index = 3)
    private Integer racks;

    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货架占满数量"},index = 4)
    private Integer rackFulls;

    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货架使用数量"},index = 5)
    private Integer rackInuse;

    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货架空置数量"},index = 6)
    private Integer rackUnUse;

    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货位数量"},index = 7)
    private Integer locations;

    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货位占用数量"},index = 8)
    private Integer locationInuse;

    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货位闲置数量"},index = 9)
    private Integer locationUnUse;
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房统计","货位使用率"},index = 10)
    private Integer locationUsePercent;


}
