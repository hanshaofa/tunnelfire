package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class UpdateUserVO {
    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    @NotNull(message = "用户id必填")
    private Integer id;


    /**
     * 登录账号
     */
    @ApiModelProperty("登录账号")
    @Length(max = 50, message = "account长度必须位于50之内")
    @NotBlank(message = "账号必填")
    private String account;



    /**
     * 姓名
     */
    @ApiModelProperty("用户姓名")
    @Length(max = 90, message = "姓名长度必须位于90之内")
    private String name;

    /**
     * 性别
     */
    @ApiModelProperty("性别")
    @Length(max = 10, message = "姓名长度必须位于10之内")
    private String gender;

    /**
     * 生日
     */
    @ApiModelProperty("生日")
    @Length(max = 20, message = "姓名长度必须位于20之内")
    private String birthday;

    /**
     * 工号
     */
    @ApiModelProperty("工号")
    @Length(max = 50, message = "工号长度必须位于50之内")
    private String workNum;
    /**
     * 身份证
     */
    @ApiModelProperty("身份证")
    @Length(max = 50, message = "工号长度必须位于50之内")
    private String idCard;
    /**
     * 工号
     */
    @ApiModelProperty("职务")
    @Length(max = 20, message = "职务长度必须位于50之内")
    private String post;


    /**
     * 角色
     */
    @ApiModelProperty("角色id")
    private List<Integer> roleIds;

    /**
     * 所属机构
     */
    @ApiModelProperty("机构id")
    private Integer orgId;

    /**
     * 用户头像图片
     */
    @ApiModelProperty("用户头像图片")
    private String pic;
    /**
     * 邮箱
     */
    @ApiModelProperty("邮箱")
    private String email;

    /**
     * 手机号码
     */
    @ApiModelProperty("手机号码")
    private String phone;

    /**
     * 座机
     */
    @ApiModelProperty("座机")
    private String tel;

    @ApiModelProperty(value = "关联仓库ids")
    private String stockIds;

}
