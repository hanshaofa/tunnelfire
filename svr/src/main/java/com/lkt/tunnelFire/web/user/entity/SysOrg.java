package com.lkt.tunnelFire.web.user.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;

/**
 * <p>
 * 系统机构表
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
public class SysOrg implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 父级机构
     */
    @TableField("parent_id")
    private Integer parentId;

    /**
     * 机构名称
     */
    @TableField("name")
    private String name;

    /**
     * 顺序
     */
    @TableField("sort_no")
    private Integer sortNo;

    /**
     * 描述
     */
    @TableField("des")
    private String des;

    /**
     * 种类;机构类别 1总行 2城商行 3一级支行 4二级支行
     */
    @TableField("category")
    private String category;

    /**
     * 类型;机构类型 1部门 2机构
     */
    @TableField("type")
    private String type;

    /**
     * 机构编号
     */
    @TableField("code")
    private String code;

    /**
     * 机构级别
     */
    @TableField("level")
    private String level;

    /**
     * 联系电话
     */
    @TableField("tel")
    private String tel;

    /**
     * 传真
     */
    @TableField("fax")
    private String fax;

    /**
     * 地址
     */
    @TableField("address")
    private String address;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 状态;状态（1启用，0不启用）
     */
    @TableField("status")
    private String status;

    /**
     * 是否删除;删除状态（0，正常，1已删除）
     */
    @TableField(value = "is_del", fill = FieldFill.INSERT)
    @TableLogic(value="0",delval="1")
    private Boolean isDel;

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
     * 更新人
     */
    @TableField(value = "update_by", fill = FieldFill.INSERT)
    private Integer updateBy;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT)
    private Long updateTime;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSortNo() {
        return sortNo;
    }

    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getDel() {
        return isDel;
    }

    public void setDel(Boolean del) {
        isDel = del;
    }

    public Integer getCreateBy() {
        return createBy;
    }

    public void setCreateBy(Integer createBy) {
        this.createBy = createBy;
    }



    public Integer getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(Integer updateBy) {
        this.updateBy = updateBy;
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public Long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "SysOrg{" +
        "id=" + id +
        ", parentId=" + parentId +
        ", name=" + name +
        ", sortNo=" + sortNo +
        ", des=" + des +
        ", category=" + category +
        ", type=" + type +
        ", code=" + code +
        ", level=" + level +
        ", tel=" + tel +
        ", fax=" + fax +
        ", address=" + address +
        ", remark=" + remark +
        ", status=" + status +
        ", isDel=" + isDel +
        ", createBy=" + createBy +
        ", createTime=" + createTime +
        ", updateBy=" + updateBy +
        ", updateTime=" + updateTime +
        "}";
    }
}
