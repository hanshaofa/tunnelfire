package com.lkt.tunnelFire.web.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class MenuTreeVO {



        /**
         * 主键
         */
        @ApiModelProperty("主键")
        private Integer id;

        /**
         * 父级菜单id
         */
        @ApiModelProperty("父级菜单id")
        private Integer parentId;

        /**
         * 菜单名称
         */
        @ApiModelProperty("菜单名称")
        private String name;

        /**
         * 路径
         */
        @ApiModelProperty("路径")
        private String path;

        /**
         * 组件
         */
        @ApiModelProperty("组件")
        private String component;

        /**
         * 组件名称
         */
        @ApiModelProperty("组件名称")
        private String componentName;

        /**
         * 菜单类型
         */
        @ApiModelProperty("菜单类型")
        private String type;

        /**
         * 菜单权限编码
         */
        @ApiModelProperty("菜单权限编码")
        private String perms;

        /**
         * 权限策略1显示2禁用
         */
        @ApiModelProperty("权限策略1显示2禁用")
        private String permsType;

        /**
         * 菜单排序
         */
        @ApiModelProperty("菜单排序")
        private Integer sortNo;

        /**
         * 总是展示
         */
        @ApiModelProperty("总是展示")
        private Boolean alwaysShow;

        /**
         * 图片
         */
        @ApiModelProperty("图片")
        private String icon;

        /**
         * 是否路由菜单
         */
        @ApiModelProperty("是否路由菜单")
        private Boolean route;

        /**
         * 是否叶子节点
         */
        @ApiModelProperty("是否叶子节点")
        private Boolean isLeaf;

        /**
         * 是否缓存该页面
         */
        @ApiModelProperty("是否缓存该页面")
        private Boolean keepAlive;

        /**
         * 是否隐藏路由
         */
        @ApiModelProperty("是否隐藏路由")
        private Boolean hidden;

        /**
         * 是否隐藏tab
         */
        @ApiModelProperty("是否隐藏tab")
        private Boolean hideTab;
        
        @ApiModelProperty("默认跳转地址 200")
        private  String redirect;
        /**
         * 描述
         */
        @ApiModelProperty("描述")
        private String description;

        /**
         * 创建人
         */
        @ApiModelProperty("创建人")
        private Integer createBy;

        /**
         * 创建时间
         */
        @ApiModelProperty("创建时间")
        private Long createTime;

        /**
         * 更新人
         */
        @ApiModelProperty("更新人")
        private Integer updateBy;

        /**
         * 更新时间
         */
        @ApiModelProperty("更新时间")
        private Long updateTime;
        /**
         * 授权标识
         */
        @ApiModelProperty("授权标识")
        private String grand;

        /**
         * 状态 1有效 0无效
         */
        @ApiModelProperty("授权状态 1有效 0无效")
        private  String status;
        /**
         * id
         */
        @ApiModelProperty("value 主键")
        private Integer value;
        /**
         * id
         */
        @ApiModelProperty("key 主键")
        private Integer key;
        /**
         * title
         */
        @ApiModelProperty("title name")
        private String title;

        @ApiModelProperty("孩子节点")
        private List<MenuTreeVO> children;

}
