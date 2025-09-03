package com.lkt.tunnelFire.common.utils;

public class QrCodeUtils {

//    private static final Log log = LogFactory.getLog(QrCodeUtil.class);
//
//
//    // 设置默认参数，可以根据需要进行修改
//    private static final int QRCOLOR = 0xFF000000; // 默认是黑色
//    private static final int BGWHITE = 0xFFFFFFFF; // 背景颜色
//    private static final int WIDTH = 180; // 二维码宽
//    private static final int HEIGHT = 180; // 二维码高
//    private static final int CANVAS_HEIGHT = 180;
//    private static final int CANVAS_WIDTH = 595;
//
//    private static Map<EncodeHintType, Object> hints = new HashMap<EncodeHintType, Object>() {
//        private static final long serialVersionUID = 1L;
//
//        {
//            put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);// 设置QR二维码的纠错级别（H为最高级别）具体级别信息
//            put(EncodeHintType.CHARACTER_SET, "utf-8");// 设置编码方式
//            put(EncodeHintType.MARGIN, 0);
//        }
//    };
//
//    public static BufferedImage createDeviceQr(Font font, DeviceDTO deviceDTO) throws WriterException {
//
//        MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
//
//        BitMatrix bm = multiFormatWriter.encode(deviceDTO.getSno(), BarcodeFormat.QR_CODE, WIDTH, HEIGHT, hints);
//        // 创建一个图片缓冲区存放二维码图片
//        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
//        // 开始利用二维码数据创建Bitmap图片，分别设为黑（0xFFFFFFFF）白（0xFF000000）两色
//        for (int x = 0; x < WIDTH; x++) {
//            for (int y = 0; y < HEIGHT; y++) {
//                image.setRGB(x, y, bm.get(x, y) ? QRCOLOR : BGWHITE);
//            }
//        }
//        // 1、在内存创建图片缓冲区 这里设置画板的宽高和类型
//        BufferedImage outImage = new BufferedImage(CANVAS_WIDTH, CANVAS_HEIGHT, BufferedImage.TYPE_4BYTE_ABGR);
//
//        // 2、创建画布，获取图像对象
//        Graphics2D outg = outImage.createGraphics();
//
//        // 3、抗锯齿，防止模糊
//        RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//        rh.put(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
//        rh.put(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
//        outg.setRenderingHints(rh);
//        // 设置文字颜色为黑色
//        outg.setColor(Color.BLACK);
//        // 字体、字型、字号
//        outg.setFont(font);
//        int max = getMax(deviceDTO, outg);
//
//
//        // 4、在画布上画上二维码 X轴Y轴，宽度高度（X轴贴最右侧 500 - WIDTH）
//        outg.drawImage(image, max + 40, 0, image.getWidth(), image.getHeight(), null);
//
//        // drawString(文字信息、x轴、y轴)方法根据参数设置文字的坐标轴 ，根据需要来进行调整
//
//        outg.drawString(deviceDTO.getName(), 20, 30);
//        outg.drawString(deviceDTO.getSystem(), 20, 62);
//        outg.drawString(deviceDTO.getInstall(), 20, 94);
//        outg.drawString(deviceDTO.getAccess(), 20, 126);
//        outg.drawString(deviceDTO.getSno(), 20, 160);
//
//        outg.dispose();
//        outImage.flush();
//        image = outImage;
//
//        image.flush();
//        return image;
//
//    }
//
//    public static void drawLogoQRCode(DeviceDTO deviceDTO) {
//
//
//        FileOutputStream fileOutputStream = null;
//
//        try {
//            // 保存路径输出流，将图片输出到指定路径
//            fileOutputStream = new FileOutputStream("E:\\file\\12" + ".png");
//            Font fontChinese = new Font("黑体", Font.PLAIN, 16);
//            BufferedImage image = createDeviceQr(fontChinese,deviceDTO);
//
//            boolean createQRCode = ImageIO.write(image, "png", fileOutputStream);
//
//        } catch (WriterException | IOException e) {
//            log.error("二维码写入IO流异常", e);
//        } finally {
//            try {
//                if (null != fileOutputStream) {
//                    fileOutputStream.flush();
//                    fileOutputStream.close();
//                }
//            } catch (IOException ioe) {
//                log.error("二维码关流异常", ioe);
//            }
//        }
//    }
//
//
//    public static void main(String[] args) throws Exception {
//
//
//        DeviceDTO deviceDTO = new DeviceDTO("测试装备1","A-系统","2022年5月1日","2022年5月1日","11122233344455");
//
//        drawLogoQRCode(deviceDTO);
//    }
//
//    private static int getMax(DeviceDTO deviceDTO, Graphics2D outg) {
//
//        List<Integer> list = new ArrayList<>();
//        list.add(outg.getFontMetrics().stringWidth(deviceDTO.getName()));
//        list.add(outg.getFontMetrics().stringWidth(deviceDTO.getAccess()));
//        list.add(outg.getFontMetrics().stringWidth(deviceDTO.getInstall()));
//        list.add(outg.getFontMetrics().stringWidth(deviceDTO.getSno()));
//        list.add(outg.getFontMetrics().stringWidth(deviceDTO.getSystem()));
//        list.sort(Comparator.comparing(m -> m));
//        return list.get(list.size() - 1);
//    }
}
