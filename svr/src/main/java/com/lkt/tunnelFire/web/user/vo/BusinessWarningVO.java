package com.lkt.tunnelFire.web.user.vo;


import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class BusinessWarningVO {

    private Integer businessId;

    private String businessType;

    private Integer sysWarnId;

    private Integer type;
}
