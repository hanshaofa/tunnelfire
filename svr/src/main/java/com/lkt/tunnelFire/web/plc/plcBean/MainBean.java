package com.lkt.tunnelFire.web.plc.plcBean;

import com.github.xingshuangs.iot.common.enums.EDataType;
import com.github.xingshuangs.iot.protocol.s7.serializer.S7Variable;
import lombok.Data;

/**
 * 主泵数据类
 * 4	VW156	管道压力	32位浮点数
 * 4	VW160	过高压力设定	32位浮点数
 * 4	VW164	过低压力设定	32位浮点数
 * 2	VW168	1泵工作状态	0待机/1运行/2故障
 * 2	VW170	2泵工作状态	0待机/1运行/2故障
 * 2	VW172	缺水故障	0无故障/1有故障
 * 2	VW174	电源故障	0无故障/1有故障
 * 2	VW176	联动指示	0无信号/1有信号
 * 2	VW178	受控设备运行	0无信号/1有信号
 * 2	VW180	手动/自动模式	0手动/1自动
 * 2	VW182	电压值
 * 2	VW184	A相电流值
 * 2	VW186	B相电流值
 * 2	VW188	B相电流值
 * 2	VW190	内置联动蜂鸣器	0关闭/1开启
 * 2	VW192	内置故障蜂鸣器	0关闭/1开启
 * 2	VW194	接触器反馈监控	0关闭/1开启
 * 2	VW196	断路器合闸监控	0关闭/1开启
 * 2	VW198	缺水保护	0关闭/1开启
 * 2	VW200	缺水保护时间	单位：秒
 * 2	VW202	启动时间	单位：秒
 * 2	VW204	启动避让时间	单位：秒
 * 2	VW206	转换延时时间	单位：秒
 * 2	VW208	故障换泵时间	单位：秒
 * 2	VW210	信号延时启动时间	单位：秒
 * 2	VW212	电流额定值	单位：A
 * 2	VW214	过流保护时间	单位：秒
 * 2	VW216	主备选择状态	"0 手动/1自动（1主2备）/2自动（2主1备）
 */
@Data
public class MainBean {
    /**
     * 管道压力  排污 稳压泵
     */
    @S7Variable(address = "VW156", type = EDataType.FLOAT32)
    private float pipePressure;
    /**
     * 4	VW160	过高压力设定数值	32位浮点数
     */
    @S7Variable(address = "VW160", type = EDataType.FLOAT32)
    private float highPressureValue;
    /**
     * 4	VW164	过低压力设定	32位浮点数
     */
    @S7Variable(address = "VW164", type = EDataType.FLOAT32)
    private float lowPressureValue;
    /**
     * 2	VW168	1泵工作状态	0待机/1运行/2故障
     */
    @S7Variable(address = "VW168", type = EDataType.UINT16)
    private int onePumpWorkStatus;
    /**
     * 2 VW170	2泵工作状态	0待机/1运行/2故障
     */
    @S7Variable(address = "VW170", type = EDataType.UINT16)
    private int twoPumpWorkStatus;
    /**
     * 2	VW172	缺水故障	0无故障/1有故障
     */
    @S7Variable(address = "VW172", type = EDataType.UINT16)
    private int waterShortageFault;

    /**
     * 2	VW174	电源故障	0无故障/1有故障
     */
    @S7Variable(address = "VW174", type = EDataType.UINT16)
    private int powerFault;
    /**
     * 2	VW176	联动指示	0无信号/1有信号
     */
    @S7Variable(address = "VW176", type = EDataType.UINT16)
    private int LinkageStatus;
    /**
     * 2	VW178	受控设备运行	0无信号/1有信号
     */
    @S7Variable(address = "VW178", type = EDataType.UINT16)
    private int controlledOperation;
    /**
     * 2	VW180	手动/自动模式	0手动/1自动
     */
    @S7Variable(address = "VW180", type = EDataType.UINT16)
    private int workMode;
    /**
     * 2	VW182	电压值
     */
    @S7Variable(address = "VW182", type = EDataType.UINT16)
    private int voltage;
    /**
     * * 2	VW184	A相电流值
     */
    @S7Variable(address = "VW184", type = EDataType.UINT16)
    private int aPhaseCurrent;
    /**
     * * 2	VW186	B相电流值
     */
    @S7Variable(address = "VW186", type = EDataType.UINT16)
    private int bPhaseCurrent;
    /**
     * * 2	VW188	B相电流值
     */
    @S7Variable(address = "VW188", type = EDataType.UINT16)
    private int cPhaseCurrent;
    /**
     * 2	VW190	内置联动蜂鸣器	0关闭/1开启
     */
    @S7Variable(address = "VW190", type = EDataType.UINT16)
    private int internalLinkageBuzzer;


    /**
     * 2	VW192	内置故障蜂鸣器	0关闭/1开启
     */
    @S7Variable(address = "VW192", type = EDataType.UINT16)
    private int internalFaultBuzzer;

    /**
     * 2	VW194	接触器反馈监控	0关闭/1开启
     */
    @S7Variable(address = "VW194", type = EDataType.UINT16)
    private int contactorFeedbackMonitoring;
    /**
     * 2	VW196	断路器合闸监控	0关闭/1开启
     */
    @S7Variable(address = "VW196", type = EDataType.UINT16)
    private int breakerCombinationMonitor;
    /**
     * 2	VW198	缺水保护	0关闭/1开启
     */
    @S7Variable(address = "VW198", type = EDataType.UINT16)
    private int waterShortageProtection;
    /**
     * 2	VW200	缺水保护时间	单位：秒
     */
    @S7Variable(address = "VW200", type = EDataType.UINT16)
    private int waterShortageProtectionTime;
    /**
     * 2	VW202	启动时间	单位：秒
     */
    @S7Variable(address = "VW202", type = EDataType.UINT16)
    private int startTime;
    /**
     * 2	VW204	启动避让时间	单位：秒
     */
    @S7Variable(address = "VW204", type = EDataType.UINT16)
    private int startAvoidTime;
    /**
     * 2	VW206	转换延时时间	单位：秒
     */
    @S7Variable(address = "VW206", type = EDataType.UINT16)
    private int conversionDelayTime;
    /**
     * 2	VW208	故障换泵时间	单位：秒
     */
    @S7Variable(address = "VW208", type = EDataType.UINT16)
    private int faultPumpTime;
    /**
     * 2	VW210	信号延时启动时间	单位：秒
     */
    @S7Variable(address = "VW210", type = EDataType.UINT16)
    private int signalDelayStartTime;
    /**
     * 2	VW212	电流额定值	单位：A
     */
    @S7Variable(address = "VW212", type = EDataType.UINT16)
    private int currentRatedValue;
    /**
     * 2	VW214	过流保护时间	单位：秒
     */
    @S7Variable(address = "VW214", type = EDataType.UINT16)
    private int overCurrentProtectionTime;
    /**
     * 2	VW216	主备选择状态	"0 手动/1自动（1主2备）/2自动（2主1备）
     */
    @S7Variable(address = "VW216", type = EDataType.UINT16)
    private int masterSlaveSelectionStatus;
}
