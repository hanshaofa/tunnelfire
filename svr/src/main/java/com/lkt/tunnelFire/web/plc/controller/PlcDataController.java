package com.lkt.tunnelFire.web.plc.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.xingshuangs.iot.protocol.s7.service.S7PLC;
import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.result.BizErrWrapper;
import com.lkt.tunnelFire.web.plc.entity.Tunnel;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.plcBean.DeepWellBean;
import com.lkt.tunnelFire.web.plc.plcBean.MainBean;
import com.lkt.tunnelFire.web.plc.plcBean.SewageBean;
import com.lkt.tunnelFire.web.plc.plcBean.StabilizBean;
import com.lkt.tunnelFire.web.plc.service.PlcModelService;
import com.lkt.tunnelFire.web.plc.service.TunnelConfService;
import com.lkt.tunnelFire.web.plc.service.TunnelService;
import com.lkt.tunnelFire.web.plc.util.*;
import com.lkt.tunnelFire.web.plc.vo.*;
import com.lkt.tunnelFire.web.websocket.WebSocketServer;
import com.lkt.tunnelFire.web.websocket.WsMsg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * 读取/写入 示例
 */
// @Component
@Slf4j
@Api(tags = "plc空控制管理")
@RestController
@RequestMapping("/plcControl")
public class PlcDataController {


    @Autowired
    private TunnelConfService tunnelConfService;

    @Autowired
    private PlcModelService plcModelService;

    @Autowired
    private WebSocketServer webSocketServer;

    @Autowired
    private TunnelService tunnelService;


    /**
     * 读取 主泵plc数据
     *
     * @return MainBean
     */
    @GetMapping("/readMainPump")
    public MainBean demoBean(String ip) {
        /*S7PLC s7PLC = S7PlcUtil.createConnect(ip);
        S7Serializer s7Serializer = S7Serializer.newInstance(s7PLC);
        // 读取plc数据
        MainBean read = s7Serializer.read(MainBean.class);*/
        MainBean read = S7PlcUtil.readBean(ip, MainBean.class);
        return read;
    }

    /**
     * plc 地址写数据
     */
    @GetMapping("/writeMainPump")
    public void writeMainPump() {
        S7PLC s7PLC = S7PlcUtil.createConnect("127.0.0.1");
        // 启动/停止 泵；压力过高过低值
        // 4	VW160	过高压力设定	32位浮点数
        // 4	VW164	过低压力设定	32位浮点数
        s7PLC.writeFloat32("VW160", 100);
        s7PLC.writeFloat32("VW164", 50);
        // VW180	手动/自动模式	0手动/1自动
        s7PLC.writeUInt16("VW180", 1);
    }

    /**
     * 主泵控制
     *
     * @param vo
     * @return
     */
    @PostMapping("/main/control")
    @ApiOperation(value = "主泵控制")
    public String mainControl(@RequestBody ControlVO vo) {
        if (vo == null) {
            throw new BizException(new BizErrWrapper(2, "命令不能为空"));
        }

        if (vo.getWorkMode() != null) {
            if (vo.getWorkMode() == 1) {
                MainPumpUtil.switchAutoMode(vo.getIp());
            } else {
                MainPumpUtil.switchManualMode(vo.getIp());
            }
        }

        if (vo.getHigh() != null) {
            MainPumpUtil.setHighPressureValue(vo.getIp(), vo.getHigh());
        }

        if (vo.getLow() != null) {
            MainPumpUtil.setLowPressureValue(vo.getIp(), vo.getLow());
        }

        if (vo.getPower() != null) {
            if (vo.getPower() == 0) {
                MainPumpUtil.stopPump(vo.getIp());
            } else {
                MainPumpUtil.startPump(vo.getIp());
            }
        }
        MainBean mainBean = MainPumpUtil.readBean(vo.getIp());
        MainPumpVO mainPumpVO = new MainPumpVO();
        BeanUtils.copyProperties(mainBean,mainPumpVO);
        sendMsg(mainPumpVO, "A", vo.getIp(),"主泵");
        return ResultConstants.SUCCESS;
    }

    /**
     * 污水泵控制
     *
     * @param vo
     * @return
     */
    @PostMapping("/sewage/control")
    @ApiOperation(value = "排污泵控制")
    public String sewageControl(@RequestBody ControlVO vo) {
        if (vo == null) {
            throw new BizException(new BizErrWrapper(2, "命令不能为空"));
        }

        if (vo.getWorkMode() != null) {
            if (vo.getWorkMode() == 1) {
                SewagePumpUtil.switchAutoMode(vo.getIp());
            } else {
                SewagePumpUtil.switchManualMode(vo.getIp());
            }
        }

        if (vo.getHigh() != null) {
            SewagePumpUtil.setHighPressureValue(vo.getIp(), vo.getHigh());
        }

        if (vo.getLow() != null) {
            SewagePumpUtil.setLowPressureValue(vo.getIp(), vo.getLow());
        }

        if (vo.getPower() != null) {
            if (vo.getPower() == 0) {
                SewagePumpUtil.stopPump(vo.getIp());
            } else {
                SewagePumpUtil.startPump(vo.getIp());
            }
        }
        SewageBean sewageBean  = SewagePumpUtil.readBean(vo.getIp());
        SewageVO sewageVO = new SewageVO();
        BeanUtils.copyProperties(sewageBean,sewageVO);
        sendMsg(sewageVO,"B", vo.getIp(), "排污泵");
        return ResultConstants.SUCCESS;
    }

