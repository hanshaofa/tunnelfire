package com.lkt.tunnelFire.web.plc.conf;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "deep")
@Configuration
@Getter
@Setter
public class DeepConfig {
    private float lowLimit;

    private float highLimit;
}
