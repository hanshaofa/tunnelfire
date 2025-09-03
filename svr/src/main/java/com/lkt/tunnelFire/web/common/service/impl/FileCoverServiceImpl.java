package com.lkt.tunnelFire.web.common.service.impl;

import com.aspose.cells.Workbook;
import com.aspose.slides.Presentation;
import com.aspose.words.Document;
import com.lkt.tunnelFire.web.common.service.FileCoverService;
import com.lkt.tunnelFire.web.common.util.Base64Util;
import com.lkt.tunnelFire.web.common.util.LicenseCheckUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@Slf4j
@Service("fileCoverService")
public class FileCoverServiceImpl implements FileCoverService {

    public FileCoverServiceImpl() {
    }


    @Override
    public String coverFile2Pdf(String source, String sourceType) throws Exception {
        return Base64Util.encode(this.coverFile2Pdf(Base64Util.decode(source), sourceType));
    }

    @Override
    public byte[] coverFile2Pdf(byte[] bytes, String sourceType) throws Exception {
        if ("WORD".equalsIgnoreCase(sourceType)) {
            return this.word2Pdf(bytes);
        } else if ("EXCEL".equalsIgnoreCase(sourceType)) {
            return this.excel2Pdf(bytes);
        } else if ("PPT".equalsIgnoreCase(sourceType)) {
            return this.ppt2Pdf(bytes);
        } else {
            throw new Exception("无效的源文件类型!");
        }
    }

    private byte[] excel2Pdf(byte[] bytes) throws Exception {
        InputStream inputStream = null;
        ByteArrayOutputStream outputStream = null;
        if (!LicenseCheckUtil.checkExeclLicense()) {
            throw new Exception("验证Licence出错.......");
        } else {
            try {
                inputStream = new ByteArrayInputStream(bytes);
                Workbook wb = new Workbook(inputStream);
                outputStream = new ByteArrayOutputStream();
                wb.save(outputStream, 13);
                byte[] var5 = outputStream.toByteArray();
                return var5;
            } catch (Exception var9) {
                log.error("excel to pdf error..", var9);
            } finally {
                if (null != inputStream) {
                    inputStream.close();
                }

                if (null != outputStream) {
                    outputStream.close();
                }

            }

            return null;
        }
    }

    private byte[] word2Pdf(byte[] bytes) throws Exception {
        InputStream inputStream = null;
        ByteArrayOutputStream outputStream = null;
        if (!LicenseCheckUtil.checkWordLicense()) {
            throw new Exception("验证Licence出错.......");
        } else {
            try {
                inputStream = new ByteArrayInputStream(bytes);
                outputStream = new ByteArrayOutputStream();
                Document doc = new Document(inputStream);
                doc.save(outputStream, 40);
                byte[] var5 = outputStream.toByteArray();
                return var5;
            } catch (Exception var9) {
                log.error("word to pdf error..", var9);
            } finally {
                if (null != inputStream) {
                    inputStream.close();
                }

                if (null != outputStream) {
                    outputStream.close();
                }

            }

            return null;
        }
    }

    private byte[] ppt2Pdf(byte[] bytes) throws Exception {
        InputStream inputStream = null;
        ByteArrayOutputStream outputStream = null;
        if (!LicenseCheckUtil.checkPptLicense()) {
            throw new Exception("验证Licence出错.......");
        } else {
            try {
                inputStream = new ByteArrayInputStream(bytes);
                outputStream = new ByteArrayOutputStream();
                Presentation ppt = new Presentation(inputStream);
                ppt.save(outputStream, com.aspose.slides.SaveFormat.Pdf);

                byte[] var5 = outputStream.toByteArray();
                return var5;
            } catch (Exception var9) {
                log.error("ppt to pdf error..", var9);
            } finally {
                if (null != inputStream) {
                    inputStream.close();
                }

                if (null != outputStream) {
                    outputStream.close();
                }

            }

            return null;
        }
    }
}
