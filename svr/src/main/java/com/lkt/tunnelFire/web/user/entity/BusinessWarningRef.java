package com.lkt.tunnelFire.web.user.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@TableName("business_warning_ref")
@Accessors(chain = true)
public class BusinessWarningRef {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField(value = "business_id")
    private Integer businessId;

    @TableField(value = "business_type")
    private String businessType;

    @TableField(value = "sys_warn_id")
    private Integer sysWarnId;
}
