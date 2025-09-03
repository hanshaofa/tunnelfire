package com.lkt.tunnelFire.web.plc.util;


import com.lkt.tunnelFire.web.plc.plcBean.MainBean;
import com.lkt.tunnelFire.web.plc.vo.MainPumpVO;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.modelmapper.convention.MatchingStrategies;

/**
 * 主泵转换工具类
 */
public class MainConvertUtil {

    private static final ModelMapper modelMapper = new ModelMapper();

    static {
        // 设置严格的字段匹配策略
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        // 创建类型映射
        TypeMap<MainBean, MainPumpVO> typeMap = modelMapper.createTypeMap(MainBean.class, MainPumpVO.class);

        Converter<Integer, String> statusConvert = ctx -> mapPumpWorkStatus(ctx.getSource());
        Converter<Integer, String> faultConvert = ctx -> mpFault(ctx.getSource());
        Converter<Integer, String> signalConvert = ctx -> mpSignal(ctx.getSource());
        Converter<Integer, String> modeConvert = ctx -> mpWorkMode(ctx.getSource());
        Converter<Integer, String> switchConvert = ctx -> mpSwitch(ctx.getSource());
        Converter<Integer, String> selectionConvert = ctx -> mpSelectionStatus(ctx.getSource());


        // 映射字段
        typeMap.addMappings(mapper -> {
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getOnePumpWorkStatus()), MainPumpVO::setOnePumpWorkStatus);
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getTwoPumpWorkStatus()), MainPumpVO::setTwoPumpWorkStatus);
            mapper.using(faultConvert).map(src -> mpFault(src.getPowerFault()), MainPumpVO::setPowerFault);
            mapper.using(faultConvert).map(src -> mpFault(src.getWaterShortageFault()), MainPumpVO::setWaterShortageFault);
            mapper.using(signalConvert).map(src -> mpSignal(src.getLinkageStatus()), MainPumpVO::setLinkageStatus);
            mapper.using(modeConvert).map(src -> mpWorkMode(src.getWorkMode()), MainPumpVO::setWorkMode);
            mapper.using(signalConvert).map(src -> mpSignal(src.getControlledOperation()), MainPumpVO::setControlledOperation);
            mapper.using(switchConvert).map(src -> mpSwitch(src.getBreakerCombinationMonitor()), MainPumpVO::setBreakerCombinationMonitor);
            mapper.using(switchConvert).map(src -> mpSwitch(src.getContactorFeedbackMonitoring()), MainPumpVO::setContactorFeedbackMonitoring);
            mapper.using(switchConvert).map(src -> mpSwitch(src.getInternalFaultBuzzer()), MainPumpVO::setInternalFaultBuzzer);
            mapper.using(switchConvert).map(src -> mpSwitch(src.getWaterShortageProtection()), MainPumpVO::setWaterShortageProtection);
            mapper.using(switchConvert).map(src -> mpSwitch(src.getInternalLinkageBuzzer()), MainPumpVO::setInternalLinkageBuzzer);
            mapper.using(selectionConvert).map(src -> mpSelectionStatus(src.getMasterSlaveSelectionStatus()), MainPumpVO::setMasterSlaveSelectionStatus);
        });
    }

    private static String mapPumpWorkStatus(Integer onePumpWorkStatus) {
        switch (onePumpWorkStatus) {
            case 0:
                return "待机";
            case 1:
                return "运行";
            case 2:
                return "故障";
            default:
                return "Invalid";
        }
    }

    private static String mpFault(Integer fault) {
        switch (fault) {
            case 0:
                return "无故障";
            case 1:
                return "有故障";
            default:
                return "Invalid";
        }
    }

    private static String mpSignal(Integer signal) {
        switch (signal) {
            case 0:
                return "无信号";
            case 1:
                return "有信号";
            default:
                return "Invalid";
        }
    }

    private static String mpWorkMode(Integer workMode) {
        switch (workMode) {
            case 0:
                return "手动";
            case 1:
                return "自动";
            default:
                return "Invalid";
        }
    }

    private static String mpSwitch(Integer open) {
        switch (open) {
            case 0:
                return "关闭";
            case 1:
                return "开启";
            default:
                return "Invalid";
        }
    }

    private static String mpSelectionStatus(Integer masterSlaveSelectionStatus) {
        switch (masterSlaveSelectionStatus) {
            case 0:
                return "手动";
            case 1:
                return "自动（1主2备）";
            case 2:
                return "自动（2主1备）";
            default:
                return "Invalid";
        }
    }

    public static MainPumpVO convert(MainBean mainBean) {
        return modelMapper.map(mainBean, MainPumpVO.class);
    }
}
