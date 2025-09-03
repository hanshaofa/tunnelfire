package com.lkt.tunnelFire.web.plc.vo;


import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class DeepWellVO {

    /**
     * 1	VW152	40001	水箱液位	32位浮点数
     */
    @ApiModelProperty(value = "水箱液位")
    private float waterLevel;
    /**
     * 2	VW160	40005	水箱液位过高设定	32位浮点数
     */
    @ApiModelProperty(value = "水箱液位过高设定")
    private float highWaterLevel;
    /**
     * 3	VW164	40007	水箱液位过低设定	32位浮点数
     */
    @ApiModelProperty(value = "水箱液位过低设定")
    private float lowWaterLevel;
    /**
     * 2	VW176	40013	1泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "1泵工作状态 0待机/1运行/2故障")
    private int onePumpWorkStatus;
    /**
     * 2	VW178	40014	2泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "2泵工作状态 0待机/1运行/2故障")
    private int twoPumpWorkStatus;
    /**
     * 2	VW180	40015	3泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "3泵工作状态 0待机/1运行/2故障")
    private int threePumpWorkStatus;
    /**
     * 2	VW182	40021	3泵故障代码	"正常运行：0X0000    故障指示位定义    Bit 0: 过载    Bit 1: 欠载    Bit 2: 三相不平衡    Bit 3: 断路器反馈    Bit 4: 故障反馈    Bit 5： 超温    Bit 6： 漏水    Bit 7： 故障测试    Bit 8： 漏油    Bit 9： 堵转    Bit 10：频繁启停"
     */
    @ApiModelProperty(value = "1泵故障代码")
    private String onePumpFaultCode;
    /**
     * 2	VW184	40017	2泵故障代码
     */
    @ApiModelProperty(value = "2泵故障代码")
    private String twoPumpFaultCode;
    /**
     * 2	VW186	40018	3泵故障代码
     */
    @ApiModelProperty(value = "3泵故障代码")
    private String threePumpFaultCode;
    /**
     * 2	VW188	40019	1泵报警代码
     */
    @ApiModelProperty(value = "1泵报警代码")
    private String onePumpAlarmCode;
    /**
     * 2	VW190	40020	2泵报警代码
     */
    @ApiModelProperty(value = "2泵报警代码")
    private String twoPumpAlarmCode;
    /**
     * 2	VW192	40021	3泵报警代码
     */
    @ApiModelProperty(value = "3泵报警代码")
    private String threePumpAlarmCode;

    /**
     * 2	VW194	40022	系统故障代码	正常运行：0X0000 Bit 0: 缺相/Bit 1: 过压/Bit 2: 欠压/Bit 3: 相序错误/Bit 4: 外部电源故障/Bit 5: 缺水
     */
    @ApiModelProperty(value = "系统故障代码 正常运行：0X0000 Bit 0: 缺相/Bit 1: 过压/Bit 2: 欠压/Bit 3: 相序错误/Bit 4: 外部电源故障/Bit 5: 缺水")
    private String systemFaultCode;
    /**
     * 2	VW196	40023	系统报警代码	正常运行：0X0000 故障指示位定义 Bit 8: 溢流（超过液位）
     */
    @ApiModelProperty(value = "系统报警代码 正常运行：0X0000 故障指示位定义 Bit 8: 溢流（超过液位）")
    private String systemAlarmCode;
    /**
     * 2	VW198	40024	1泵A相电流	"单位：0.1A    读取值/10;    如100表示10.0A"
     */
    @ApiModelProperty(value = "1泵A相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int onePumpPhaseACurrent;
    /**
     * 2	VW200	40025	1泵B相电流
     */
    @ApiModelProperty(value = "1泵B相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int onePumpPhaseBCurrent;
    /**
     * 2	VW202	40026	1泵C相电流
     */
    @ApiModelProperty(value = "1泵C相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int onePumpPhaseCCurrent;
    /**
     * 2	VW204	40027	2泵A相电流
     */
    @ApiModelProperty(value = "2泵A相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int twoPumpPhaseACurrent;
    /**
     * 2	VW206	40028	2泵B相电流
     */
    @ApiModelProperty(value = "2泵B相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int twoPumpPhaseBCurrent;
    /**
     * 2	VW208	40029	2泵C相电流
     */
    @ApiModelProperty(value = "2泵C相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int twoPumpPhaseCCurrent;
    /**
     * 2	VW210	40030	3泵A相电流
     */
    @ApiModelProperty(value = "3泵A相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int threePumpPhaseACurrent;
    /**
     * 2	VW212	40031	3泵B相电流
     */
    @ApiModelProperty(value = "3泵B相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int threePumpPhaseBCurrent;
    /**
     * 2	VW214	40032	3泵C相电流
     */
    @ApiModelProperty(value = "3泵C相电流 单位：0.1A 读取值/10; 如100表示10.0A")
    private int threePumpPhaseCCurrent;

    /**
     * 2	VW216	40033	UAB测量电压	单位  V
     */
    @ApiModelProperty(value = "UAB测量电压 单位  V")
    private int UABVoltage;
    /**
     * 2	VW218	40034	UCB测量电压
     */
    @ApiModelProperty(value = "UCB测量电压 单位  V")
    private int UCBVoltage;
    /**
     * 2	VW220	40035	UCA测量电压
     */
    @ApiModelProperty(value = "UCA测量电压 单位  V")
    private int UCAVoltage;
    /**
     * 2	VW222	40036	相序
     */
    @ApiModelProperty(value = "相序")
    private int phaseSequence;
    /**
     * 2	VW224	40037	电网频率
     */
    @ApiModelProperty(value = "电网频率")
    private int gridFrequency;
    /**
     * 2	VW228	40039	电机额定电流	单位：0.1A
     */
    @ApiModelProperty(value = "电机额定电流")
    private int motorRatedCurrent;
    /**
     * 2	VW234	40042	水位信息	"排水浮球控制，水位状态            0 低水位1 中水位2 高水位3 超高水位    供水浮球控制，水位状态10 高水位11 中水位12 低水位    供水压力控制，水位状态20 压力下限21 压力上限"
     */
    @ApiModelProperty(value = "0 低水位1 中水位2 高水位3 超高水位    供水浮球控制，水位状态10 高水位11 中水位12 低水位    供水压力控制，水位状态20 压力下限21 压力上限")
    private int waterLevelInfo;
    /**
     * 2	VW236	40043	手自动模式	0 手动 1自动
     */
    @ApiModelProperty(value = "手自动模式 0 手动 1自动")
    private int workMode;
    /**
     * 2	VW238	40044	主备用配置	0：无备泵 （只读）/1：自动1泵备用/2：自动2泵备用/3：自动3泵备用
     */
    @ApiModelProperty(value = "主备用配置 0：无备泵 （只读）/1：自动1泵备用/2：自动2泵备用/3：自动3泵备用")
    private int masterSlaveSelectionStatus;
    /**
     * 2	VW240	40045	轮泵功能配置	0 轮泵关闭 1 轮泵开启
     */
    @ApiModelProperty(value = "轮泵功能配置 0 轮泵关闭 1 轮泵开启")
    private int roundPumpFunction;
    /**
     * 2	VW246	40048	巡检周期时间
     */
    @ApiModelProperty(value = "巡检周期时间")
    private int inspectionCycleTime;
    /**
     * 2	VW248	40049	巡检周期单位	0 小时 1分钟
     */
    @ApiModelProperty(value = "巡检周期单位 0 小时 1分钟")
    private int inspectionCycleUnit;
    /**
     * 2	VW250	40050	巡检换泵时间	秒
     */
    @ApiModelProperty(value = "巡检换泵时间 秒")
    private int inspectionChangePumpTime;
    /**
     * 2	VW252	40051	巡检泵运行时间	秒
     */
    @ApiModelProperty(value = "巡检泵运行时间 秒")
    private int inspectionPumpRunTime;
    /**
     * 2	VW254	40052	巡检功能状态指示	0 巡检功能未启用/1 巡检功能启动/2 巡检水泵正在运行
     */
    @ApiModelProperty(value = "巡检功能状态指示 0 巡检功能未启用/1 巡检功能启动/2 巡检水泵正在运行")
    private int inspectionFunctionStatus;
    /**
     * 2	VW256	40053	巡检剩余小时	单位：小时
     */
    @ApiModelProperty(value = "巡检剩余小时 单位：小时")
    private int inspectionRemainingHour;
    /**
     * 2	VW258	40054	巡检剩余分钟	单位：分钟
     */
    @ApiModelProperty(value = "巡检剩余分钟 单位：分钟")
    private int inspectionRemainingMinute;
    /**
     * 2	VW260	40055	巡检剩余秒数	单位：秒
     */
    @ApiModelProperty(value = "巡检剩余秒数 单位：秒")
    private int inspectionRemainingSecond;
}
