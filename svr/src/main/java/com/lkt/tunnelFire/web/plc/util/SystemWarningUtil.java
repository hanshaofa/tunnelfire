package com.lkt.tunnelFire.web.plc.util;

import cn.hutool.core.util.ObjectUtil;
import com.lkt.tunnelFire.web.plc.vo.BinaryVO;

/**
 * 系统报警代码转换工具类
 */
public class SystemWarningUtil {

    public static String getFaultCode(BinaryVO binaryVO){

        if(ObjectUtil.isEmpty(binaryVO) || binaryVO.getDecimal() == null || binaryVO.getBinary() == null){
            return "正常";
        }

        Boolean eight = (binaryVO.getDecimal() & (1 << 8)) != 0;

        // 构建信息字符串
        StringBuilder status = new StringBuilder();
        if (eight) status.append("溢流, ");

        // 去掉最后的逗号和空格
        if (status.length() > 0) {
            status.setLength(status.length() - 2); // 移除最后的 ", "
        } else {
            status.append("正常"); // 如果没有故障信息
        }
        return status.toString();
    }
}
