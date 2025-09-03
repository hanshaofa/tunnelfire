package com.lkt.tunnelFire.web.plc.conf;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "main")
@Configuration
@Getter
@Setter
public class MainConfig {
    private float lowLimit;

    private float highLimit;
}
