package com.lkt.tunnelFire.web.dict.vo;

import com.lkt.tunnelFire.web.common.vo.PageQueryVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class DictListResultVO extends PageQueryVO {

    @ApiModelProperty(value = "字典id", required = true)
    private Integer id;

    @ApiModelProperty(value = "字典名称", required = true)
    private String name;
    
    @ApiModelProperty(value = "字典编号", required = true)
    private String code;

    @ApiModelProperty(value = "描述", required = true)
    private String des;
}
