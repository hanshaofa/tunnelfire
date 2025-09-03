package com.lkt.tunnelFire.web.Scheduled;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements ApplicationRunner {

    @Autowired
    private JobConfigurationService jobConfigurationService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 应用启动完成后立即加载定时任务
        jobConfigurationService.configureJobs();
    }
}
