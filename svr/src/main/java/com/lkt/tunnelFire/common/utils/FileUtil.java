package com.lkt.tunnelFire.common.utils;

import com.lkt.tunnelFire.common.exception.UserTipsException;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * @author luoliang
 */
public class FileUtil {


    /**
     * 图片保存
     *
     * @param file
     * @param path
     * @return
     * @throws IOException
     */
    public static String saveImg(MultipartFile file, String path) throws IOException {

        List<String> allowType =
                Arrays.asList("image/bmp", "image/png", "image/gif", "image/jpg", "image/jpeg", "image/pjpeg");
        if (file != null && !allowType.contains(file.getContentType())) {
            throw new UserTipsException("请上传图片格式文件！");
        }
        return FileUtil.saveFile(file, path);

    }

    /**
     * 文件保存
     *
     * @param file
     * @param path
     * @return
     * @throws IOException
     */
    public static String saveFile(MultipartFile file, String path) throws IOException {

        //源名称
        String fileName = file.getOriginalFilename();
        //全路径名称
        String fullPath = path +File.separator+ System.currentTimeMillis() + fileName.substring(fileName.lastIndexOf('.'));

        File f = new File(fullPath);
        //判断父目录是否存在
        if (!f.getParentFile().exists()) {
            f.getParentFile().mkdirs();
        }
        file.transferTo(f);
        return fullPath;
    }



}