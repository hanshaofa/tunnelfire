package com.lkt.tunnelFire.web.user.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 系统预警信息
 * </p>
 *
 * @author 肖强
 * @since 2022-06-06
 */
@Data
public class SysWarning implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 标题
     */
    @TableField("title")
    private String title;

    /**
     * 内容
     */
    @TableField("content")
    private String content;

    /**
     * 类别
     */
    @TableField("type")
    private Integer type;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 参数
     */
    @TableField("param")
    private String param;


    /**
     * 创建人
     */
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private Integer createBy;


    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Long createTime;


    /**
     * 预警仓库
     */
    @TableField("stock_id")
    private Integer stockId;


    /**
     * 月份
     */
    @TableField("month")
    private Integer month;


    /**
     * 年份
     */
    @TableField("year")
    private Integer year;


}
