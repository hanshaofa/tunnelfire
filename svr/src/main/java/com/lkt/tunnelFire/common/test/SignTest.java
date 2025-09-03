package com.lkt.tunnelFire.common.test;

import com.itextpdf.text.Document;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;

import java.io.*;


public class SignTest {
    public static void pdfSeal() throws Exception {
        // 章的文件路径
        File zhangFile = new File("D:\\zhang.png");
        // 模板文件路径  tempFile
        File temp = new File("E:\\edu\\file\\2.pdf");
        String canonicalPath1 = temp.getCanonicalPath();
        String path = temp.getPath();
        String absolutePath = temp.getAbsolutePath();
        // 目标文件路径
        File resultFile = new File("D:\\work\\project\\equip-project\\230804goods_server\\result2.pdf");
        // 读取模板文件
        FileInputStream input = new FileInputStream(temp);
        PdfReader reader = new PdfReader(input);
        PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(resultFile));
        Document documentPd = new Document();
        // 通过域名获取所在页和坐标，左下角为起点
        // x = documentPd.getPageSize().getWidth()  595.0F,
        // y = documentPd.getPageSize().getHeight() 842.0F
        float x = documentPd.getPageSize().getWidth() - 200;
        float y = documentPd.getPageSize().getHeight() - 700;
        // 读图片
        //Image image = Image.getInstance("D:\\work\\project\\equip-project\\230804goods_server\\qm.png");
        Image image = Image.getInstance("http://192.168.110.251:83/a125b30c-4d82-4152-9cbc-792ffa797814.jpg");
        // 获取操作的页面
        //PdfContentByte under = stamper.getOverContent(reader.getNumberOfPages());
        //第一页
        PdfContentByte under = stamper.getOverContent(1);
        // 根据域的大小缩放图片
        image.scaleToFit(200, 100);
        // 添加图片
        image.setAbsolutePosition(x, y);
        under.addImage(image);
        stamper.close();
        reader.close();
    }


    /**
     * @param is 输入pdf流，
     * @param os 目标文件输出流
     * @throws Exception
     */
    public static void pdfSeal(InputStream is, OutputStream os, String picUrl) throws Exception {
        // 读取模板文件
        PdfReader reader = new PdfReader(is);
        PdfStamper stamper = new PdfStamper(reader, os);
        Document documentPd = new Document();
        // 通过域名获取所在页和坐标，左下角为起点
        float x = documentPd.getPageSize().getWidth() - 200;
        float y = documentPd.getPageSize().getHeight() - 700;
        // 签字图片 读图片
        Image image = Image.getInstance(picUrl);
        // 获取操作的页面
        //PdfContentByte under = stamper.getOverContent(reader.getNumberOfPages());
        //第一页
        PdfContentByte under = stamper.getOverContent(1);
        // 根据域的大小缩放图片
        image.scaleToFit(200, 100);
        // 添加图片
        image.setAbsolutePosition(x, y);
        under.addImage(image);
        stamper.close();
        reader.close();
    }


    public static void main(String[] args) {
        try {
            pdfSeal();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
