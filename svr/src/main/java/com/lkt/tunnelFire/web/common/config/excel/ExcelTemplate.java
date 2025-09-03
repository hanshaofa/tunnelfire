package com.lkt.tunnelFire.web.common.config.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.lkt.tunnelFire.web.common.annotation.ExcelTempProperty;
import lombok.Data;

@Data
public class ExcelTemplate {

    @ColumnWidth(20)
    @ExcelProperty(value = {"序号"}, index = 0)
    @ExcelTempProperty(type = 1, name = "序号", maxLength = 200)
    private String index;
}
