package com.lkt.tunnelFire.web.dict.vo;

import com.lkt.tunnelFire.web.common.vo.PageQueryVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class DictListVO extends PageQueryVO {

    @ApiModelProperty(value = "字典名称", required = true)
    private String name;

    @ApiModelProperty(value = "字典编号", required = true)
    private String code;
}
