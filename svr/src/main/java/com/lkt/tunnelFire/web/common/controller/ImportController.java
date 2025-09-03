package com.lkt.tunnelFire.web.common.controller;

import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.utils.EasyExcelUtil;
import com.lkt.tunnelFire.web.common.config.excel.ExcelTemplate;
import com.lkt.tunnelFire.web.common.exception.CommonExcEnum;
import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

/**
 * 文件导入导出模块
 *
 * @author 肖强
 * 2022年4月29日
 */
@Api(tags = "文件导入导出模块")
@Controller
@Validated
@RequestMapping("/import")
@RestController
public class ImportController {


    @GetMapping("/template/{type}")
    public void download(HttpServletResponse response, @PathVariable("type") String type) throws IOException {
        ExcelTemplate template = null;
        String fileName = "";
        String sheetName = "";
        switch (type) {
            // 产品信息 模板下载
            case "product":
                // template = new ProductExport();
                // fileName = "产品信息模板";
                // sheetName = "产品信息";
                break;
            // 模块信息 模板下载
            case "module":
                // template = new ModuleExport();
                // fileName = "模块信息模板";
                // sheetName = "模块信息";
                break;
            case "producer":
                // template = new ProducerExport();
                // fileName ="人员信息模板";
                // sheetName = "人员信息";
            default:
        }
        if (template == null) {
            throw new BizException(CommonExcEnum.TEMPLATE_NO_EXIST.getWrapper());
        }
        EasyExcelUtil.doExport(response, fileName, sheetName, new ArrayList<>(), template);
    }
}
