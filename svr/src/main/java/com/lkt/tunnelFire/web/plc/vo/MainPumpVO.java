package com.lkt.tunnelFire.web.plc.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class MainPumpVO {

    /**
     * 管道压力  排污 稳压泵
     */
    @ApiModelProperty(value = "管道压力")
    private float pipePressure;
    /**
     * 4	VW160	过高压力设定数值	32位浮点数
     */
    @ApiModelProperty(value = "过高压力设定数值")
    private float highPressureValue;
    /**
     * 4	VW164	过低压力设定	32位浮点数
     */
    @ApiModelProperty(value = "过低压力设定")
    private float lowPressureValue;
    /**
     * 2	VW168	1泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "1泵工作状态 0待机/1运行/2故障")
    private int onePumpWorkStatus;
    /**
     * 2 VW170	2泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "2泵工作状态 0待机/1运行/2故障")
    private int twoPumpWorkStatus;
    /**
     * 2	VW172	缺水故障	0无故障/1有故障
     */
    @ApiModelProperty(value = "缺水故障 0无故障/1有故障")
    private int waterShortageFault;

    /**
     * 2	VW174	电源故障	0无故障/1有故障
     */
    @ApiModelProperty(value = "电源故障 0无故障/1有故障")
    private int powerFault;
    /**
     * 2	VW176	联动指示	0无信号/1有信号
     */
    @ApiModelProperty(value = "联动指示 0无信号/1有信号")
    private int LinkageStatus;
    /**
     * 2	VW178	受控设备运行	0无信号/1有信号
     */
    @ApiModelProperty(value = "受控设备运行  0无信号/1有信号")
    private int controlledOperation;
    /**
     * 2	VW180	手动/自动模式	0手动/1自动
     */
    @ApiModelProperty(value = "手动/自动模式 0手动/1自动")
    private int workMode;
    /**
     * 2	VW182	电压值
     */
    @ApiModelProperty(value = "电压值")
    private int voltage;
    /**
     * * 2	VW184	A相电流值
     */
    @ApiModelProperty(value = "A相电流值")
    private int aPhaseCurrent;
    /**
     * * 2	VW186	B相电流值
     */
    @ApiModelProperty(value = "B相电流值")
    private int bPhaseCurrent;
    /**
     * * 2	VW188	C相电流值
     */
    @ApiModelProperty(value = "C相电流值")
    private int cPhaseCurrent;
    /**
     * 2	VW190	内置联动蜂鸣器	0关闭/1开启
     */
    @ApiModelProperty(value = "内置联动蜂鸣器 0关闭/1开启")
    private int internalLinkageBuzzer;


    /**
     * 2	VW192	内置故障蜂鸣器	0关闭/1开启
     */
    @ApiModelProperty(value = "内置故障蜂鸣器 0关闭/1开启")
    private int internalFaultBuzzer;

    /**
     * 2	VW194	接触器反馈监控	0关闭/1开启
     */
    @ApiModelProperty(value = "接触器反馈监控 0关闭/1开启")
    private int contactorFeedbackMonitoring;
    /**
     * 2	VW196	断路器合闸监控	0关闭/1开启
     */
    @ApiModelProperty(value = "断路器合闸监控 0关闭/1开启")
    private int breakerCombinationMonitor;
    /**
     * 2	VW198	缺水保护	0关闭/1开启
     */
    @ApiModelProperty(value = "缺水保护 0关闭/1开启")
    private int waterShortageProtection;
    /**
     * 2	VW200	缺水保护时间	单位：秒
     */
    @ApiModelProperty(value = "缺水保护时间 单位：秒")
    private int waterShortageProtectionTime;
    /**
     * 2	VW202	启动时间	单位：秒
     */
    @ApiModelProperty(value = "启动时间 单位：秒")
    private int startTime;
    /**
     * 2	VW204	启动避让时间	单位：秒
     */
    @ApiModelProperty(value = "启动避让时间 单位：秒")
    private int startAvoidTime;
    /**
     * 2	VW206	转换延时时间	单位：秒
     */
    @ApiModelProperty(value = "转换延时时间 单位：秒")
    private int conversionDelayTime;
    /**
     * 2	VW208	故障换泵时间	单位：秒
     */
    @ApiModelProperty(value = "故障换泵时间 单位：秒")
    private int faultPumpTime;
    /**
     * 2	VW210	信号延时启动时间	单位：秒
     */
    @ApiModelProperty(value = "信号延时启动时间 单位：秒")
    private int signalDelayStartTime;
    /**
     * 2	VW212	电流额定值	单位：A
     */
    @ApiModelProperty(value = "电流额定值 单位：A")
    private int currentRatedValue;
    /**
     * 2	VW214	过流保护时间	单位：秒
     */
    @ApiModelProperty(value = "过流保护时间  单位：秒")
    private int overCurrentProtectionTime;
    /**
     * 2	VW216	主备选择状态	"0 手动/1自动（1主2备）/2自动（2主1备）
     */
    @ApiModelProperty(value = "0 手动/1自动（1主2备）/2自动（2主1备）")
    private int masterSlaveSelectionStatus;
}
