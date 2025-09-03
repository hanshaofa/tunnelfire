package com.lkt.tunnelFire.web.common.config.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
public class StockInfoExport extends ExcelTemplate{
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房信息", "库房编码"}, index = 1)
    private String code;
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房信息", "库房名称"}, index = 2)
    private String name;
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房信息", "所属区域"}, index = 3)
    private String area;
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房信息", "所属部门/单位"}, index = 4)
    private String ownerUnit;
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房信息", "库房类型"}, index = 5)
    private String type;
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房信息", "货位数量"}, index = 6)
    private Integer stockLocations;
    @ColumnWidth(20)
    @ExcelProperty(value = {"库房信息", "货架数量"}, index = 7)
    private Integer stockRacks;

}
