package com.lkt.tunnelFire.web.plc.util;

import com.github.xingshuangs.iot.protocol.s7.service.S7PLC;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.result.BizErrWrapper;
import com.lkt.tunnelFire.web.plc.conf.SeConfig;
import com.lkt.tunnelFire.web.plc.conf.StaConfig;
import com.lkt.tunnelFire.web.plc.plcBean.StabilizBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 稳压泵工具类
 */
@Slf4j
@Component
public class StabilizPumpUtil {

    private static StaConfig staConfig;

    @Autowired
    public StabilizPumpUtil(StaConfig staConfig){
        StabilizPumpUtil.staConfig = staConfig;
    }


    /**
     * 开启排污泵
     * todo 现无控制预留功能，待plc添加程序后
     */
    public static void startPump(String ip) {
        S7PLC s7PLC = getS7PLC(ip);
        try {
            s7PLC.writeBoolean("V350.5", true);
            s7PLC.writeBoolean("V350.2", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                log.error("启动控制模拟按钮按下停顿失败");
            }
            s7PLC.writeBoolean("V350.2", false);
        } catch (Exception e) {
            try {
                stopPump(ip);
            } catch (Exception e1) {
                log.error("停止排污泵失败");
            }
            throw new BizException(new BizErrWrapper(5, "开启稳压泵失败"));
        } finally {
            s7PLC.writeBoolean("V350.5", false);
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
            s7PLC.writeBoolean("V350.5", true);
            s7PLC.writeBoolean("V350.3", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                log.error("停泵控制模拟按钮按下停顿失败");
            }
            s7PLC.writeBoolean("V350.3", false);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "停止稳压泵失败"));
        } finally {
            s7PLC.writeBoolean("V350.5", false);
        }
        s7PLC.close();
    }


    /**
     * VW168	40009	管道压力过高设定	32位浮点数
     */
    public static void setHighPressureValue(String ip, float value) {
        highLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW160	过高压力设定	32位浮点数
        try {
            s7PLC.writeFloat32("VW168", value);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置高管道压力值失败"));
        }
        s7PLC.close();
    }

    /**
     * VW172	40011	管道压力过低设定	32位浮点数
     */
    public static void setLowPressureValue(String ip, float value) {
        lowLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW164	过低压力设定	32位浮点数
        try {
            s7PLC.writeFloat32("VW172", value);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置低管道压力值失败"));
        }
        s7PLC.close();
    }

    /**
     * 切换到手动模式
     * VW552		稳压手动/自动	0手动/1自动
     */
    public static void switchManualMode(String ip) {
        switchMode(ip, 0);
    }

    /**
     * 切换到自动模式
     * VW552		稳压手动/自动	0手动/1自动
     */
    public static void switchAutoMode(String ip) {
        switchMode(ip, 1);
    }


    /**
     * 切换模式
     * VW324	40087	手自动模式	0 手动 1自动
     * VW552		稳压手动/自动	0手动/1自动
     */
    public static void switchMode(String ip, int mode) {
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW238	手自动模式	0 手动 1自动
        try {
            s7PLC.writeUInt16("VW552", mode);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "切换模式失败"));
        }
        s7PLC.close();
    }

    /**
     * 读取稳压泵数据
     *
     * @param ip
     * @return
     */
    public static StabilizBean readBean(String ip) {
        // 读取主泵数据
        return S7PlcUtil.readBean(ip, StabilizBean.class);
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
        if (h <= staConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置高限值不能低于低限值" + staConfig.getLowLimit() + "MP，请重新设置！"));
        }
        if (h > staConfig.getHighLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值超过高限，不能大于" + staConfig.getHighLimit() + "MP,请重新设置！"));
        }

    }

    private static void lowLimitCheck(Float l) {
        if (l < 0 || l < staConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值不在低限范围内，须在0~" + staConfig.getLowLimit() + "范围内，请重新设置！"));
        }

    }
}
