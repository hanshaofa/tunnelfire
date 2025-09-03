package com.lkt.tunnelFire.web.plc.util;

import cn.hutool.core.util.ObjectUtil;
import com.lkt.tunnelFire.web.plc.vo.BinaryVO;

/**
 * 泵故障代码转换工具类
 */
public class PumpFaultUtil {


    public static String  getFaultCode(BinaryVO binaryVO){

        if(ObjectUtil.isEmpty(binaryVO) || binaryVO.getDecimal() == null || binaryVO.getBinary() == null){
            return "正常";
        }
        Boolean one = (binaryVO.getDecimal() & (1 << 1)) != 0;
        Boolean two = (binaryVO.getDecimal() & (1 << 2)) != 0;
        Boolean three = (binaryVO.getDecimal() & (1 << 3)) != 0;
        Boolean four = (binaryVO.getDecimal() & (1 << 4)) != 0;
        Boolean five = (binaryVO.getDecimal() & (1 << 5)) != 0;
        Boolean six = (binaryVO.getDecimal() & (1 << 6)) != 0;
        Boolean seven = (binaryVO.getDecimal() & (1 << 7)) != 0;
        Boolean eight = (binaryVO.getDecimal() & (1 << 8)) != 0;
        Boolean nine = (binaryVO.getDecimal() & (1 << 9)) != 0;
        Boolean ten = (binaryVO.getDecimal() & (1 << 10)) != 0;
        Boolean zero = (binaryVO.getDecimal() & (1 << 0)) != 0;

        // 构建信息字符串
        StringBuilder status = new StringBuilder();
        if (zero) status.append("过载, ");
        if (one) status.append("欠载, ");
        if (two) status.append("三相不平衡, ");
        if (three) status.append("断路器反馈, ");
        if (four) status.append("故障反馈, ");
        if (five) status.append("超温, ");
        if (six) status.append("漏水, ");
        if (seven) status.append("故障测试, ");
        if (eight) status.append("漏油, ");
        if (nine) status.append("堵转, ");
        if (ten) status.append("频繁启停, ");

        // 去掉最后的逗号和空格
        if (status.length() > 0) {
            status.setLength(status.length() - 2); // 移除最后的 ", "
        } else {
            status.append("正常"); // 如果没有故障信息
        }
        return status.toString();
    }

}
