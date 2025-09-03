package com.lkt.tunnelFire.web.Scheduled;

import com.alibaba.fastjson.JSONObject;
import com.lkt.tunnelFire.web.plc.plcBean.DeepWellBean;
import com.lkt.tunnelFire.web.plc.plcBean.MainBean;
import com.lkt.tunnelFire.web.plc.plcBean.SewageBean;
import com.lkt.tunnelFire.web.plc.plcBean.StabilizBean;
import com.lkt.tunnelFire.web.plc.util.*;
import com.lkt.tunnelFire.web.plc.vo.DeepWellVO;
import com.lkt.tunnelFire.web.plc.vo.MainPumpVO;
import com.lkt.tunnelFire.web.plc.vo.SewageVO;
import com.lkt.tunnelFire.web.plc.vo.StabilizVO;
import com.lkt.tunnelFire.web.websocket.WebSocketServer;
import com.lkt.tunnelFire.web.websocket.WsMsg;
import lombok.extern.slf4j.Slf4j;
import org.quartz.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DynamicScheduler {
    private Scheduler scheduler;

    private static WebSocketServer webSocketServer;


    @Autowired
    public void setScheduler(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    @Autowired
    public void setWebSocketServer(WebSocketServer webSocketServer) {
        this.webSocketServer = webSocketServer;
    }

    // 方法用于根据数据库中的配置来创建或更新定时任务
    public void createOrUpdateJob(String jobName, String cronExpression) throws SchedulerException {
        JobDetail job = JobBuilder.newJob(MyJob.class)
                .withIdentity(jobName, "group1")
                .build();
        CronTrigger trigger = TriggerBuilder.newTrigger()
                .withIdentity(jobName + "-trigger", "group1")
                .withSchedule(CronScheduleBuilder.cronSchedule(cronExpression))
                .build();
        try {
            scheduler.scheduleJob(job, trigger);
            log.info("创建或更新定时任务成功：" + jobName);
        } catch (SchedulerException e) {
            // 如果已经存在，则更新触发器
            scheduler.rescheduleJob(trigger.getKey(), trigger);
        }
    }


    // 定义定时任务执行的具体逻辑
    public static class MyJob implements Job {
        @Override
        public void execute(JobExecutionContext context) throws JobExecutionException {
            // 这里可以执行你的业务逻辑
            try {
                JobDetail jobDetail = context.getJobDetail();
                String name = jobDetail.getKey().getName();
                // name  plc控制类型 A B C类：_ip模式
                if (name.contains("_")) {
                    String[] split = name.split("_");
                    String ip = split[1];
                    String type = split[0];
                    switch (type) {
                        case "A":
                            MainBean mainBean = MainPumpUtil.readBean(ip);
                            if (mainBean != null) {
                                log.info("ip :" + ip + "的主泵——————————mainBean 读取成功" + mainBean);
                                MainPumpVO mainPumpVO = new MainPumpVO();
                                BeanUtils.copyProperties(mainBean, mainPumpVO);
                                mainPumpVO.setPipePressure(FloatUtil.roundToTwoDecimals(mainPumpVO.getPipePressure()));
                                sendMsg(mainPumpVO, type, ip, "主泵");
                            } else {
                                log.info("ip :" + ip + "的主泵+++++++mainBean 读取失败");
                            }
                            break;
                        case "B":
                            StabilizBean stabilizBean = StabilizPumpUtil.readBean(ip);
                            if (stabilizBean != null) {
                                log.info("ip :" + ip + "的稳压泵—————————— 读取成功" + stabilizBean);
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
                                sendMsg(stabilizVO, type, ip, "稳压泵");
                            } else {
                                log.info("ip :" + ip + "的稳压泵+++++++ 读取失败");
                            }
                            SewageBean sewageBean = SewagePumpUtil.readBean(ip);
                            if (sewageBean != null) {
                                log.info("ip :" + ip + "的排污泵—————————— 读取成功" + sewageBean);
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
                                sendMsg(sewageVO, type, ip, "排污泵");
                            } else {
                                log.info("ip :" + ip + "的排污泵+++++++ 读取失败");
                            }
                            break;
                        case "C":
                            DeepWellBean deepWellBean = DeepWellPumpUtil.readBean(ip);
                            if (deepWellBean != null) {
                                log.info("ip :" + ip + "的深井泵—————————— 读取成功" + deepWellBean);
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
                                sendMsg(deepWellVO, type, ip, "深井泵");
                            } else {
                                log.info("ip :" + ip + "的深井泵+++++++ 读取失败");
                            }

                            break;
                        default:
                    }
                }
            } catch (Exception e) {
                log.error("读取数据异常", e);
            }

        }

        private static void sendMsg(Object object, String type, String ip, String name) {
            WsMsg wsMsg;
            wsMsg = new WsMsg();
            wsMsg.setData(object);
            wsMsg.setModelType(type);
            wsMsg.setIp(ip);
            wsMsg.setName(name);
            webSocketServer.sendMsg(JSONObject.toJSONString(wsMsg));
        }
    }

    // 关闭定时任务 String jobName

    /**
     * jobName
     * plcModel.getPlcType() + "_" + tunnelConf.getPlcIp();
     * plc分类如 A_192.168.1.1
     *
     * @param jobName 任务名称
     */
    public void stopJob(String jobName) {
        JobKey jobKey = new JobKey(jobName, "group1");
        JobDetail jobDetail = null;
        try {
            jobDetail = scheduler.getJobDetail(jobKey);
        } catch (SchedulerException e) {
            log.error("获取定时任务失败", e);
        }
        if (jobDetail == null) {
            return;
        }
        try {
            scheduler.deleteJob(jobKey);
        } catch (SchedulerException e) {
            log.error("删除定时任务失败", e);
        }
    }

}
