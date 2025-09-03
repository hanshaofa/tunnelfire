package com.lkt.tunnelFire.web.common.dto;

import com.itextpdf.text.Image;
import lombok.Data;

@Data
public class PdfContentDTO {
   private Image image;
   private String contents;
}
