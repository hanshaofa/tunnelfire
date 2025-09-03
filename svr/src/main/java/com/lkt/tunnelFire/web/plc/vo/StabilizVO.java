package com.lkt.tunnelFire.web.plc.vo;

import com.github.xingshuangs.iot.common.enums.EDataType;
import com.github.xingshuangs.iot.protocol.s7.serializer.S7Variable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StabilizVO {


    @ApiModelProperty(value = "稳压泵标识")
    private final String name = "稳压泵";

    /**
     * 4	VW156	管道压力	32位浮点数
     */
    @ApiModelProperty(value = "管道压力")
    private float pipePressure;
    /**
     * 4	VW168	管道压力过高设定	32位浮点数
     */
    @ApiModelProperty(value = "管道压力过高设定")
    private float highPipePressureValue;

    /**
     * 4	VW172	管道压力过低设定	32位浮点数
     */
    @ApiModelProperty(value = "管道压力过低设定")
    private float lowPipePressureValue;

    /**
     * 2 VW264	40057 1泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "1泵工作状态 0待机/1运行/2故障")
    private int onePumpWorkStatus;
    /**
     * 2 VW266	40058 2泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "2泵工作状态 0待机/1运行/2故障")
    private int twoPumpWorkStatus;
    /**
     * 2 VW268	40059 3泵工作状态	0待机/1运行/2故障
     */
    @ApiModelProperty(value = "3泵工作状态 0待机/1运行/2故障")
    private int threePumpWorkStatus;
    /**
     * 2 VW270	40060 1泵故障代码	"正常运行：0X0000
     * 故障指示位定义
     * Bit 0:过载
     * Bit 1:欠载
     * Bit 2:三相不平衡
     * Bit 3:断路器反馈
     * Bit 4:故障反馈
     * Bit 5：超温
     * Bit 6：漏水
     * Bit 7：故障测试
     * Bit 8：漏油
     * Bit 9：堵转
     * Bit 10：频繁启停"
     */
    @ApiModelProperty(value = "1泵故障代码")
    private String onePumpFaultCode;
    /**
     * 2VW272	40061 2泵故障代码
     */
    @ApiModelProperty(value = "2泵故障代码")
    private String twoPumpFaultCode;
    /**
     * 2 VW274	40062 3泵故障代码
     */
    @ApiModelProperty(value = "3泵故障代码")
    private String threePumpFaultCode;
    /**
     * 2 VW276	40063 1泵报警代码
     */
    @ApiModelProperty(value = "1泵报警代码")
    private String onePumpAlarmCode;
    /**
     * 2 VW278	40064 2泵报警代码
     */
    @ApiModelProperty(value = "2泵报警代码")
    private String twoPumpAlarmCode;
    /**
     * 2 VW280	40065 3泵报警代码
     */
    @ApiModelProperty(value = "3泵报警代码")
    private String threePumpAlarmCode;
    /**
     * 2 VW282	40066 系统故障代码
     * 正常运行：0X0000Bit 0:缺相/Bit 1:过压/Bit 2:欠压/Bit 3:相序错误/Bit 4:外部电源故障/Bit 5:缺水
     */
    @ApiModelProperty(value = "系统故障代码")
    private String systemFaultCode;
    /**
     * 2 VW284	40067 系统报警代码
     * 正常运行：0X0000    故障指示位定义 Bit 8:溢流（超过液位）
     */
    @ApiModelProperty(value = "系统报警代码")
    private String systemAlarmCode;
    /**
     * 2 VW286	40068 1泵A相电流	"单位：0.1A
     */
    @ApiModelProperty(value = "1泵A相电流")
    private int onePumpPhaseACurrent;
    /**
     * 2 VW288	40069 1泵B相电流
     */
    @ApiModelProperty(value = "1泵B相电流")
    private int onePumpPhaseBCurrent;
    /**
     * 2 VW290	40070 1泵C相电流
     */
    @ApiModelProperty(value = "1泵C相电流")
    private int onePumpPhaseCCurrent;
    /**
     * 2 VW292	40071 2泵A相电流
     */
    @ApiModelProperty(value = "2泵A相电流")
    private int twoPumpPhaseACurrent;
    /**
     * 2 VW294	40072 2泵B相电流
     */
    @ApiModelProperty(value = "2泵B相电流")
    private int twoPumpPhaseBCurrent;
    /**
     * 2 VW296	40073 2泵C相电流
     */
    @ApiModelProperty(value = "2泵C相电流")
    private int twoPumpPhaseCCurrent;
    /**
     * 2 VW298	40074 3泵A相电流
     */
    @ApiModelProperty(value = "3泵A相电流")
    private int threePumpPhaseACurrent;
    /**
     * 2 VW300	40075 3泵B相电流
     */
    @ApiModelProperty(value = "3泵B相电流")
    private int threePumpPhaseBCurrent;
    /**
     * 2 VW302	40076 3泵C相电流
     */
    @ApiModelProperty(value = "3泵C相电流")
    private int threePumpPhaseCCurrent;
    /**
     * 2 VW304	40077
     * UAB测量电压 单位
     * V
     */
    @ApiModelProperty(value = "UAB测量电压")
    private int UABVoltage;
    /**
     * 2 VW306	40079
     * UCB测量电压 单位
     * V
     */
    @ApiModelProperty(value = "UCB测量电压")
    private int UCBVoltage;
    /**
     * 2 VW308	40079UCA测量电压
     */
    @ApiModelProperty(value = "UCA测量电压")
    private int UCAVoltage;
    /**
     * 2 VW310	40080相序
     */
    @ApiModelProperty(value = "相序")
    private int phaseSequence;
    /**
     * 2VW312	40081电网频率
     */
    @ApiModelProperty(value = "电网频率")
    private int gridFrequency;
    /**
     * 2VW316	40083
     * 电机额定电流 单位：0.1A
     */
    @ApiModelProperty(value = "电机额定电流")
    private int motorRatedCurrent;
    /**
     * 2VW322	40086水位信息	"排水浮球控制，水位状态
     * 0低水位
     * 1中水位
     * 2高水位
     * 3超高水位
     * 供水浮球控制，水位状态
     * 10高水位
     * 11中水位
     * 12低水位
     * 供水压力控制，水位状态
     * 20压力下限
     * 21压力上限"
     */
    @ApiModelProperty(value = "水位信息")
    private int waterLevelInfo;
    /**
     * 2VW324	40087手自动模式	0手动 1自动
     */
    @ApiModelProperty(value = "手自动模式  0手动 1自动")
    private int workMode;
    /**
     * 2VW326	40088主备用配置	0：无备泵 （只读）/1：自动1泵备用/2：自动2泵备用/3：自动3泵备用
     */
    @ApiModelProperty(value = "主备用配置 0：无备泵 （只读）/1：自动1泵备用/2：自动2泵备用/3：自动3泵备用")
    private String masterSlaveSelectionStatus;
    /**
     * 2VW328	40089轮泵功能配置	0轮泵关闭 1轮泵开启
     */
    @ApiModelProperty(value = "轮泵功能配置 0轮泵关闭 1轮泵开启")
    private String roundPumpFunction;
    /**
     * 2VW330	40090巡检功能配置 0巡检关闭 1巡检开启
     */
    @ApiModelProperty(value = "巡检功能配置 0巡检关闭 1巡检开启")
    private String inspectionConf;
    /**
     * 2VW334	40092巡检周期时间
     */
    @ApiModelProperty(value = "巡检周期时间")
    private int inspectionCycleTime;
    /**
     * 2VW336	40093巡检周期单位 0小时 1分钟
     */
    @ApiModelProperty(value = "巡检周期单位 0小时 1分钟")
    private int inspectionCycleUnit;
    /**
     * 2VW338	40094 巡检换泵时间 秒
     */
    @ApiModelProperty(value = "巡检换泵时间 秒")
    private int inspectionChangePumpTime;

    /**
     * 2VW340	40095    巡检泵运行时间 秒
     */
    @ApiModelProperty(value = "巡检泵运行时间 秒")
    private int inspectionPumpRunTime;
    /**
     * 2VW342	40096巡检功能状态指示	0巡检功能未启用/1巡检功能启动/2巡检水泵正在运行
     */
    @ApiModelProperty(value = "巡检功能状态指示 0巡检功能未启用/1巡检功能启动/2巡检水泵正在运行")
    private String inspectionFunctionStatus;
    /**
     * 2VW344	40097    巡检剩余小时 单位：小时
     */
    @ApiModelProperty(value = "巡检剩余小时 单位：小时")
    private int inspectionRemainingHour;
    /**
     * 2VW346	40098    巡检剩余分钟 单位：分钟
     */
    @ApiModelProperty(value = "巡检剩余分钟 单位：分钟")
    private int inspectionRemainingMinute;
    /**
     * 2VW348	40099    巡检剩余秒数 单位：秒
     */
    @ApiModelProperty(value = "巡检剩余秒数 单位：秒")
    private int inspectionRemainingSecond;

}
