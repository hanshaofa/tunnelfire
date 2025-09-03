package com.lkt.tunnelFire.web.common.config.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.lkt.tunnelFire.web.common.annotation.ExcelTempProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class ContingencyPlanTemplate extends ExcelTemplate{


    @ColumnWidth(20)
    @ExcelProperty(value = {"单位"},index = 1)
    @ExcelTempProperty(type = 1, name = "单位",maxLength = 500)
    private String orgName;

    @ColumnWidth(20)
    @ExcelProperty(value = {"岗位名称"},index = 2)
    @ExcelTempProperty(type = 1, name = "岗位名称",maxLength = 500)
    private String post;

    @ColumnWidth(20)
    @ExcelProperty(value = {"故障名称*"},index = 3)
    @ExcelTempProperty(type = 1, name = "故障名称*", maxLength = 500,notNull = true)
    private String name;


    @ColumnWidth(20)
    @ExcelProperty(value = {"现象描述"},index = 4)
    @ExcelTempProperty(type = 1, name = "现象描述", maxLength = 60000)
    private String description;


    @ColumnWidth(20)
    @ExcelProperty(value = {"处理步骤"},index = 5)
    @ExcelTempProperty(type = 1, name = "处理步骤", maxLength = 60000)
    private String solveStep;

    @ColumnWidth(20)
    @ExcelProperty(value = {"处置时间*"},index = 6)
    @ExcelTempProperty(type = 1, name = "处置时间*", maxLength = 500,notNull = true)
    private String handlingTime;

}
