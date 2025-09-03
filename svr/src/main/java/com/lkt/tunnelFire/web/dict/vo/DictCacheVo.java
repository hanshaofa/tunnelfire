package com.lkt.tunnelFire.web.dict.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @description:
 * @author: lyj
 * @date: Created in 2022-03-21 14:00
 * @version:
 * @modified By:
 */
@Data
@Accessors(chain = true)
public class DictCacheVo {
    @ApiModelProperty("字典id")
    private Integer dictId;
    //字段类型
    @ApiModelProperty("字段类型")
    private String type;
    //字典名称
    @ApiModelProperty("字典名称")
    private String name;

    //排序号
    @ApiModelProperty("排序号")
    private Integer sort;
    @ApiModelProperty("字典状态1有效0无效")
    //字典状态1有效0无效
    private Integer status;
    //备注
    @ApiModelProperty("备注")
    private String remark;


    @ApiModelProperty("字典项id")
    private Integer itemId;

    //字典名称
    @ApiModelProperty("字典项值")
    @TableField("value")
    private String value;
    //排序号
    @ApiModelProperty("字典项描述")
    @TableField("label")
    private String label;
    //字典状态1有效0无效
    @ApiModelProperty("字典项状态")
    @TableField("item_status")
    private Integer itemStatus;
    //备注
    @ApiModelProperty("字典项状态")
    @TableField("item_sort")
    private String itemSort;
}
