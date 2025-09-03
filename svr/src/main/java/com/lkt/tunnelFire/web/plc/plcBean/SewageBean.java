package com.lkt.tunnelFire.web.plc.plcBean;

import com.github.xingshuangs.iot.common.enums.EDataType;
import com.github.xingshuangs.iot.protocol.s7.serializer.S7Variable;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 排污泵类
 */
@Data
public class SewageBean {

    private final String name = "排污泵";

    /**
     * 污水液位 32位浮点数
     */
    @ApiModelProperty(value = "污水液位")
    @S7Variable(address = "VW152", type = EDataType.FLOAT32)
    private float sewageLevel;


    /**
     * 4	VW160	污水液位过高设定	32位浮点数
     */
    @ApiModelProperty(value = "污水液位过高设定")
    @S7Variable(address = "VW160", type = EDataType.FLOAT32)
    private float highSewageLevelValue;

    /**
     * 4	VW164	污水液位过低设定	32位浮点数
     */
    @ApiModelProperty(value = "污水液位过低设定")
    @S7Variable(address = "VW164", type = EDataType.FLOAT32)
    private float lowSewageLevelValue;



    /**
     * 2	VW178	40014	1泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "1泵工作状态 0待机/1运行/2故障")
    @S7Variable(address = "VW178", type = EDataType.UINT16)
    private int onePumpWorkStatus;
    /**
     * 2	VW180	40015	2泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "2泵工作状态 0待机/1运行/2故障")
    @S7Variable(address = "VW180", type = EDataType.UINT16)
    private int twoPumpWorkStatus;
    /**
     * 2	VW182	40016	3泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "3泵工作状态 0待机/1运行/2故障")
    @S7Variable(address = "VW182", type = EDataType.UINT16)
    private int threePumpWorkStatus;
    /**
     * 2	VW184	40017	1泵故障代码	"正常运行：0X0000
     * 故障指示位定义Bit 0: 过载Bit 1: 欠载Bit 2: 三相不平衡Bit 3: 断路器反馈Bit 4: 故障反馈Bit 5： 超温Bit 6： 漏水Bit 7： 故障测试Bit 8： 漏油Bit 9： 堵转Bit 10：频繁启停"
     */
    @ApiModelProperty(value = "1泵故障代码")
    @S7Variable(address = "VW184", type = EDataType.UINT16)
    private int onePumpFaultCode;
    /**
     * 2	VW186	40018	2泵故障代码
     */
    @S7Variable(address = "VW186", type = EDataType.UINT16)
    private int twoPumpFaultCode;
    /**
     * 2	VW188	40019	3泵故障代码
     */
    @S7Variable(address = "VW188", type = EDataType.UINT16)
    private int threePumpFaultCode;
    /**
     * 2	VW190	40020	1泵报警代码
     */
    @S7Variable(address = "VW190", type = EDataType.UINT16)
    private int onePumpAlarmCode;
    /**
     * 2	VW192	40021	2泵报警代码
     */
    @S7Variable(address = "VW192", type = EDataType.UINT16)
    private int twoPumpAlarmCode;
    /**
     * 2	VW194	40022	3泵报警代码
     */
    @S7Variable(address = "VW194", type = EDataType.UINT16)
    private int threePumpAlarmCode;
    /**
     * 2	VW196	40023	系统故障代码	正常运行：0X0000 Bit 0: 缺相/Bit 1: 过压/Bit 2: 欠压/Bit 3: 相序错误/Bit 4: 外部电源故障/Bit 5: 缺水
     */
    @ApiModelProperty(value = "系统故障代码\t正常运行：0X0000 Bit 0: 缺相/Bit 1: 过压/Bit 2: 欠压/Bit 3: 相序错误/Bit 4: 外部电源故障/Bit 5: 缺水")
    @S7Variable(address = "VW196", type = EDataType.UINT16)
    private int systemFaultCode;
    /**
     * 2	VW198	40024	系统报警代码	正常运行：0X0000 故障指示位定义 Bit 8: 溢流（超过液位）
     */
    @ApiModelProperty(value = "系统报警代码\t正常运行：0X0000 故障指示位定义 Bit 8: 溢流（超过液位）")
    @S7Variable(address = "VW198", type = EDataType.UINT16)
    private int systemAlarmCode;
    /**
     * 2	VW200	40025	1泵A相电流	"单位：0.1A
     * 读取值/10;
     * 如100表示10.0A"
     */
    @ApiModelProperty(value = "1泵A相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    @S7Variable(address = "VW200", type = EDataType.UINT16)
    private int onePumpPhaseACurrent;
    /**
     * 2	VW202	40026	1泵B相电流
     */
    @S7Variable(address = "VW202", type = EDataType.UINT16)
    private int onePumpPhaseBCurrent;
    /**
     * 2	VW204	40027	1泵C相电流
     */
    @S7Variable(address = "VW204", type = EDataType.UINT16)
    private int onePumpPhaseCCurrent;
    /**
     * 2	VW206	40028	2泵A相电流
     */
    @S7Variable(address = "VW206", type = EDataType.UINT16)
    private int twoPumpPhaseACurrent;
    /**
     * 2	VW208	40029	2泵B相电流
     */
    @S7Variable(address = "VW208", type = EDataType.UINT16)
    private int twoPumpPhaseBCurrent;
    /**
     * 2	VW210	40030	2泵C相电流
     */
    @S7Variable(address = "VW210", type = EDataType.UINT16)
    private int twoPumpPhaseCCurrent;
    /**
     * 2	VW212	40031	3泵A相电流
     */
    @S7Variable(address = "VW212", type = EDataType.UINT16)
    private int threePumpPhaseACurrent;
    /**
     * 2	VW214	40032	3泵B相电流
     */
    @S7Variable(address = "VW214", type = EDataType.UINT16)
    private int threePumpPhaseBCurrent;
    /**
     * 2	VW216	40033	3泵C相电流
     */
    @S7Variable(address = "VW216", type = EDataType.UINT16)
    private int threePumpPhaseCCurrent;
    /**
     * 2	VW218	40034	UAB测量电压	单位  V
     */
    @S7Variable(address = "VW218", type = EDataType.UINT16)
    private int UABVoltage;
    /**
     * 2	VW220	40035	UCB测量电压
     */
    @S7Variable(address = "VW220", type = EDataType.UINT16)
    private int UCBVoltage;
    /**
     * 2	VW222	40036	UCA测量电压
     */
    @S7Variable(address = "VW222", type = EDataType.UINT16)
    private int UCAVoltage;
    /**
     * 2	VW224	40037	相序
     */
    @S7Variable(address = "VW224", type = EDataType.UINT16)
    private int phaseSequence;
    /**
     * 2	VW226	40038	电网频率
     */
    @S7Variable(address = "VW226", type = EDataType.UINT16)
    private int gridFrequency;
    /**
     * 2	VW230	40040	电机额定电流	单位：0.1A
     */
    @S7Variable(address = "VW230", type = EDataType.UINT16)
    private int motorRatedCurrent;

    /**
     * 2	VW236	40043	水位信息	"排水浮球控制，水位状态
     *             0 低水位1 中水位2 高水位3 超高水位    供水浮球控制，水位状态10 高水位11 中水位12 低水位    供水压力控制，水位状态20 压力下限21 压力上限"
     */
    @S7Variable(address = "VW236", type = EDataType.UINT16)
    private int waterLevelInfo;
    /**
     * 2	VW238	40044	手自动模式	0手动 1自动
     */
    @S7Variable(address = "VW238", type = EDataType.UINT16)
    private int workMode;
    /**
     * 2	VW240	40045主备用配置	0：无备泵 （只读）/1：自动1泵备用/2：自动2泵备用/3：自动3泵备用
     */
    @S7Variable(address = "VW240", type = EDataType.UINT16)
    private int masterSlaveSelectionStatus;
    /**
     * 2	VW242	40046轮泵功能配置	0轮泵关闭 1轮泵开启
     */
    @S7Variable(address = "VW242", type = EDataType.UINT16)
    private int roundPumpFunction;
    /**
     * 2	VW246	40047巡检功能配置	0巡检关闭 1巡检开启
     */
    @S7Variable(address = "VW246", type = EDataType.UINT16)
    private int inspectionConf;
    /**
     * 2	VW248	40048巡检周期时间
     */
    @S7Variable(address = "VW248", type = EDataType.UINT16)
    private int inspectionCycleTime;
    /**
     * 2	VW250	40049巡检周期时间单位	0小时 1分钟
     */
    @S7Variable(address = "VW250", type = EDataType.UINT16)
    private int inspectionCycleUnit;

    /**
     * 2	VW252	40051	巡检换泵时间	单位：秒
     */
    @S7Variable(address = "VW252", type = EDataType.UINT16)
    private int inspectionChangePumpTime;
    /**
     * 2	VW254	40052	巡检泵运行时间	单位：秒
     */
    @S7Variable(address = "VW254", type = EDataType.UINT16)
    private int inspectionPumpRunTime;
    /**
     * 2	VW256	40053巡检功能状态指示	0巡检功能未启用/1巡检功能启动/2巡检水泵正在运行
     */
    @S7Variable(address = "VW256", type = EDataType.UINT16)
    private int inspectionFunctionStatus;
    /**
     * 2	VW258	40054	巡检剩余小时	单位：小时
     */
    @S7Variable(address = "VW258", type = EDataType.UINT16)
    private int inspectionRemainingHour;
    /**
     * 2	VW260	40055	巡检剩余分钟	单位：分钟
     */
    @S7Variable(address = "VW260", type = EDataType.UINT16)
    private int inspectionRemainingMinute;
    /**
     * 2	VW262	40056	巡检剩余秒数	单位：秒
     */
    @S7Variable(address = "VW262", type = EDataType.UINT16)
    private int inspectionRemainingSecond;



}
