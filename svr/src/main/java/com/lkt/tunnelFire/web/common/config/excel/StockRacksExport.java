package com.lkt.tunnelFire.web.common.config.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
public class StockRacksExport {
    @ColumnWidth(20)
    @ExcelProperty(value = {"货架信息", "货架编码"}, index = 0)
    private String code;
    @ColumnWidth(20)
    @ExcelProperty(value = {"货架信息", "货架型号"}, index = 1)
    private String racksModel;
    @ColumnWidth(20)
    @ExcelProperty(value = {"货架信息", "货架容量"}, index = 2)
    private String capacity;
    @ColumnWidth(20)
    @ExcelProperty(value = {"货架信息", "货架位置"}, index = 3)
    private String position;
    @ColumnWidth(20)
    @ExcelProperty(value = {"货架信息", "货架面积"}, index = 4)
    private String square;

}