    /**
     * 稳压泵控制
     *
     * @param vo
     * @return
     */
    @ApiOperation(value = "稳压泵控制")
    @PostMapping("/stabiliz/control")
    public String stabilizControl(@RequestBody ControlVO vo) {
        if (vo == null) {
            throw new BizException(new BizErrWrapper(2, "命令不能为空"));
        }
        if (vo.getWorkMode() != null) {
            if (vo.getWorkMode() == 1) {
                StabilizPumpUtil.switchAutoMode(vo.getIp());
            } else {
                StabilizPumpUtil.switchManualMode(vo.getIp());
            }
        }

        if (vo.getHigh() != null) {
            StabilizPumpUtil.setHighPressureValue(vo.getIp(), vo.getHigh());
        }

        if (vo.getLow() != null) {
            StabilizPumpUtil.setLowPressureValue(vo.getIp(), vo.getLow());
        }

        if (vo.getPower() != null) {
            if (vo.getPower() == 0) {
                StabilizPumpUtil.stopPump(vo.getIp());
            } else {
                StabilizPumpUtil.startPump(vo.getIp());
            }
        }
        StabilizBean stabilizBean = StabilizPumpUtil.readBean(vo.getIp());
        StabilizVO stabilizVO = new StabilizVO();
        BeanUtils.copyProperties(stabilizBean,stabilizVO);
        sendMsg(stabilizVO,"B", vo.getIp(), "稳压泵");
        return ResultConstants.SUCCESS;
    }

    /**
     * 深井泵控制
     *
     * @param vo
     * @return
     */
    @ApiOperation(value = "深井泵控制")
    @PostMapping("/deep/control")
    public String deepControl(@RequestBody ControlVO vo) {
        if (vo == null) {
            throw new BizException(new BizErrWrapper(2, "命令不能为空"));
        }
        if (vo.getWorkMode() != null) {
            if (vo.getWorkMode() == 1) {
                DeepWellPumpUtil.switchAutoMode(vo.getIp());
            } else {
                DeepWellPumpUtil.switchManualMode(vo.getIp());
            }
        }

        if (vo.getHigh() != null) {
            DeepWellPumpUtil.setHighPressureValue(vo.getIp(), vo.getHigh());
        }

        if (vo.getLow() != null) {
            DeepWellPumpUtil.setLowPressureValue(vo.getIp(), vo.getLow());
        }

        if (vo.getPower() != null) {
            if (vo.getPower() == 0) {
                DeepWellPumpUtil.stopPump(vo.getIp());
            } else {
                DeepWellPumpUtil.startPump(vo.getIp());
            }
        }
        DeepWellBean deepWellBean = DeepWellPumpUtil.readBean(vo.getIp());
        DeepWellVO deepWellVO = new DeepWellVO();
        BeanUtils.copyProperties(deepWellBean,deepWellVO);
        sendMsg(deepWellVO,"C", vo.getIp(), "深井泵");
        return ResultConstants.SUCCESS;
    }


