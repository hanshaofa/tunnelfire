package com.lkt.tunnelFire.web.Scheduled;

import com.lkt.tunnelFire.web.plc.entity.PlcModel;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.service.PlcModelService;
import com.lkt.tunnelFire.web.plc.service.TunnelConfService;
import lombok.extern.slf4j.Slf4j;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class JobConfigurationService {

    @Autowired
    private DynamicScheduler dynamicScheduler;


    @Autowired
    private TunnelConfService tunnelConfService;

    @Autowired
    private PlcModelService plcModelService;


    public void configureJobs() {
        List<TunnelConf> list = tunnelConfService.list();
        // 每10秒执行一次
        String cronExpression = "0/10 * * ? * *";
        // 每分钟执行一次
        // String cronExpression = "0 0/1 * ? * *";
        try {
            for (TunnelConf tunnelConf : list) {
                Integer modelId = tunnelConf.getModelId();
                PlcModel plcModel = plcModelService.getById(modelId);
                String jobName = plcModel.getPlcType() + "_" + tunnelConf.getPlcIp();
                log.info(jobName);
                dynamicScheduler.createOrUpdateJob(jobName, cronExpression);
                // 暂定间间隔
                Thread.sleep(500);
            }
        } catch (SchedulerException e) {
            log.error("定时任务配置失败", e);
        } catch (InterruptedException e) {
            log.error("定时任务配置失败", e);
        }
    }
}
