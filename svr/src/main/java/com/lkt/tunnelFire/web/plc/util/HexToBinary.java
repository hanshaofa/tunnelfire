package com.lkt.tunnelFire.web.plc.util;

import com.lkt.tunnelFire.web.plc.vo.BinaryVO;

/**
 * 十六进制转换为十进制和二进制 工具类
 */
public class HexToBinary {

    public static BinaryVO hexToBinary(Object hex) {

        BinaryVO binaryVO = new BinaryVO();

        if(hex instanceof String){
            // 去掉前缀并转换为十进制
            String s = (String)hex;
            int decimal = Integer.parseInt(s.substring(2), 16);
            // 将十进制数转换为二进制
            String binary = Integer.toBinaryString(decimal);
            binaryVO.setDecimal(decimal);
            binaryVO.setBinary(binary);
        }else if(hex instanceof Integer){
            binaryVO.setDecimal((Integer)hex);
            String binaryString = Integer.toBinaryString((Integer) hex);
            binaryVO.setBinary(binaryString);
        }
        return binaryVO;
    }
}
