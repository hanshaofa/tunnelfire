package com.lkt.tunnelFire.web.plc.util;

import com.github.xingshuangs.iot.protocol.s7.service.S7PLC;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.result.BizErrWrapper;
import com.lkt.tunnelFire.web.plc.conf.MainConfig;
import com.lkt.tunnelFire.web.plc.plcBean.MainBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 主泵工具类
 */
@Slf4j
@Component
public class MainPumpUtil {
    private static MainConfig mainConfig;

    @Autowired
    public MainPumpUtil(MainConfig mainConfig){
        MainPumpUtil.mainConfig = mainConfig;
    }

    /**
     * s
     * 主泵启动
     * V220.0	40032	启动	9位启动
     * V220.1	40032	停止	10位停止
     * V220.2	40032	远程控制	11位远程
     */
    public static void startPump(String ip) {
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 启动
        try {
            s7PLC.writeBoolean("v220.2", true);
            s7PLC.writeBoolean("v220.0", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                log.error("启动控制模拟按钮按下停顿失败");
            }
            s7PLC.writeBoolean("v220.0", false);
            while(1==1){
                MainBean mainBean = readBean(ip);
                if(mainBean.getPipePressure()>=mainBean.getHighPressureValue()){
                    stopPump(ip);
                    log.info("达到最高压力值，停止主泵");
                    break;
                }
                if(mainBean.getOnePumpWorkStatus()==0 && mainBean.getTwoPumpWorkStatus() == 0){
                    log.info("主泵已停止");
                    break;
                }
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            try {
                stopPump(ip);
            } catch (Exception e1) {
                log.error("停止主泵失败");
            }
            throw new BizException(new BizErrWrapper(5, "主泵启动失败"));
        } finally {
            s7PLC.writeBoolean("v220.2", false);
        }
        s7PLC.close();

    }

    /**
     * 主泵停止
     */
    public static void stopPump(String ip) {
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 停止
        try {
            s7PLC.writeBoolean("v220.2", true);
            s7PLC.writeBoolean("v220.1", true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                log.error("停泵控制模拟按钮按下停顿失败");
            }
            s7PLC.writeBoolean("v220.1", false);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "主泵停止失败"));
        } finally {
            s7PLC.writeBoolean("v220.2", false);
        }
        s7PLC.close();
    }


    /**
     * 切换到手动模式
     * VW602			0手动/1自动
     */
    public static void switchManualMode(String ip) {
        switchMode(ip, 0);
    }

    /**
     * 切换到自动模式
     * VW602			0手动/1自动
     */
    public static void switchAutoMode(String ip) {
        switchMode(ip, 1);
    }


    /**
     * 设置管道压力过高值
     * VW160	40003	过高压力设定	32位浮点数
     * VW164	40005	过低压力设定	32位浮点数
     */
    public static void setHighPressureValue(String ip, float value) {
        highLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW160	过高压力设定	32位浮点数

        try {
            s7PLC.writeFloat32("VW160", value);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置管道压力过高值失败"));
        }
        s7PLC.close();
    }


    /**
     * 设置管道压力过低值
     */
    public static void setLowPressureValue(String ip, float value) {
        lowLimitCheck(value);
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // 4	VW164	过低压力设定	32位浮点数
        try {
            s7PLC.writeFloat32("VW164", value);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "设置管道压力过低值失败"));
        }
        s7PLC.close();
    }


    /**
     * 切换模式
     *
     * @param ip
     * @param mode VW602			0手动/1自动
     */
    public static void switchMode(String ip, int mode) {
        // 创建连接
        S7PLC s7PLC = getS7PLC(ip);
        // VW180	手动/自动模式	0手动/1自动
        try {
            // s7PLC.writeUInt16("VW180", mode);
            s7PLC.writeUInt16("VW602", mode);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(5, "切换模式失败"));
        }
        s7PLC.close();
    }


    /**
     * 读取主泵数据
     */
    public static MainBean readBean(String ip) {
        // 读取主泵数据
        return S7PlcUtil.readBean(ip, MainBean.class);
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
        if (h <= mainConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置高限值不能低于低限值" + mainConfig.getLowLimit() + "，请重新设置！"));
        }
        if (h > mainConfig.getHighLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值超过高限，不能大于" + mainConfig.getHighLimit() + "MP,请重新设置！"));
        }

    }

    private static void lowLimitCheck(Float l) {
        if (l < 0 || l < mainConfig.getLowLimit()) {
            throw new BizException(new BizErrWrapper(1, "设置值不在低限范围内，须在0~" + mainConfig.getLowLimit() + "范围内，请重新设置！"));
        }

    }

    public static void main(String[] args) {

    }
}
