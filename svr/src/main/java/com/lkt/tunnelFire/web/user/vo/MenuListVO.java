package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
@Data
public class MenuListVO {
    @ApiModelProperty("菜单id")
    private List<Integer> ids;
    @ApiModelProperty("菜单树")
    private List<MenuTreeVO> menuTree;
}
