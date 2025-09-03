package com.lkt.tunnelFire.web.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.entity.SysFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-16
 */
public interface SysFileService extends IService<SysFile> {
    /**
     * 文件上传
     *
     * @param multipartFile 文件类
     */
    String upload(MultipartFile multipartFile);

    /**
     * 文件上传
     *
     * @param inputStream 文件类
     */
    String upload(InputStream inputStream, String suffixes) throws IOException;

    /**
     * @param type 类型
     * @return 文件列表
     */
    List<SysFile> getBakByType(String type, Integer limit);

    /**
     * @return SysFile
     */
    List<SysFile> getLastBakFile();


}
