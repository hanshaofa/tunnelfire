package com.lkt.tunnelFire.web.common.conn;


import com.alibaba.excel.EasyExcelFactory;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.lkt.tunnelFire.web.common.dto.ExcelContentDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@Slf4j
public class ExcelParseTask {
    private MultipartFile file;

    private Integer sheetIndex;

    public ExcelParseTask(MultipartFile file, Integer sheetIndex) {
        this.file = file;
        this.sheetIndex = sheetIndex;
    }


    public ExcelContentDTO call() {
        long start = System.currentTimeMillis();
        ExcelContentDTO contentDTO = new ExcelContentDTO();

        ExcelAnalysisEventListener listener = new ExcelAnalysisEventListener(contentDTO);
        try (InputStream inputStream = file.getInputStream()) {
            ExcelReader excelReader = EasyExcelFactory.read(inputStream,
                    listener).build();
            List<ReadSheet> readSheets = excelReader.excelExecutor().sheetList();
            excelReader.read(readSheets.get(sheetIndex));
            contentDTO.setModuleName(readSheets.get(sheetIndex).getSheetName());
            contentDTO.setIndex(sheetIndex);
        } catch (Exception e) {
            e.printStackTrace();
        }

        long end = System.currentTimeMillis();
        log.info("解析耗时:" + (end - start));
        return contentDTO;
    }
}
