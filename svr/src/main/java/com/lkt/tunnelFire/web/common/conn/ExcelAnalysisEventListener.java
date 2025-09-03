package com.lkt.tunnelFire.web.common.conn;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.lkt.tunnelFire.web.common.dto.ExcelContentDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExcelAnalysisEventListener extends AnalysisEventListener<Map<Integer, String>> {

    List<Map<Integer, String>> content = new ArrayList<>();

    private ExcelContentDTO excelContentDTO;

    public ExcelAnalysisEventListener(ExcelContentDTO excelContentDTO) {
        this.excelContentDTO = excelContentDTO;

        this.excelContentDTO.setContent(content);
    }

    @Override
    public void invoke(Map<Integer, String> data, AnalysisContext context) {
        this.content.add(data);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public void invokeHeadMap(Map<Integer, String> title, AnalysisContext context) {
        this.excelContentDTO.setTitle(title);
    }


}
