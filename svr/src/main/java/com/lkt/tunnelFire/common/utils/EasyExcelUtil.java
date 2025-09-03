package com.lkt.tunnelFire.common.utils;

import cn.hutool.core.convert.Convert;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.EasyExcelFactory;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.lkt.tunnelFire.web.common.config.excel.ExcelTemplate;
import com.lkt.tunnelFire.web.common.service.ExcelImportService;
import com.lkt.tunnelFire.web.common.service.handler.SelectSheetWriteHandler;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author zhang wei
 * @Description Excel读写工具类
 * @Date 2020-08-13
 */
public class EasyExcelUtil {


    /**
     * 读取Excel（多个sheet可以用同一个实体类解析）
     *
     * @param excelInputStream
     * @param fileName
     * @param clazz
     * @param <T>
     * @return
     */
    public static <T> List<T> readExcel(InputStream excelInputStream, String fileName, Class<T> clazz) {
        EasyExcelListener EasyExcelListener = new EasyExcelListener();
        ExcelReader excelReader = null;
        try {
            excelReader = getReader(excelInputStream, fileName, clazz, EasyExcelListener);
            if (excelReader == null) {
                return new ArrayList<>();
            }
            List<ReadSheet> readSheetList = excelReader.excelExecutor().sheetList();
            for (ReadSheet readSheet : readSheetList) {
                excelReader.read(readSheet);
            }
            excelReader.finish();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (excelReader != null) {
                excelReader.finish();
            }
        }
        return Convert.toList(clazz, EasyExcelListener.getDataList());
    }

    /**
     * 指定 页、行 读取
     * 导入实体类 不能使用 @Accessors(chain = true)，否则数据为空
     *
     * @param inputStream 文件流
     * @param fileName    文件名
     * @param clazz       实体类
     * @param sheetNum    sheet页
     * @param rowNum      第几行
     * @return
     */
    public static <T> List<T> readExcel(InputStream inputStream, String fileName, Class<T> clazz, int sheetNum, int rowNum) {
        EasyExcelListener EasyExcelListener = new EasyExcelListener();
        //获取ExcelReader 读取 excel
        ExcelReader excelReader = null;

        try {
            excelReader = getReader(inputStream, fileName, clazz, EasyExcelListener);
            //获取ReadSheet  读取sheet页
            ReadSheet readSheet = excelReader.excelExecutor().sheetList().get(sheetNum);
            //设值 第几行 开始读取
            readSheet.setHeadRowNumber(rowNum);
            //开始读取
            excelReader.read(readSheet);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (excelReader != null) {
                excelReader.finish();
            }
        }
        return Convert.toList(clazz, EasyExcelListener.getDataList());
    }


    /**
     * 导出Excel(一个sheet)
     *
     * @param response  HttpServletResponse
     * @param list      数据list
     * @param fileName  导出的文件名
     * @param sheetName 导入文件的sheet名
     * @param clazz     实体类
     *//*
    public static <T> void writeExcel1(HttpServletResponse response, List<T> list, String fileName, String sheetName, Class<T> clazz) {
        OutputStream outputStream = getOutputStream(response, fileName);
        ExcelWriter excelWriter = EasyExcel.write(outputStream, clazz).build();
        WriteSheet writeSheet = EasyExcel.writerSheet(sheetName).build();
        excelWriter.write(list, writeSheet);
        excelWriter.finish();
    }*/

    /**
     * 根据 文件模板 导出
     *
     * @param response
     * @param templeName 文件模板
     * @param list       数据List
     * @param fileName   文件名
     * @param sheetName  工作表名称
     * @param <T>
     */
    public static <T> void templeWriteExcel(HttpServletResponse response, String templeName, List<T> list, String fileName, String sheetName) throws Exception {
        String templateFileName = EasyExcelUtil.class.getResource("/").getPath() + "temple" + File.separator + templeName;
        EasyExcel.write(getOutputStream(fileName, response)).withTemplate(templateFileName).sheet().doWrite(list);
    }

    /**
     * 导出 Excel
     *
     * @param response
     * @param data      数据List
     * @param fileName  导出文件名
     * @param sheetName 工作表名称
     * @param clazz     表头 实体类
     * @throws Exception
     */
    public static void writeExcel(HttpServletResponse response, List<? extends Object> data, String fileName, String sheetName, Class clazz) throws Exception {
        //表头样式
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        //设置表头居中对齐
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        //内容样式
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
        //设置内容靠左对齐
        contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
        HorizontalCellStyleStrategy horizontalCellStyleStrategy = new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle);
        EasyExcel.write(getOutputStream(fileName, response), clazz).excelType(ExcelTypeEnum.XLSX).sheet(sheetName).registerWriteHandler(horizontalCellStyleStrategy).doWrite(data);
    }

    private static OutputStream getOutputStream(String fileName, HttpServletResponse response) throws Exception {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userAgent = request.getHeader("USER_AGENT");
        if (userAgent != null && userAgent.toLowerCase().indexOf("firefox") > -1) {
            fileName = new String(fileName.getBytes("UTF-8"), "iso-8859-1");
            ;
        } else {
            fileName = URLEncoder.encode(fileName, "UTF-8");
        }

        fileName = URLEncoder.encode(fileName, "UTF-8");
        response.setContentType("application/vnd.ms-excel");
        response.setCharacterEncoding("utf8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + "." + ExcelTypeEnum.XLSX);
        return response.getOutputStream();
    }


    /**
     * 返回ExcelReader
     *
     */
    private static <T> ExcelReader getReader(InputStream inputStream, String filename, Class<T> clazz, EasyExcelListener EasyExcelListener) {
        try {
            if (filename == null ||
                    (!filename.toLowerCase().endsWith(ExcelTypeEnum.XLSX.getValue()) && !filename.toLowerCase().endsWith(ExcelTypeEnum.XLSX.getValue()))) {
                return null;
            }
            ExcelReader excelReader = EasyExcel.read(inputStream, clazz, EasyExcelListener).build();
            inputStream.close();
            return excelReader;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    public static <T> void doExport(HttpServletResponse response,String name,String sheetName,List<T> data,T type) {
        try {

            //设置序号
            if(!CollectionUtils.isEmpty(data)){
                for(int i = 0;i<data.size();i++){
                    ExcelTemplate t = (ExcelTemplate)data.get(i);
                    t.setIndex((i+1)+"");
                }
            }
            WriteCellStyle headWriteCellStyle = new WriteCellStyle();
            //设置头居中
            headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
            //内容策略
            WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
            //设置 水平居中
            contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
            response.setContentType("application/vnd.ms-excel;charset=utf-8");
            response.setCharacterEncoding("utf-8");
            // 这里URLEncoder.encode可以防止中文乱码 当然和easyexcel没有关系
            String fileName = URLEncoder.encode(name, "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xls");

            ExcelTemplate t = (ExcelTemplate) type;
            ExcelImportService importService = SpringUtils.getBean(ExcelImportService.class);

            // 模拟下拉框内容
            Map<Integer, List<String>> selectMap = importService.getSelectList(t);
            //模拟表头
            List<List<String>> list = importService.getHeadByTemplate(t);
            EasyExcelFactory.write(response.getOutputStream(), type.getClass())
                    .registerWriteHandler(new SelectSheetWriteHandler(selectMap))
                    .excelType(ExcelTypeEnum.XLS)
                    .head(list)
                    .sheet(sheetName)
                    .doWrite(data);

        } catch (
                IOException e) {
            e.printStackTrace();
        }
    }
}