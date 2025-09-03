package com.lkt.tunnelFire.web.user.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;

/**
 * <p>
 * 菜单权限管理
 * </p>
 *
 * @author 肖强
 * @since 2022-04-28
 */
public class SysPermission implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 父级菜单id
     */
    @TableField("parent_id")
    private Integer parentId;

    /**
     * 菜单名称
     */
    @TableField("name")
    private String name;

    /**
     * 路径
     */
    @TableField("path")
    private String path;

    /**
     * 组件
     */
    @TableField("component")
    private String component;

    /**
     * 组件名称
     */
    @TableField("component_name")
    private String componentName;

    /**
     * 默认跳转地址
     */
    @TableField("redirect")
    private String redirect;

    /**
     * 菜单类型
     */
    @TableField("type")
    private String type;

    /**
     * 菜单权限编码
     */
    @TableField("perms")
    private String perms;

    /**
     * 权限策略1显示2禁用
     */
    @TableField("perms_type")
    private String permsType;

    /**
     * 菜单排序
     */
    @TableField("sort_no")
    private Integer sortNo;

    /**
     * 总是展示
     */
    @TableField("always_show")
    private Boolean alwaysShow;

    /**
     * 图片
     */
    @TableField("icon")
    private String icon;

    /**
     * 是否路由菜单
     */
    @TableField("is_route")
    private Boolean route;

    /**
     * 是否叶子节点
     */
    @TableField("is_leaf")
    private Boolean isLeaf;

    /**
     * 是否缓存该页面
     */
    @TableField("keep_alive")
    private Boolean keepAlive;

    /**
     * 是否隐藏路由
     */
    @TableField("hidden")
    private Boolean hidden;

    /**
     * 是否隐藏tab
     */
    @TableField("hide_tab")
    private Boolean hideTab;

    /**
     * 描述
     */
    @TableField("description")
    private String description;
    /**
     * 是否删除 1 删除 0 正常
     */
    @TableField(value = "is_del", fill = FieldFill.INSERT)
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
    /**
     * 授权标识
     */
    @TableField("grand")
    private String grand;

    /**
     * 状态 1有效 0无效
     */
    @TableField("status")
    private String status;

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

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getComponent() {
        return component;
    }

    public void setComponent(String component) {
        this.component = component;
    }

    public String getComponentName() {
        return componentName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPerms() {
        return perms;
    }

    public void setPerms(String perms) {
        this.perms = perms;
    }

    public String getPermsType() {
        return permsType;
    }

    public void setPermsType(String permsType) {
        this.permsType = permsType;
    }

    public Integer getSortNo() {
        return sortNo;
    }

    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }



    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }



    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public Boolean getDel() {
        return isDel;
    }

    public void setDel(Boolean del) {
        isDel = del;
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

    public String getGrand() {
        return grand;
    }

    public void setGrand(String grand) {
        this.grand = grand;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getAlwaysShow() {
        return alwaysShow;
    }

    public void setAlwaysShow(Boolean alwaysShow) {
        this.alwaysShow = alwaysShow;
    }

    public Boolean getRoute() {
        return route;
    }

    public void setRoute(Boolean route) {
        this.route = route;
    }

    public Boolean getLeaf() {
        return isLeaf;
    }

    public void setLeaf(Boolean leaf) {
        isLeaf = leaf;
    }

    public Boolean getKeepAlive() {
        return keepAlive;
    }

    public void setKeepAlive(Boolean keepAlive) {
        this.keepAlive = keepAlive;
    }

    public Boolean getHidden() {
        return hidden;
    }

    public void setHidden(Boolean hidden) {
        this.hidden = hidden;
    }

    public Boolean getHideTab() {
        return hideTab;
    }

    public void setHideTab(Boolean hideTab) {
        this.hideTab = hideTab;
    }

    public String getRedirect() {
        return redirect;
    }

    public void setRedirect(String redirect) {
        this.redirect = redirect;
    }
}
