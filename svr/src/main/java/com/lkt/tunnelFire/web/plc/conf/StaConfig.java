package com.lkt.tunnelFire.web.plc.conf;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "sta")
@Configuration
@Getter
@Setter
public class StaConfig {
    private float lowLimit;

    private float highLimit;
}
