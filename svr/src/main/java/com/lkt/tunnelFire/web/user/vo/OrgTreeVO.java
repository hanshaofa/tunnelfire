package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class OrgTreeVO {
    /**
     * id
     */
    @ApiModelProperty("修改操作时必传")
    private Integer id;

    /**
     * 父级机构
     */
    @ApiModelProperty("父级机构")
    private Integer parentId;
    /**
     * 机构名称
     */
    @ApiModelProperty("机构名称")
    @Length(max = 90, message = "name长度必须位于90之内")
    @NotBlank(message = "name为必填项")
    private String name;

    /**
     * 机构编码
     */
    @ApiModelProperty("机构编码")
    @Length(max = 20, message = "code长度必须位于20之内")
    private String code;
    /**
     * 电话
     */
    @ApiModelProperty("电话")
    @Length(max = 20, message = "电话长度必须位于20之内")
    private String type;
    /**
     * 传真
     */
    @ApiModelProperty("传真")
    @Length(max = 32, message = "传真长度必须位于32之内")
    private String fax;
    /**
     * 地址
     */
    @ApiModelProperty("地址")
    @Length(max = 200, message = "传真长度必须位于200之内")
    private String address;

    /**
     * 排序
     */
    @ApiModelProperty("地址")
    @Length(max = 200, message = "传真长度必须位于200之内")
    private Integer sortNo;

    /**
     * 备注
     */
    @ApiModelProperty("备注")
    @Length(max = 500, message = "备注长度必须位于500之内")
    private String remark;

    /**
     * value
     */
    @ApiModelProperty("value")
    private Integer value;
    /**
     * title
     */
    @ApiModelProperty("title")
    private String title;

    /**
     * key
     */
    @ApiModelProperty("key")
    private Integer key;


    @ApiModelProperty("孩子节点")
    private List<OrgTreeVO> children;

}
