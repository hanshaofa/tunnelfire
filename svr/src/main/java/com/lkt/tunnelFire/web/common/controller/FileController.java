package com.lkt.tunnelFire.web.common.controller;


import com.lkt.tunnelFire.web.common.service.SysFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * 文件管理模块
 *
 * @author 肖强
 * 2022年4月29日
 */
@Api(tags = "文件管理")
@Controller
@Validated
@RequestMapping("/file")
@RestController
public class FileController {
    @Autowired
    private SysFileService sysFileService;

    /**
     * 文件上传
     */
    @ApiOperation("文件上传")
    @PostMapping("/upload")
    public String upload(@RequestBody MultipartFile file) {
       return sysFileService.upload(file);
    }

    @ApiOperation("文件批量上传")
    @PostMapping("/uploadBatch")
    public  List<String> uploadMultipleFiles(@RequestParam("files") List<MultipartFile> files)  {
        //String[] paths = new String[files.size()];
        List<String> paths = new ArrayList<>();
        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                // 处理每个文件的逻辑
                String upload = sysFileService.upload(file);
                paths.add(upload);
            }
        }

        return paths;
    }

}
