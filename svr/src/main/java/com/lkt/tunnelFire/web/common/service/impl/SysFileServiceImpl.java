package com.lkt.tunnelFire.web.common.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.common.cache.CacheManager;
import com.lkt.tunnelFire.common.exception.SysException;
import com.lkt.tunnelFire.common.result.SysErrorEnum;
import com.lkt.tunnelFire.common.utils.MD5Util;
import com.lkt.tunnelFire.web.common.entity.SysFile;
import com.lkt.tunnelFire.web.common.mapper.SysFileMapper;
import com.lkt.tunnelFire.web.common.service.SysFileService;
import com.lkt.tunnelFire.web.user.constant.SysConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.UUID;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-16
 */
@Slf4j
@Service
public class SysFileServiceImpl extends ServiceImpl<SysFileMapper, SysFile> implements SysFileService {

    @Value("${upload.fileServerAddr}")
    private String fileServerAddr;
    @Value("${upload.filePath}")
    private String filePath;


    @Override
    public String upload(MultipartFile multipartFile) {
        SysFile sysFile = new SysFile();
        //计算文件md5
        try {
            String fileName = multipartFile.getOriginalFilename();
            if (StringUtils.isEmpty(fileName)) {
                return "文件名称不能为空";
            }
            //文件输入流
            String name = "";
            String suffixes = "";
            InputStream inputStream = multipartFile.getInputStream();
            if (fileName.contains(".jar")) {
                name = fileName;
                suffixes = "jar";
            } else {
                String[] split = fileName.split("\\.");
                //文件名称
                name = split[0];
                //文件后缀
                suffixes = split[1];
            }
            sysFile.setName(name);
            sysFile.setSuffixes(suffixes);
            String addr = fileServerAddr;
            sysFile.setPath(filePath);
            //uuid做文件名称
            String uuid = UUID.randomUUID().toString();
            sysFile.setUrl(addr + "/" + uuid + "." + suffixes);


            FileOutputStream fos = new FileOutputStream(filePath + uuid + "." + suffixes);
            byte[] buffer = new byte[1024 * 1024];
            int len = 0;
            while ((len = inputStream.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
            }

            //文件md5 值
            String fileMD5 = MD5Util.getFileMD5(inputStream);
            sysFile.setMd5(fileMD5);
            this.save(sysFile);
            fos.close();
            inputStream.close();
            return sysFile.getUrl();
        } catch (IOException e) {
            log.error(e.getMessage());
            throw new SysException(SysErrorEnum.FILE_UPLOAD_ERROR);
        }

    }

    @Override
    public String upload(InputStream inputStream, String suffixes) throws IOException {
        //文件输入流
        //uuid做文件名称
        String uuid = UUID.randomUUID().toString();
        String filePath = CacheManager.getSysConfig(SysConstants.FILE_PATH);
        FileOutputStream fos = new FileOutputStream(filePath + uuid + "." + suffixes);
        byte[] buffer = new byte[1024 * 1024];
        int len = 0;
        while ((len = inputStream.read(buffer)) > 0) {
            fos.write(buffer, 0, len);
        }
        fos.close();
        inputStream.close();
        String addr = CacheManager.getSysConfig(SysConstants.FILE_ADDR);
        return addr + "/" + uuid + "." + suffixes;

    }

    @Override
    public List<SysFile> getBakByType(String type, Integer limit) {
        QueryWrapper<SysFile> sysFileQueryWrapper = new QueryWrapper<>();
        sysFileQueryWrapper.lambda().eq(SysFile::getType, type);
        sysFileQueryWrapper.lambda().orderByDesc(SysFile::getCreateTime);
        sysFileQueryWrapper.last(" limit " + limit);
        return this.list(sysFileQueryWrapper);
    }

    @Override
    public List<SysFile> getLastBakFile() {
        QueryWrapper<SysFile> sysFileQueryWrapper = new QueryWrapper<>();
        sysFileQueryWrapper.lambda().eq(SysFile::getType, "2");
        sysFileQueryWrapper.lambda().orderByDesc(SysFile::getCreateTime);


        return this.list(sysFileQueryWrapper);

    }
}
