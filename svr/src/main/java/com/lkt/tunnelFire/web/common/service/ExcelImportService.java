package com.lkt.tunnelFire.web.common.service;

import com.lkt.tunnelFire.web.common.config.excel.ExcelTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-16
 */
public interface ExcelImportService {
    /**
     * 通过模板获取表头
     *
     * @param o 模板
     * @return head
     */
    List<List<String>> getHeadByTemplate(ExcelTemplate o);

    /**
     * 获取下拉列表
     *
     * @param o 模板
     * @return 列表
     */
    Map<Integer, List<String>> getSelectList(ExcelTemplate o);

    /**
     * 校验excel数据
     *
     * @param o excel
     * @return 数据
     */
    <T> List<String> checkExcelContent(T data);

    /**
     * 解析excel
     *
     * @param file excel
     */
    <T> List<T> parse(MultipartFile file, Class<T> c);
}
