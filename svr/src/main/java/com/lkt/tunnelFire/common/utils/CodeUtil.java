package com.lkt.tunnelFire.common.utils;

public class CodeUtil {
    /**
     * 上传下一个编码
     *
     * @param pos 当前位置
     * @return 编码
     */
    public static String genCode(Integer pos) {
        if(pos<10){
            return "0000"+pos;
        }
        if(pos<100){
            return "000"+pos;
        }
        if(pos<1000){
            return "00"+pos;
        }
        if(pos<10000){
            return "0"+pos;
        }
        return pos+"";
    }
}
