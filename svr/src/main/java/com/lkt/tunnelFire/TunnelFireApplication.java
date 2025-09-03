package com.lkt.tunnelFire;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.net.InetAddress;

@Slf4j
@EnableTransactionManagement
@MapperScan("com.lkt.*.*.*.mapper")
@SpringBootApplication
@EnableCaching
public class TunnelFireApplication {

    public static void main(String[] args) throws Exception{

        ConfigurableApplicationContext application =
                SpringApplication.run(TunnelFireApplication.class,args);

        print(application);

    }

    /**
     * 打印内容
     * @param app
     */
    public static void print(ConfigurableApplicationContext app)throws Exception{
        ConfigurableEnvironment env = app.getEnvironment();
        String ip = InetAddress.getLocalHost().getHostAddress();
        String port = env.getProperty("server.port");
        log.info("\n----------------------------------------------------------\n\t" +
                "Application  is running! Access URLs:\n\t" +
                "Local: \t\thttp://localhost:" + port + "/\n\t" +
                "External: \thttp://" + ip + ":" + port +  "/\n\t" +
                "Swagger文档: \thttp://" + ip + ":" + port  + "/api/doc.html\n" +
                "----------------------------------------------------------");
    }

}
