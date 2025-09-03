package com.lkt.tunnelFire.web.plc.util;

import com.lkt.tunnelFire.web.plc.plcBean.DeepWellBean;
import com.lkt.tunnelFire.web.plc.vo.DeepWellVO;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.modelmapper.convention.MatchingStrategies;

/**
 *深井泵转换工具类
 */
public class DeepWellConvertUtil {
    private static final ModelMapper modelMapper = new ModelMapper();

    static {
        // 设置严格的字段匹配策略
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        // 创建类型映射
        TypeMap<DeepWellBean, DeepWellVO> typeMap = modelMapper.createTypeMap(DeepWellBean.class, DeepWellVO.class);

        //定义转换器
        Converter<Integer, String> statusConvert = ctx -> mapPumpWorkStatus(ctx.getSource());
        Converter<Integer, String> modeConvert = ctx -> mapWorkMode(ctx.getSource());
        Converter<Integer, String> selectionConvert = ctx -> mapMasterSlaveSelectionStatus(ctx.getSource());
        Converter<Integer, String> functionConvert = ctx -> mapRoundPumpFunction(ctx.getSource());
        Converter<Integer, String> inspectionConvert = ctx -> mapInspectionFunctionStatus(ctx.getSource());

        // 映射字段
        typeMap.addMappings(mapper -> {
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getOnePumpWorkStatus()), DeepWellVO::setOnePumpWorkStatus);
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getTwoPumpWorkStatus()), DeepWellVO::setTwoPumpWorkStatus);
            mapper.using(statusConvert).map(src -> mapPumpWorkStatus(src.getThreePumpWorkStatus()), DeepWellVO::setThreePumpWorkStatus);
            mapper.using(modeConvert).map(src -> mapWorkMode(src.getWorkMode()), DeepWellVO::setWorkMode);
            mapper.using(selectionConvert).map(src -> mapMasterSlaveSelectionStatus(src.getMasterSlaveSelectionStatus()), DeepWellVO::setMasterSlaveSelectionStatus);
            mapper.using(functionConvert).map(src -> mapRoundPumpFunction(src.getRoundPumpFunction()), DeepWellVO::setRoundPumpFunction);
            mapper.using(inspectionConvert).map(src -> mapInspectionFunctionStatus(src.getInspectionFunctionStatus()), DeepWellVO::setInspectionFunctionStatus);
        });
    }

    private static String mapPumpWorkStatus(Integer PumpWorkStatus) {
        switch (PumpWorkStatus) {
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

    private static String mapWorkMode(Integer workMode) {
        switch (workMode) {
            case 0:
                return "手动";
            case 1:
                return "自动";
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

    public static DeepWellVO convert(DeepWellBean deepWellBean) {
        return modelMapper.map(deepWellBean, DeepWellVO.class);
    }
}