    /**
     * 泵控制页面 数据初始化
     */
    @ApiOperation(value = "泵控制页面 数据初始化")
    @GetMapping("/pumpDataInit/{tunnelId}")
    public void pumpDataInit(@PathVariable("tunnelId") String tunnelId) {
        Tunnel tunnel = tunnelService.getById(tunnelId);
        // 根据tunnelId查询隧道 plc配置信息
        List<TunnelConf> tunnelConfs = tunnelConfService.listByTunnelId(tunnelId);
        // modelId 1 主泵 A
        // modelId 2 排污/稳压泵PLC B
        // modelId 3, 深井泵PLC, C
        // 从 PumpDataUtil 获取数据, 如果为空，则从PLC读取
        String type;
        String errStr = "";
        for (TunnelConf tunnelConf : tunnelConfs) {
            // 主泵
            String plcIp = tunnelConf.getPlcIp();
            if (tunnelConf.getModelId() == 1) {
                type = "A";
                // 异步执行读取数据
                MainBean mainBean = MainPumpUtil.readBean(plcIp);
                if (mainBean != null) {
                    MainPumpVO mainPumpVO = new MainPumpVO();
                    BeanUtils.copyProperties(mainBean, mainPumpVO);
                    mainPumpVO.setPipePressure(FloatUtil.roundToTwoDecimals(mainPumpVO.getPipePressure()));
                    sendMsg(mainPumpVO, type, plcIp, "主泵");
                } else {
                    errStr += tunnel.getName() + plcIp + "主泵数据获取失败;";
                }
            }
            // 排污/稳压泵
            if (tunnelConf.getModelId() == 2) {
                type = "B";
                SewageBean sewageBean = SewagePumpUtil.readBean(plcIp);
                if (sewageBean != null) {
                    SewageVO sewageVO = new SewageVO();
                    BeanUtils.copyProperties(sewageBean, sewageVO);
                    sewageVO.setSewageLevel(FloatUtil.roundToTwoDecimals(sewageVO.getSewageLevel()));
                    sewageVO.setOnePumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getOnePumpFaultCode())));
                    sewageVO.setTwoPumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getTwoPumpFaultCode())));
                    sewageVO.setThreePumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getThreePumpFaultCode())));
                    sewageVO.setOnePumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getOnePumpAlarmCode())));
                    sewageVO.setTwoPumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getTwoPumpAlarmCode())));
                    sewageVO.setThreePumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getThreePumpAlarmCode())));
                    sewageVO.setSystemFaultCode(SystemFaultUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getSystemFaultCode())));
                    sewageVO.setSystemAlarmCode(SystemWarningUtil.getFaultCode(HexToBinary.hexToBinary(sewageBean.getSystemAlarmCode())));
                    sendMsg(sewageVO, type, plcIp, "排污泵");
                } else {
                    errStr += tunnel.getName() + plcIp + "排污泵数据获取失败;";
                }
                StabilizBean stabilizBean = StabilizPumpUtil.readBean(plcIp);
                if (stabilizBean != null) {
                    StabilizVO stabilizVO = new StabilizVO();
                    BeanUtils.copyProperties(stabilizBean, stabilizVO);
                    stabilizVO.setPipePressure(FloatUtil.roundToTwoDecimals(stabilizVO.getPipePressure()));
                    stabilizVO.setOnePumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getOnePumpFaultCode())));
                    stabilizVO.setTwoPumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getTwoPumpFaultCode())));
                    stabilizVO.setThreePumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getThreePumpFaultCode())));
                    stabilizVO.setOnePumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getOnePumpAlarmCode())));
                    stabilizVO.setTwoPumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getTwoPumpAlarmCode())));
                    stabilizVO.setThreePumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getThreePumpAlarmCode())));
                    stabilizVO.setSystemFaultCode(SystemFaultUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getSystemFaultCode())));
                    stabilizVO.setSystemAlarmCode(SystemWarningUtil.getFaultCode(HexToBinary.hexToBinary(stabilizBean.getSystemAlarmCode())));
                    sendMsg(stabilizVO, type, plcIp, "稳压泵");
                } else {
                    errStr += tunnel.getName() + plcIp + "稳压泵数据获取失败;";
                }
            }
            // 深井泵
            if (tunnelConf.getModelId() == 3) {
                type = "C";
                DeepWellBean deepWellBean = DeepWellPumpUtil.readBean(plcIp);
                if (deepWellBean != null) {
                    DeepWellVO deepWellVO = new DeepWellVO();
                    BeanUtils.copyProperties(deepWellBean, deepWellVO);
                    deepWellVO.setOnePumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getOnePumpFaultCode())));
                    deepWellVO.setTwoPumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getTwoPumpFaultCode())));
                    deepWellVO.setThreePumpFaultCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getThreePumpFaultCode())));
                    deepWellVO.setOnePumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getOnePumpAlarmCode())));
                    deepWellVO.setTwoPumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getTwoPumpAlarmCode())));
                    deepWellVO.setThreePumpAlarmCode(PumpFaultUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getThreePumpAlarmCode())));
                    deepWellVO.setSystemFaultCode(SystemFaultUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getSystemFaultCode())));
                    deepWellVO.setSystemAlarmCode(SystemWarningUtil.getFaultCode(HexToBinary.hexToBinary(deepWellBean.getSystemAlarmCode())));
                    sendMsg(deepWellVO, type, plcIp, "深井泵");
                } else {
                    errStr += tunnel.getName() + plcIp + "深井泵数据获取失败;";
                }
            }
        }
        if (!StringUtils.isEmpty(errStr)) {
            throw new BizException(new BizErrWrapper(2, errStr));
        }
    }

    /**
     * 发送数据
     *
     * @param object
     * @param type
     * @param ip
     * @param name
     */
    private void sendMsg(Object object, String type, String ip, String name) {
        WsMsg wsMsg;
        wsMsg = new WsMsg();
        wsMsg.setData(object);
        wsMsg.setModelType(type);
        wsMsg.setIp(ip);
        wsMsg.setName(name);
        webSocketServer.sendMsg(JSONObject.toJSONString(wsMsg));
    }


}
