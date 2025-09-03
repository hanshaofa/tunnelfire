package com.lkt.tunnelFire.common.test;


import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPageEvent;
import com.itextpdf.text.pdf.PdfWriter;

public class Signature implements PdfPageEvent {
    private static final int FONT_SIZE = 14;
    private static final int IMAGE_SIZE = 100;
    private final String imagePath;
    private final String signatureText;

    public Signature(String imagePath, String signatureText) {
        this.imagePath = imagePath;
        this.signatureText = signatureText;
    }

    @Override
    public void onOpenDocument(PdfWriter pdfWriter, Document document) {

    }

    @Override
    public void onStartPage(PdfWriter pdfWriter, Document document) {

    }

    @Override
    public void onEndPage(PdfWriter writer, Document document) {
        try {
            // 添加签名
            Image image = Image.getInstance(imagePath);
            image.scaleAbsolute(IMAGE_SIZE, IMAGE_SIZE);
            image.setAbsolutePosition((document.getPageSize().getWidth() - image.getScaledWidth()) / 2,
                    (document.getPageSize().getHeight() - image.getScaledHeight()) / 2);

            // 添加盖章
            PdfContentByte canvas = writer.getDirectContent();
            BaseFont font = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
            canvas.beginText();
            canvas.setFontAndSize(font, FONT_SIZE);
            canvas.showTextAligned(Element.ALIGN_CENTER, signatureText,
                    document.getPageSize().getWidth() - 80, 120, 0);
            canvas.endText();
            canvas.addImage(image);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onCloseDocument(PdfWriter pdfWriter, Document document) {

    }

    @Override
    public void onParagraph(PdfWriter pdfWriter, Document document, float v) {

    }

    @Override
    public void onParagraphEnd(PdfWriter pdfWriter, Document document, float v) {

    }

    @Override
    public void onChapter(PdfWriter pdfWriter, Document document, float v, Paragraph paragraph) {

    }

    @Override
    public void onChapterEnd(PdfWriter pdfWriter, Document document, float v) {

    }

    @Override
    public void onSection(PdfWriter pdfWriter, Document document, float v, int i, Paragraph paragraph) {

    }

    @Override
    public void onSectionEnd(PdfWriter pdfWriter, Document document, float v) {

    }

    @Override
    public void onGenericTag(PdfWriter pdfWriter, Document document, Rectangle rectangle, String s) {

    }
}
