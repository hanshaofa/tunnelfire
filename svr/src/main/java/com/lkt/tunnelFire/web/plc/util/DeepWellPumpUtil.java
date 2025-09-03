package com.lkt.tunnelFire.web.plc.util;

import com.github.xingshuangs.iot.protocol.s7.service.S7PLC;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.result.BizErrWrapper;
import com.lkt.tunnelFire.web.plc.conf.DeepConfig;
import com.lkt.tunnelFire.web.plc.conf.MainConfig;
import com.lkt.tunnelFire.web.plc.plcBean.DeepWellBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 深井泵工具类
 */
@Slf4j
@Component
public class DeepWellPumpUtil {
    private static DeepConfig deepConfig;

    @Autowired
    public DeepWellPumpUtil(DeepConfig deepConfig){
        DeepWellPumpUtil.deepConfig = deepConfig;
    }

    /**
     * 启泵
     */
    public static void startPump(String ip) {
        // 4	VW240	40045	轮泵功能配置	0 轮泵关闭 1 轮泵开启
        S7PLC s7PLC = getS7PLC(ip);
        try {
            s7PLC.writeBoolean("v262.2", true);
            s7PLC.writeBoolean("v262.0", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                log.error("启动控制模拟按钮按下停顿失败");
            }
            s7PLC.writeBoolean("v262.0", false);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "开启深井泵失败"));
        } finally {
            s7PLC.writeBoolean("v262.2", false);
        }
        s7PLC.close();
    }

    /**
     * 停泵
     */
    public static void stopPump(String ip) {
        // 4	VW240	40045	轮泵功能配置	0 轮泵关闭 1 轮泵开启
        S7PLC s7PLC = getS7PLC(ip);
        try {
            s7PLC.writeBoolean("v262.2", true);
            s7PLC.writeBoolean("v262.1", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            s7PLC.writeBoolean("v262.1", false);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "停止深井泵失败"));
        } finally {
            s7PLC.writeBoolean("v262.2", false);
        }
        s7PLC.close();
    }

    // VW236	40043	手自动模式	0 手动 1自动

    /**
     * 设置手动
     * vw602		手动/自动	0手动/1自动
     */
    public static void switchManualMode(String ip) {
        switchMode(ip, 0);
    }

    /**
     * 设置自动
     * vw602		手动/自动	0手动/1自动
     */
    public static void switchAutoMode(String ip) {
        switchMode(ip, 1);
    }


    /**
     * 设置模式
     * VW602		手动/自动	0手动/1自动
     */
    public static void switchMode(String ip, int mode) {
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // vw602		手动/自动	0手动/1自动
        try {
            s7PLC.writeUInt16("VW602", mode);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "切换手自动模式失败，连接超时！"));
        }
        s7PLC.close();
    }


    /**
     * VW160	40005	水箱液位过高设定	32位浮点数
     */
    public static void setHighPressureValue(String ip, float value) {
        highLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // VW160	40005	水箱液位过高设定	32位浮点数
        try {
            s7PLC.writeFloat32("VW160", value);
            s7PLC.close();
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置高液位值失败"));
        }
        s7PLC.close();
    }

    /**
     * VW164	40007	水箱液位过低设定	32位浮点数
     */
    public static void setLowPressureValue(String ip, float value) {
        lowLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // VW164	40007	水箱液位过低设定	32位浮点数
        try {
            s7PLC.writeFloat32("VW164", value);
            s7PLC.close();
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置低液位值失败"));
        }
        s7PLC.close();
    }


    /**
     * 读取深井泵数据
     */
    public static DeepWellBean readBean(String ip) {
        // 读取主泵数据
        return S7PlcUtil.readBean(ip, DeepWellBean.class);
    }


    /**
     * 创建连接
     *
     * @param ip
     * @return
     */
    private static S7PLC getS7PLC(String ip) {
        // 创建连接
        S7PLC s7PLC = S7PlcUtil.createConnect(ip);
        return s7PLC;
    }


    private static void highLimitCheck(Float h) {
        if (h < 0) {
            throw new BizException(new BizErrWrapper(1, "设置高限值不能等于零，请重新设置！"));
        }
        if (h <= deepConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置高限值不能低于低限值" + deepConfig.getLowLimit() + "，请重新设置！"));
        }
        if (h > deepConfig.getHighLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值超过高限，不能大于" + deepConfig.getHighLimit() + ",请重新设置！"));
        }

    }

    private static void lowLimitCheck(Float l) {
        if (l < 0 || l < deepConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值不在低限范围内，须在0~" + deepConfig.getLowLimit() + "范围内，请重新设置！"));
        }

    }
}
