package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class SysUserVO {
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
     * 密码
     */
    @ApiModelProperty("密码")
    private String password;
    /**
     * 姓名
     */
    @ApiModelProperty("用户姓名")
    @NotBlank(message = "姓名必填")
    @Length(max = 90, message = "姓名长度必须位于90之内")
    private String name;

    /**
     * 性别
     */
    @ApiModelProperty("性别")
    @NotBlank(message = "性别必填")
    @Length(max = 10, message = "姓名长度必须位于10之内")
    private String gender;

    /**
     * 手机号
     */
    @ApiModelProperty("手机号")
    @NotBlank(message = "手机号")
    private String phone;

    /**
     * 状态
     */
    @ApiModelProperty("状态")
    @NotBlank(message = "状态")
    private String status;

    /**
     * 生日
     */
    @ApiModelProperty("生日")
    @NotBlank(message = "生日必填")
    @Length(max = 20, message = "姓名长度必须位于20之内")
    private String birthday;

    /**
     * 工号
     */
    @ApiModelProperty("工号")
    @NotBlank(message = "工号必填")
    @Length(max = 50, message = "工号长度必须位于50之内")
    private String workNum;

    /**
     * 工号
     */
    @ApiModelProperty("职务")
    @Length(max = 20, message = "职务长度必须位于50之内")
    private String post;


    /**
     * 所属机构
     */
    @ApiModelProperty("机构名称")
    private String orgName;


    /**
     * 角色名称
     */
    @ApiModelProperty("角色名称")
    private String roles;

    /**
     * 工号
     */
    @ApiModelProperty("职务码值含义")
    private String postLabel;




}
