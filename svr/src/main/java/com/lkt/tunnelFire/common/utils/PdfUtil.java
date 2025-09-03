package com.lkt.tunnelFire.common.utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.lkt.tunnelFire.web.common.dto.PdfContentDTO;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class PdfUtil {


    public static void convertPdf(List<PdfContentDTO> contentDTOS, String path) {



        Rectangle rectangle = new Rectangle(50, 30);
        Document document = new Document(rectangle, 0, 0, 0, 0);
        //设置文档页边距
        document.setMargins(0, 0, 0, 0);
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(path);
            PdfWriter writer = PdfWriter.getInstance(document, fos);
            //打开文档
            document.open();

            //图片居中
            for (PdfContentDTO contentDTO : contentDTOS) {
                Image image = contentDTO.getImage();
                String contents = contentDTO.getContents();
                //设置图片位置的x轴和y周
                image.setAbsolutePosition(0, 0);
                //设置图片的宽度和高度
                image.scaleAbsolute(50, 30);
                //将图片1添加到pdf文件中
                image.setAlignment(Image.ALIGN_LEFT);
                //新建一页添加图片
                document.add(image);
                document.newPage();

            }
        } catch (Exception ioe) {
            System.out.println(ioe.getMessage());
        } finally {
            //关闭文档
            document.close();
            try {
                fos.flush();
                fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
