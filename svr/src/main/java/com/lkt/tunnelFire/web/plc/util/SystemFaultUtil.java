package com.lkt.tunnelFire.web.plc.util;

import cn.hutool.core.util.ObjectUtil;
import com.lkt.tunnelFire.web.plc.vo.BinaryVO;

/**
 * 系统故障代码转换工具类
 */
public class SystemFaultUtil {

    public static String getFaultCode(BinaryVO binaryVO){

        if(ObjectUtil.isEmpty(binaryVO) || binaryVO.getDecimal() == null || binaryVO.getBinary() == null){
            return "正常";
        }

        Boolean one = (binaryVO.getDecimal() & (1 << 1)) != 0;
        Boolean two = (binaryVO.getDecimal() & (1 << 2)) != 0;
        Boolean three = (binaryVO.getDecimal() & (1 << 3)) != 0;
        Boolean four = (binaryVO.getDecimal() & (1 << 4)) != 0;
        Boolean five = (binaryVO.getDecimal() & (1 << 5)) != 0;
        Boolean zero = (binaryVO.getDecimal() & (1 << 0)) != 0;

        // 构建信息字符串
        StringBuilder status = new StringBuilder();
        if (zero) status.append("缺相, ");
        if (one) status.append("过压, ");
        if (two) status.append("欠压, ");
        if (three) status.append("相序错误, ");
        if (four) status.append("外部电源故障, ");
        if (five) status.append("缺水, ");


        // 去掉最后的逗号和空格
        if (status.length() > 0) {
            status.setLength(status.length() - 2); // 移除最后的 ", "
        } else {
            status.append("正常"); // 如果没有故障信息
        }
        return status.toString();
    }
}
