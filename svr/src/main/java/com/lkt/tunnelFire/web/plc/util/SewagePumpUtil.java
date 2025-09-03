package com.lkt.tunnelFire.web.plc.util;

import com.github.xingshuangs.iot.protocol.s7.service.S7PLC;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.result.BizErrWrapper;
import com.lkt.tunnelFire.web.plc.conf.DeepConfig;
import com.lkt.tunnelFire.web.plc.conf.SeConfig;
import com.lkt.tunnelFire.web.plc.plcBean.SewageBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 排污泵 工具类
 */
@Slf4j
@Component
public class SewagePumpUtil {

    private static SeConfig seConfig;

    @Autowired
    public SewagePumpUtil(SeConfig seConfig){
        SewagePumpUtil.seConfig = seConfig;
    }

    /**
     * 开启排污泵
     * todo 现无控制预留功能，待plc添加程序后
     */
    public static void startPump(String ip) {
        S7PLC s7PLC = getS7PLC(ip);
        try {
            s7PLC.writeBoolean("V350.4", true);
            s7PLC.writeBoolean("V350.0", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                log.error("启动控制模拟按钮按下停顿失败");
            }
            s7PLC.writeBoolean("V350.0", false);
        } catch (Exception e) {
            try {
                stopPump(ip);
            } catch (Exception e1) {
                log.error("停止排污泵失败");
            }
            throw new BizException(new BizErrWrapper(5, "开启排污泵失败"));
        } finally {
            s7PLC.writeBoolean("V350.4", false);
        }
        s7PLC.close();
    }

    /**
     * 停止排污泵
     *
     */
    public static void stopPump(String ip) {
        S7PLC s7PLC = getS7PLC(ip);
        try {
            s7PLC.writeBoolean("V350.4", true);
            s7PLC.writeBoolean("V350.1", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                log.error("停泵控制模拟按钮按下停顿失败");
            }
            s7PLC.writeBoolean("V350.1", false);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "停止排污泵失败"));
        } finally {
            s7PLC.writeBoolean("V350.4", false);
        }
        s7PLC.close();
    }


    /**
     * VW160	40005	污水液位过高设定	32位浮点数
     */
    public static void setHighPressureValue(String ip, float value) {
        highLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW160	过高压力设定	32位浮点数
        try {
            s7PLC.writeFloat32("VW160", value);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置高液位值失败"));
        }
        s7PLC.close();
    }

    /**
     * VW164	40007	污水液位过低设定	32位浮点数
     */
    public static void setLowPressureValue(String ip, float value) {
        lowLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW164	过低压力设定	32位浮点数
        try {
            s7PLC.writeFloat32("VW164", value);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置低液位值失败"));
        }
        s7PLC.close();
    }

    /**
     * 切换到手动模式
     * VW502		排污手动/自动	0手动/1自动
     */
    public static void switchManualMode(String ip) {
        switchMode(ip, 0);
    }

    /**
     * 切换到自动模式
     * VW502		排污手动/自动	0手动/1自动
     */
    public static void switchAutoMode(String ip) {
        switchMode(ip, 1);
    }


    /**
     * 切换模式
     * VW502		排污手动/自动	0手动/1自动
     */
    public static void switchMode(String ip, int mode) {
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW238	手自动模式	0 手动 1自动
        try {
            s7PLC.writeUInt16("VW502", mode);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "切换模式失败"));
        }
        s7PLC.close();
    }


    /**
     * 读取排污泵数据
     */
    public static SewageBean readBean(String ip) {
        // 读取主泵数据
        return S7PlcUtil.readBean(ip, SewageBean.class);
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
        if (h <= seConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置高限值不能低于低限值" + seConfig.getLowLimit() + "，请重新设置！"));
        }
        if (h > seConfig.getHighLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值超过高限，不能大于" + seConfig.getHighLimit() + ",请重新设置！"));
        }

    }

    private static void lowLimitCheck(Float l) {
        if (l < 0 || l < seConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值不在低限范围内，须在0~" + seConfig.getLowLimit() + "范围内，请重新设置！"));
        }

    }
}
