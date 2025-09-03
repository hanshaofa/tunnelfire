package com.lkt.tunnelFire.web.common.util;

import com.aspose.words.License;
import com.lkt.tunnelFire.web.common.service.impl.FileCoverServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;

public class LicenseCheckUtil {
    private static final Logger logger = LoggerFactory.getLogger(FileCoverServiceImpl.class);
    private static final String WORD_LICECE = "license_word.xml";
    private static final String EXECL_LICECE = "license_excel.xml";

    public LicenseCheckUtil() {
    }

    public static boolean checkWordLicense() {
        boolean result = false;
        InputStream wordIn = null;

        try {
            //wordIn = LicenseCheckUtil.class.getClassLoader().getResourceAsStream("license_word.xml");
            ClassPathResource classPathResource = new ClassPathResource("license/license_word.xml");
            wordIn = classPathResource.getInputStream();
            License aposeLic = new License();
            aposeLic.setLicense(wordIn);
            result = true;
        } catch (Exception var11) {
            logger.error("check Word licence error", var11);
        } finally {
            if (wordIn != null) {
                try {
                    wordIn.close();
                } catch (IOException var10) {
                }
            }

        }

        return result;
    }

    public static boolean checkExeclLicense() {
        boolean result = false;
        InputStream execlIn = null;

        try {
            //execlIn = LicenseCheckUtil.class.getClassLoader().getResourceAsStream("license_excel.xml");
            ClassPathResource classPathResource = new ClassPathResource("license/license_excel.xml");
            execlIn = classPathResource.getInputStream();
            com.aspose.cells.License aposeLic = new com.aspose.cells.License();
            aposeLic.setLicense(execlIn);
            result = true;
        } catch (Exception var11) {
            logger.error("check Execl licence error", var11);
        } finally {
            if (execlIn != null) {
                try {
                    execlIn.close();
                } catch (IOException var10) {
                }
            }

        }

        return result;
    }


    public static boolean checkPptLicense() {
        boolean result = false;
        InputStream pptIn = null;

        try {
            //execlIn = LicenseCheckUtil.class.getClassLoader().getResourceAsStream("license_excel.xml");
            ClassPathResource classPathResource = new ClassPathResource("license/license_ppt.xml");
            pptIn = classPathResource.getInputStream();
            com.aspose.slides.License aposeLic = new com.aspose.slides.License();
            aposeLic.setLicense(pptIn);
            result = true;
        } catch (Exception var11) {
            logger.error("check PPT licence error", var11);
        } finally {
            if (pptIn != null) {
                try {
                    pptIn.close();
                } catch (IOException var10) {
                }
            }

        }

        return result;
    }
}
