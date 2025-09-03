package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class OrgDataVO {
    @ApiModelProperty("机构树")
    private List<OrgTreeVO> orgTree;
    @ApiModelProperty("机构id")
    private List<Integer> ids;
}
