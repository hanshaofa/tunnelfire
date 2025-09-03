package com.lkt.tunnelFire.web.common.service;

import com.lkt.tunnelFire.web.common.dto.ExcelContentDTO;

public interface ExcelSheetParseService {
    default Boolean isMySheet(String sheetName) {
        String name = handleSheetName();
        return name.equals(sheetName);

    }

    String handleSheetName();

    boolean doParse(ExcelContentDTO excelContentDTO);
}
