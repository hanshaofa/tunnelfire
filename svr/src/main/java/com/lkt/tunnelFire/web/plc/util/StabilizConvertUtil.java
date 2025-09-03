package com.lkt.tunnelFire.web.plc.util;

import com.lkt.tunnelFire.web.plc.plcBean.MainBean;
import com.lkt.tunnelFire.web.plc.plcBean.SewageBean;
import com.lkt.tunnelFire.web.plc.plcBean.StabilizBean;
import com.lkt.tunnelFire.web.plc.vo.MainPumpVO;
import com.lkt.tunnelFire.web.plc.vo.SewageVO;
import com.lkt.tunnelFire.web.plc.vo.StabilizVO;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.modelmapper.convention.MatchingStrategies;

/**
 * 稳压泵转换工具类
 */
public class StabilizConvertUtil {

    private static final ModelMapper modelMapper = new ModelMapper();

    static {
        // 设置严格的字段匹配策略
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        // 创建类型映射
        TypeMap<StabilizBean, StabilizVO> typeMap = modelMapper.createTypeMap(StabilizBean.class, StabilizVO.class);

        Converter<Integer, String> statusConvert = ctx -> mapPumpWorkStatus(ctx.getSource());
        Converter<Integer, String> inspectStatusConvert = ctx -> mapInspectionFunctionStatus(ctx.getSource());
        Converter<Integer, String> inspectConvert = ctx -> mapinspectionConf(ctx.getSource());
        Converter<Integer, String> modeConvert = ctx -> mpWorkMode(ctx.getSource());
        Converter<Integer, String> functionConvert = ctx -> mapRoundPumpFunction(ctx.getSource());
        Converter<Integer, String> selectionConvert = ctx -> mpSelectionStatus(ctx.getSource());


        // 映射字段
        typeMap.addMappings(mapper -> {
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getOnePumpWorkStatus()), StabilizVO::setOnePumpWorkStatus);
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getTwoPumpWorkStatus()), StabilizVO::setTwoPumpWorkStatus);
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getThreePumpWorkStatus()), StabilizVO::setThreePumpWorkStatus);
            mapper.using(modeConvert).map(src -> mpWorkMode(src.getWorkMode()), StabilizVO::setWorkMode);
            mapper.using(selectionConvert).map(src -> mapMasterSlaveSelectionStatus(src.getMasterSlaveSelectionStatus()), StabilizVO::setMasterSlaveSelectionStatus);
            mapper.using(functionConvert).map(src -> mapRoundPumpFunction(src.getRoundPumpFunction()), StabilizVO::setRoundPumpFunction);
            mapper.using(inspectConvert).map(src -> mapinspectionConf(src.getInspectionConf()), StabilizVO::setInspectionConf);
            mapper.using(inspectStatusConvert).map(src -> mapInspectionFunctionStatus(src.getInspectionFunctionStatus()), StabilizVO::setInspectionFunctionStatus);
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

    private static String mapRoundPumpFunction(Integer roundPumpFunction) {
        switch (roundPumpFunction) {
            case 0:
                return "轮泵关闭";
            case 1:
                return "轮泵开启";
            default:
                return "Invalid";
        }
    }

    private static String mapinspectionConf(Integer inspectionConf) {
        switch (inspectionConf) {
            case 0:
                return "巡检关闭";
            case 1:
                return "巡检开启";
            default:
                return "Invalid";
        }
    }

    private static String mapInspectionFunctionStatus(Integer roundPumpFunction) {
        switch (roundPumpFunction) {
            case 0:
                return "巡检功能未启用";
            case 1:
                return "巡检功能启动";
            case 2:
                return "巡检水泵正在运行";
            default:
                return "Invalid";
        }
    }

    private static String mapMasterSlaveSelectionStatus(Integer masterSlaveSelectionStatus) {
        switch (masterSlaveSelectionStatus) {
            case 0:
                return "无备泵";
            case 1:
                return "自动1泵备用";
            case 2:
                return "自动2泵备用";
            case 3:
                return "自动3泵备用";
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

    public static StabilizVO convert(StabilizBean stabilizBean) {
        return modelMapper.map(stabilizBean, StabilizVO.class);
    }
}
