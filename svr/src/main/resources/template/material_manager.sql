/*
Navicat MySQL Data Transfer

Source Server         : 192.168.110.110
Source Server Version : 80029
Source Host           : 192.168.110.110:3306
Source Database       : material_manager

Target Server Type    : MYSQL
Target Server Version : 80029
File Encoding         : 65001

Date: 2023-09-28 14:56:25
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for assets_scrap
-- ----------------------------
DROP TABLE IF EXISTS `assets_scrap`;
CREATE TABLE `assets_scrap` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code` varchar(20) DEFAULT NULL COMMENT '编号',
  `assets_id` int DEFAULT NULL COMMENT '资产id',
  `scrap_time` bigint NOT NULL COMMENT '报废的时间',
  `scrap_num` int NOT NULL COMMENT '报废数量',
  `scrap_user` int NOT NULL COMMENT '报废人员',
  `audit_user` int DEFAULT NULL COMMENT '审核人员',
  `audit_res` tinyint(1) DEFAULT NULL COMMENT '审核结果 1同意2不同意',
  `audit_time` bigint DEFAULT NULL COMMENT '审核时间',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '入库时间',
  `update_by` int DEFAULT NULL COMMENT '修改人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='固定资产报废记录表';

-- ----------------------------
-- Records of assets_scrap
-- ----------------------------

-- ----------------------------
-- Table structure for business_warning_ref
-- ----------------------------
DROP TABLE IF EXISTS `business_warning_ref`;
CREATE TABLE `business_warning_ref` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `business_id` int NOT NULL COMMENT '业务主键id',
  `business_type` varchar(20) NOT NULL COMMENT '业务类型（调拨、借用）',
  `sys_warn_id` int NOT NULL COMMENT '告警消息主键',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of business_warning_ref
-- ----------------------------

-- ----------------------------
-- Table structure for fixed_assets
-- ----------------------------
DROP TABLE IF EXISTS `fixed_assets`;
CREATE TABLE `fixed_assets` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(500) DEFAULT NULL COMMENT '资产名称',
  `code` varchar(30) DEFAULT NULL COMMENT '资产编号',
  `specification` varchar(50) DEFAULT NULL COMMENT '规格',
  `num` int DEFAULT NULL COMMENT '数量',
  `value` double(10,2) DEFAULT NULL COMMENT '价值',
  `supplier_id` int DEFAULT NULL COMMENT '供应商',
  `pic` varchar(100) DEFAULT NULL COMMENT '图片',
  `other_file` tinytext COMMENT '其他附件str格式',
  `regis_time` bigint NOT NULL COMMENT '登记时间',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '资产状态1正常2报废',
  `remark` varchar(100) DEFAULT NULL COMMENT '备注',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除0未删1已删',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '入库时间',
  `update_by` int DEFAULT NULL COMMENT '修改人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='固定资产信息表';

-- ----------------------------
-- Records of fixed_assets
-- ----------------------------

-- ----------------------------
-- Table structure for ip_config_info
-- ----------------------------
DROP TABLE IF EXISTS `ip_config_info`;
CREATE TABLE `ip_config_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `ip` varchar(20) NOT NULL COMMENT 'ip',
  `type` int NOT NULL COMMENT '类型白名单1黑名单2',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='ip配置表';

-- ----------------------------
-- Records of ip_config_info
-- ----------------------------

-- ----------------------------
-- Table structure for spare_allot
-- ----------------------------
DROP TABLE IF EXISTS `spare_allot`;
CREATE TABLE `spare_allot` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `allot_no` varchar(50) DEFAULT NULL COMMENT '调拨编号',
  `out_org` int DEFAULT NULL COMMENT '调出机构id',
  `in_org` int DEFAULT NULL COMMENT '调入机构id',
  `status` int DEFAULT NULL COMMENT '调拨状态 1调拨中2已完成3已取消',
  `allot_time` bigint DEFAULT NULL COMMENT '调拨日期',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `out_stock` int DEFAULT NULL COMMENT '调出仓库',
  `in_stock` int DEFAULT NULL COMMENT '调入仓库',
  `type` int DEFAULT NULL COMMENT '调拨类型',
  `user` int DEFAULT NULL COMMENT '经办人',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `year` int DEFAULT NULL,
  `month` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='备件调拨业务表';

-- ----------------------------
-- Records of spare_allot
-- ----------------------------

-- ----------------------------
-- Table structure for spare_allot_check
-- ----------------------------
DROP TABLE IF EXISTS `spare_allot_check`;
CREATE TABLE `spare_allot_check` (
  `id` int NOT NULL AUTO_INCREMENT,
  `allot_id` int DEFAULT NULL COMMENT '记录id',
  `conclusion` int DEFAULT NULL COMMENT '审核结论',
  `opinion` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '审核意见',
  `remark` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '审核备注',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `sign` varchar(2000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '电子签名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_allot_check
-- ----------------------------

-- ----------------------------
-- Table structure for spare_allot_ref
-- ----------------------------
DROP TABLE IF EXISTS `spare_allot_ref`;
CREATE TABLE `spare_allot_ref` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `allot_id` int NOT NULL COMMENT '调拨业务id',
  `spare_id` int NOT NULL COMMENT '备件id',
  `status` int DEFAULT NULL COMMENT '调拨前库存状态',
  `amount` int DEFAULT NULL COMMENT '物品数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='备件调拨关联表';

-- ----------------------------
-- Records of spare_allot_ref
-- ----------------------------

-- ----------------------------
-- Table structure for spare_base_info
-- ----------------------------
DROP TABLE IF EXISTS `spare_base_info`;
CREATE TABLE `spare_base_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '物料名称',
  `type` int DEFAULT NULL COMMENT '类型',
  `model_no` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '型号',
  `pic` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '供应商',
  `vendor` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '物料名称',
  `manufacturer` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '生产厂商',
  `unit` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '计量单位',
  `brand` varchar(200) DEFAULT NULL,
  `min` int DEFAULT NULL COMMENT '最小库存量',
  `max` int DEFAULT NULL COMMENT '最大库存量',
  `quality_period` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of spare_base_info
-- ----------------------------

-- ----------------------------
-- Table structure for spare_biz_check
-- ----------------------------
DROP TABLE IF EXISTS `spare_biz_check`;
CREATE TABLE `spare_biz_check` (
  `id` int NOT NULL AUTO_INCREMENT,
  `biz_id` int DEFAULT NULL COMMENT '记录id',
  `conclusion` int DEFAULT NULL COMMENT '审核结论',
  `opinion` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '审核意见',
  `remark` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '审核备注',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `sign` varchar(2000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '电子签名',
  `type` int DEFAULT '0' COMMENT '0 报损审核 1 盘点审核',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_biz_check
-- ----------------------------

-- ----------------------------
-- Table structure for spare_borrow
-- ----------------------------
DROP TABLE IF EXISTS `spare_borrow`;
CREATE TABLE `spare_borrow` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `borrow_no` varchar(50) DEFAULT NULL COMMENT '借用编号',
  `lend_out_org_id` int NOT NULL COMMENT '借出机构id',
  `borrow_in_org_id` int NOT NULL COMMENT '借入机构id',
  `borrow_apply_status` varchar(2) NOT NULL COMMENT '申请状态 1待审批、2同意、3拒绝',
  `borrow_status` varchar(2) NOT NULL COMMENT '借出状态 1待处理、2借用中、3已归还',
  `borrow_date` bigint NOT NULL COMMENT '借用日期',
  `restored_date` bigint DEFAULT NULL COMMENT '真实归还日期',
  `return_date` bigint DEFAULT NULL COMMENT '预计归还日期',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `out_stock_id` int DEFAULT NULL COMMENT '借出仓库id',
  `in_stock_id` int DEFAULT NULL COMMENT '借入仓库id',
  `user_name` varchar(20) DEFAULT NULL COMMENT '经办人',
  `remark` varchar(50) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='备件借用业务表';

-- ----------------------------
-- Records of spare_borrow
-- ----------------------------

-- ----------------------------
-- Table structure for spare_borrow_ref
-- ----------------------------
DROP TABLE IF EXISTS `spare_borrow_ref`;
CREATE TABLE `spare_borrow_ref` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `borrow_id` int NOT NULL COMMENT '借用业务id',
  `spare_id` int NOT NULL COMMENT '备件id',
  `pre_status` varchar(10) NOT NULL DEFAULT '1' COMMENT '借用时状态',
  `borrow_status` varchar(10) NOT NULL DEFAULT '2' COMMENT '借用状态 2借用中3已归还',
  `spare_restored_date` bigint DEFAULT NULL COMMENT '备件归还日期',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='备件借用关联表';

-- ----------------------------
-- Records of spare_borrow_ref
-- ----------------------------

-- ----------------------------
-- Table structure for spare_class
-- ----------------------------
DROP TABLE IF EXISTS `spare_class`;
CREATE TABLE `spare_class` (
  `id` int NOT NULL AUTO_INCREMENT,
  `parent` int DEFAULT NULL,
  `name` varchar(500) DEFAULT NULL,
  `level` int DEFAULT NULL,
  `code` varchar(2000) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_class
-- ----------------------------

-- ----------------------------
-- Table structure for spare_device_info
-- ----------------------------
DROP TABLE IF EXISTS `spare_device_info`;
CREATE TABLE `spare_device_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '物料名称',
  `type` int DEFAULT NULL,
  `model_no` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '型号',
  `pic` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '供应商',
  `vendor` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '物料名称',
  `manufacturer` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '生产厂商',
  `unit` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用情况',
  `remark` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  `source` varchar(50) DEFAULT NULL,
  `brand` varchar(200) DEFAULT NULL,
  `serial_no` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '序列号',
  `status` int DEFAULT NULL,
  `inventory_status` int DEFAULT NULL,
  `produce_time` bigint DEFAULT NULL COMMENT '出厂日期',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '入库时间',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `org` int DEFAULT NULL,
  `quality_period` int DEFAULT NULL,
  `price` double(10,2) DEFAULT NULL,
  `amount` int DEFAULT NULL,
  `usage_inf` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '使用情况',
  `stock_id` int DEFAULT NULL,
  `racks_id` int DEFAULT NULL,
  `location_id` int DEFAULT NULL,
  `normal` int DEFAULT NULL,
  `expire` int DEFAULT NULL,
  `damage` int DEFAULT NULL,
  `loss` int DEFAULT NULL,
  `enter_time` bigint DEFAULT NULL,
  `provider` varchar(200) DEFAULT NULL,
  `receiver` varchar(200) DEFAULT NULL,
  `recovery` int DEFAULT NULL,
  `base_id` int DEFAULT NULL,
  `sn` varchar(2000) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='物品-信息';

-- ----------------------------
-- Records of spare_device_info
-- ----------------------------

-- ----------------------------
-- Table structure for spare_event_record
-- ----------------------------
DROP TABLE IF EXISTS `spare_event_record`;
CREATE TABLE `spare_event_record` (
  `id` int NOT NULL,
  `base_id` int DEFAULT NULL,
  `type` int DEFAULT NULL,
  `event_time` bigint DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_by` int DEFAULT NULL,
  `create_time` bigint DEFAULT NULL,
  `normal` int DEFAULT NULL,
  `expire` int DEFAULT NULL,
  `damage` int DEFAULT NULL,
  `loss` int DEFAULT NULL,
  `pre_normal` int DEFAULT NULL,
  `pre_expire` int DEFAULT NULL,
  `pre_damage` int DEFAULT NULL,
  `pre_loss` int DEFAULT NULL,
  `stock_id` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_event_record
-- ----------------------------

-- ----------------------------
-- Table structure for spare_inventory
-- ----------------------------
DROP TABLE IF EXISTS `spare_inventory`;
CREATE TABLE `spare_inventory` (
  `id` int NOT NULL AUTO_INCREMENT,
  `base_id` int DEFAULT NULL,
  `normal` int DEFAULT NULL,
  `in_amount` int DEFAULT NULL,
  `out_amount` int DEFAULT NULL,
  `expire` int DEFAULT NULL,
  `damage` int DEFAULT NULL,
  `loss` int DEFAULT NULL,
  `create_time` bigint DEFAULT NULL,
  `stock_id` int DEFAULT NULL,
  `year_amount` int DEFAULT NULL,
  `month_amount` int DEFAULT NULL,
  `quarter_amount` int DEFAULT NULL,
  `week_amount` int DEFAULT NULL,
  `wastage_amount` int DEFAULT NULL,
  `time` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_inventory
-- ----------------------------

-- ----------------------------
-- Table structure for spare_loss
-- ----------------------------
DROP TABLE IF EXISTS `spare_loss`;
CREATE TABLE `spare_loss` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(500) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '名称',
  `time` bigint DEFAULT NULL COMMENT '报损时间',
  `user` int DEFAULT NULL COMMENT '处理人',
  `status` int DEFAULT NULL COMMENT '0 待审核 1审核通过 2 审核不通过 3待处理 4 处理完成',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `pic` tinytext CHARACTER SET utf16 COLLATE utf16_general_ci COMMENT '图片',
  `sign` tinytext CHARACTER SET utf16 COLLATE utf16_general_ci COMMENT '签名',
  `process_type` int DEFAULT NULL COMMENT '处理方式 1、销毁 2、退货 3、报废等',
  `process_user` int DEFAULT NULL COMMENT '处理用户',
  `process_time` bigint DEFAULT NULL COMMENT '处理时间',
  `remark` varchar(255) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '备注',
  `type` int DEFAULT NULL COMMENT '1、过期 2、破损 3、丢失',
  `org` int DEFAULT NULL,
  `amount` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_loss
-- ----------------------------

-- ----------------------------
-- Table structure for spare_loss_ref
-- ----------------------------
DROP TABLE IF EXISTS `spare_loss_ref`;
CREATE TABLE `spare_loss_ref` (
  `id` int NOT NULL AUTO_INCREMENT,
  `spare_id` int DEFAULT NULL COMMENT '物品id',
  `type` int DEFAULT NULL COMMENT '1、过期 2、破损 3、丢失',
  `amount` int DEFAULT NULL,
  `pic` tinytext CHARACTER SET utf16 COLLATE utf16_general_ci,
  `loss_id` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_loss_ref
-- ----------------------------

-- ----------------------------
-- Table structure for spare_storage_check
-- ----------------------------
DROP TABLE IF EXISTS `spare_storage_check`;
CREATE TABLE `spare_storage_check` (
  `id` int NOT NULL AUTO_INCREMENT,
  `storage_id` int DEFAULT NULL COMMENT '记录id',
  `conclusion` int DEFAULT NULL COMMENT '审核结论',
  `opinion` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '审核意见',
  `remark` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '审核备注',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `sign` varchar(2000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '电子签名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_storage_check
-- ----------------------------

-- ----------------------------
-- Table structure for spare_storage_config
-- ----------------------------
DROP TABLE IF EXISTS `spare_storage_config`;
CREATE TABLE `spare_storage_config` (
  `id` int NOT NULL AUTO_INCREMENT,
  `stock_id` int DEFAULT NULL,
  `base_id` int DEFAULT NULL,
  `min` int DEFAULT NULL,
  `max` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_storage_config
-- ----------------------------

-- ----------------------------
-- Table structure for spare_storage_info
-- ----------------------------
DROP TABLE IF EXISTS `spare_storage_info`;
CREATE TABLE `spare_storage_info` (
  `id` int NOT NULL AUTO_INCREMENT,
  `spare_id` int DEFAULT NULL,
  `record_id` int DEFAULT NULL,
  `status` int DEFAULT NULL,
  `amount` int DEFAULT NULL,
  `price` double(10,2) DEFAULT NULL,
  `stock_id` int DEFAULT NULL,
  `racks_id` int DEFAULT NULL,
  `location_id` int DEFAULT NULL,
  `create_time` bigint DEFAULT NULL,
  `update_time` bigint DEFAULT NULL,
  `normal` int DEFAULT NULL,
  `expire` int DEFAULT NULL,
  `damage` int DEFAULT NULL,
  `loss` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_storage_info
-- ----------------------------

-- ----------------------------
-- Table structure for spare_storage_record
-- ----------------------------
DROP TABLE IF EXISTS `spare_storage_record`;
CREATE TABLE `spare_storage_record` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '入库编码',
  `location` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '放置/使用位置/厂所描述',
  `stock_id` int DEFAULT NULL COMMENT '仓库id',
  `racks_id` int DEFAULT NULL COMMENT '存放货架ID',
  `enter_time` bigint DEFAULT NULL COMMENT '入库日期',
  `out_time` bigint DEFAULT NULL COMMENT '出库日期',
  `racks_location_id` int DEFAULT NULL COMMENT '存放货位ID',
  `type` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类型:1入库 2 出库',
  `use_unit` int DEFAULT NULL COMMENT '领用单位',
  `use_unit_name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '领用名称',
  `use_user` int DEFAULT NULL COMMENT '领用人',
  `use_user_name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '领用人名称',
  `user_name` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '处理用户',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `status` int DEFAULT NULL,
  `name` varchar(2000) DEFAULT NULL,
  `remark` varchar(2000) DEFAULT NULL,
  `org` int DEFAULT NULL,
  `provider` varchar(200) DEFAULT NULL,
  `receiver` varchar(200) DEFAULT NULL,
  `spare_count` int DEFAULT NULL,
  `recycled` int DEFAULT NULL,
  `recycled_time` bigint DEFAULT NULL,
  `sign` varchar(2000) DEFAULT NULL,
  `attorney` varchar(2000) DEFAULT NULL,
  `user` int DEFAULT NULL,
  `associated` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='备品出/入库记录表';

-- ----------------------------
-- Records of spare_storage_record
-- ----------------------------

-- ----------------------------
-- Table structure for spare_storage_record_ref
-- ----------------------------
DROP TABLE IF EXISTS `spare_storage_record_ref`;
CREATE TABLE `spare_storage_record_ref` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `record_id` int DEFAULT NULL COMMENT '入库记录id',
  `spare_id` int DEFAULT NULL COMMENT '备品id',
  `code` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '入库编码',
  `location` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '放置/使用位置/厂所描述',
  `stock_id` int DEFAULT NULL COMMENT '仓库id',
  `racks_id` int DEFAULT NULL COMMENT '存放货架ID',
  `racks_location_id` int DEFAULT NULL COMMENT '存放货位ID',
  `type` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类型:1入库 2 出库',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `status` int DEFAULT NULL,
  `amount` int DEFAULT NULL,
  `normal` int DEFAULT NULL,
  `expire` int DEFAULT NULL,
  `damage` int DEFAULT NULL,
  `loss` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='出入库记录备品关联表';

-- ----------------------------
-- Records of spare_storage_record_ref
-- ----------------------------

-- ----------------------------
-- Table structure for spare_storage_warning
-- ----------------------------
DROP TABLE IF EXISTS `spare_storage_warning`;
CREATE TABLE `spare_storage_warning` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `unit_id` int DEFAULT NULL COMMENT '备件单元',
  `spare_mode` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '规格型号',
  `spare_type` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备件类别',
  `spare_name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL,
  `key_specification` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '关键指标参数',
  `normal` int DEFAULT NULL COMMENT '正常数量',
  `abnormal` int DEFAULT NULL COMMENT '异常数量',
  `min_quantity` int DEFAULT NULL COMMENT '最低安全数量',
  `max_quantity` int DEFAULT NULL COMMENT '最高安全数量',
  `status` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '预警状态',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='备品-库存预警';

-- ----------------------------
-- Records of spare_storage_warning
-- ----------------------------

-- ----------------------------
-- Table structure for spare_wanings
-- ----------------------------
DROP TABLE IF EXISTS `spare_wanings`;
CREATE TABLE `spare_wanings` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` int DEFAULT NULL COMMENT '1 库存告警 2 物资过期告警 3 物资归还告警',
  `content` varchar(2000) DEFAULT NULL,
  `create_time` bigint DEFAULT NULL,
  `status` int DEFAULT NULL,
  `srock_id` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_wanings
-- ----------------------------

-- ----------------------------
-- Table structure for spare_warnings_config
-- ----------------------------
DROP TABLE IF EXISTS `spare_warnings_config`;
CREATE TABLE `spare_warnings_config` (
  `id` int NOT NULL,
  `value` int DEFAULT NULL,
  `type` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of spare_warnings_config
-- ----------------------------

-- ----------------------------
-- Table structure for special_class
-- ----------------------------
DROP TABLE IF EXISTS `special_class`;
CREATE TABLE `special_class` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注说明',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='特殊物资分类表';

-- ----------------------------
-- Records of special_class
-- ----------------------------

-- ----------------------------
-- Table structure for special_device_info
-- ----------------------------
DROP TABLE IF EXISTS `special_device_info`;
CREATE TABLE `special_device_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(500) DEFAULT NULL COMMENT '物料名称',
  `type` int DEFAULT NULL COMMENT '特殊物资分类',
  `model_no` varchar(100) DEFAULT NULL COMMENT '型号',
  `pic` varchar(2000) DEFAULT NULL COMMENT '供应商',
  `vendor` varchar(500) DEFAULT NULL COMMENT '物料名称',
  `manufacturer` varchar(500) DEFAULT NULL COMMENT '生产厂商',
  `unit` varchar(500) DEFAULT NULL COMMENT '通用情况',
  `remark` varchar(2000) DEFAULT NULL COMMENT '备注',
  `source` varchar(50) DEFAULT NULL,
  `brand` varchar(200) DEFAULT NULL,
  `serial_no` varchar(100) DEFAULT NULL COMMENT '序列号',
  `status` int DEFAULT NULL,
  `inventory_status` int DEFAULT NULL,
  `produce_time` bigint DEFAULT NULL COMMENT '出厂日期',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '入库时间',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `org` int DEFAULT NULL,
  `quality_period` int DEFAULT NULL,
  `price` double(10,2) DEFAULT NULL,
  `amount` int DEFAULT NULL,
  `usage_inf` varchar(2000) DEFAULT NULL COMMENT '使用情况',
  `stock_id` int DEFAULT NULL,
  `racks_id` int DEFAULT NULL,
  `location_id` int DEFAULT NULL,
  `normal` int DEFAULT NULL,
  `expire` int DEFAULT NULL,
  `damage` int DEFAULT NULL,
  `loss` int DEFAULT NULL,
  `enter_time` bigint DEFAULT NULL,
  `provider` varchar(200) DEFAULT NULL,
  `receiver` varchar(200) DEFAULT NULL,
  `recovery` int DEFAULT NULL,
  `alert_num` int DEFAULT NULL COMMENT '预警数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='特殊-物品-信息';

-- ----------------------------
-- Records of special_device_info
-- ----------------------------

-- ----------------------------
-- Table structure for special_stock_materials
-- ----------------------------
DROP TABLE IF EXISTS `special_stock_materials`;
CREATE TABLE `special_stock_materials` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `device_id` int NOT NULL COMMENT '物资id',
  `stock_id` int DEFAULT NULL COMMENT '仓库id',
  `num` int NOT NULL COMMENT '入库数量',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '入库时间',
  `update_by` int DEFAULT NULL COMMENT '修改人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='特殊物资在库表';

-- ----------------------------
-- Records of special_stock_materials
-- ----------------------------

-- ----------------------------
-- Table structure for special_storage_record
-- ----------------------------
DROP TABLE IF EXISTS `special_storage_record`;
CREATE TABLE `special_storage_record` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code` varchar(50) DEFAULT NULL COMMENT '入库编码',
  `location` varchar(500) DEFAULT NULL COMMENT '放置/使用位置/厂所描述',
  `stock_id` int DEFAULT NULL COMMENT '仓库id',
  `racks_id` int DEFAULT NULL COMMENT '存放货架ID',
  `enter_time` bigint DEFAULT NULL COMMENT '入库日期',
  `out_time` bigint DEFAULT NULL COMMENT '出库日期',
  `racks_location_id` int DEFAULT NULL COMMENT '存放货位ID',
  `type` varchar(20) DEFAULT NULL COMMENT '类型:1入库 2 出库',
  `use_unit` int DEFAULT NULL COMMENT '领用单位',
  `use_unit_name` varchar(90) DEFAULT NULL COMMENT '领用名称',
  `use_user` int DEFAULT NULL COMMENT '领用人',
  `use_user_name` varchar(90) DEFAULT NULL COMMENT '领用人名称',
  `operator1` varchar(50) DEFAULT NULL COMMENT '经办人1',
  `operator1_sign` varchar(250) DEFAULT NULL COMMENT '经办人1签名',
  `operator2` varchar(50) DEFAULT NULL COMMENT '经办人2',
  `operator2_sign` varchar(250) DEFAULT NULL COMMENT '经办人2签名',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `org` int DEFAULT NULL COMMENT '单位id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='特殊物资出/入库记录表';

-- ----------------------------
-- Records of special_storage_record
-- ----------------------------

-- ----------------------------
-- Table structure for special_storage_record_ref
-- ----------------------------
DROP TABLE IF EXISTS `special_storage_record_ref`;
CREATE TABLE `special_storage_record_ref` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `record_id` int DEFAULT NULL COMMENT '出/入库记录id',
  `device_id` int DEFAULT NULL COMMENT '备品id',
  `code` varchar(50) DEFAULT NULL COMMENT '入库编码',
  `location` varchar(500) DEFAULT NULL COMMENT '放置/使用位置/厂所描述',
  `stock_id` int DEFAULT NULL COMMENT '仓库id',
  `racks_id` int DEFAULT NULL COMMENT '存放货架ID',
  `racks_location_id` int DEFAULT NULL COMMENT '存放货位ID',
  `type` varchar(20) DEFAULT NULL COMMENT '类型:1入库 2 出库',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `amount` int DEFAULT NULL COMMENT '物品数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='特殊物资出入库记录备品关联表';

-- ----------------------------
-- Records of special_storage_record_ref
-- ----------------------------

-- ----------------------------
-- Table structure for stock_checks
-- ----------------------------
DROP TABLE IF EXISTS `stock_checks`;
CREATE TABLE `stock_checks` (
  `id` int NOT NULL AUTO_INCREMENT,
  `checks_name` varchar(2000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '盘点名称',
  `stock_id` int DEFAULT NULL COMMENT '仓库id',
  `check_users` int DEFAULT NULL COMMENT '盘点负责人（多人id逗号隔开）',
  `check_status` int DEFAULT NULL COMMENT '状态0未完成1已完成',
  `start_time` bigint DEFAULT NULL COMMENT '开始盘点时间',
  `end_time` bigint DEFAULT NULL COMMENT '结束盘点时间',
  `is_del` tinyint DEFAULT NULL COMMENT '是否删除标记0未删除1已删除',
  `remark` varchar(2000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '备注',
  `create_by` int DEFAULT NULL,
  `create_time` bigint DEFAULT NULL,
  `update_by` int DEFAULT NULL,
  `update_time` bigint DEFAULT NULL,
  `org` int DEFAULT NULL,
  `sign` varchar(5000) DEFAULT NULL,
  `reason` varchar(5000) DEFAULT NULL,
  `unregistered` int DEFAULT NULL,
  `fill_sign` tinytext CHARACTER SET utf16 COLLATE utf16_general_ci,
  `fill_doc` tinytext,
  `loss_sign` tinytext,
  `loss_doc` tinytext,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='库存盘点记录表';

-- ----------------------------
-- Records of stock_checks
-- ----------------------------

-- ----------------------------
-- Table structure for stock_checks_detail
-- ----------------------------
DROP TABLE IF EXISTS `stock_checks_detail`;
CREATE TABLE `stock_checks_detail` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `check_id` int NOT NULL COMMENT '仓库盘点id',
  `asset_name` varchar(35) NOT NULL COMMENT '资产名称',
  `asset_model` varchar(30) DEFAULT NULL COMMENT '资产型号',
  `expected_amount` int NOT NULL COMMENT '应盘数据',
  `actual_amount` int DEFAULT NULL COMMENT '实盘数两',
  `detail_status` varchar(1) NOT NULL DEFAULT '0' COMMENT '状态0未盘1已盘2盘盈3盘亏',
  `is_del` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除0未删1已删',
  `remark` varchar(50) DEFAULT NULL COMMENT '备注',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL,
  `update_by` int DEFAULT NULL,
  `update_time` bigint DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='仓库盘点明细表';

-- ----------------------------
-- Records of stock_checks_detail
-- ----------------------------

-- ----------------------------
-- Table structure for stock_checks_ref
-- ----------------------------
DROP TABLE IF EXISTS `stock_checks_ref`;
CREATE TABLE `stock_checks_ref` (
  `id` int NOT NULL AUTO_INCREMENT,
  `check_id` int DEFAULT NULL COMMENT '盘点单id',
  `spare_id` int DEFAULT NULL COMMENT '物料id',
  `type` int DEFAULT NULL COMMENT '类型',
  `amount` int DEFAULT NULL,
  `status` int DEFAULT NULL COMMENT '0 未处理 1 已处理',
  `process_type` int DEFAULT NULL COMMENT '1、正增加出库 2 审批文件上传',
  `racks_Id` int DEFAULT NULL,
  `location_id` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of stock_checks_ref
-- ----------------------------

-- ----------------------------
-- Table structure for stock_checks_should_ref
-- ----------------------------
DROP TABLE IF EXISTS `stock_checks_should_ref`;
CREATE TABLE `stock_checks_should_ref` (
  `id` int NOT NULL AUTO_INCREMENT,
  `check_id` int DEFAULT NULL COMMENT '盘点单id',
  `spare_id` int DEFAULT NULL COMMENT '物料id',
  `type` int DEFAULT NULL COMMENT '类型',
  `amount` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of stock_checks_should_ref
-- ----------------------------

-- ----------------------------
-- Table structure for stock_info
-- ----------------------------
DROP TABLE IF EXISTS `stock_info`;
CREATE TABLE `stock_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `area_id` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所属区域',
  `name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '库房名称',
  `code` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `type` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '库房类型',
  `owner_unit` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所属部门/单位',
  `stock_locations` int DEFAULT NULL COMMENT '货位数量',
  `stock_racks` int DEFAULT NULL COMMENT '货架数量',
  `area_map_pic` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '库房平面图',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '删除标记',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `org` int DEFAULT NULL,
  `status` int DEFAULT NULL,
  `address` varchar(50) DEFAULT NULL COMMENT '地址',
  `area` varchar(10) DEFAULT NULL COMMENT '面积（平方）',
  `mg_user_id` int DEFAULT NULL COMMENT '负责人id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='仓库信息表';

-- ----------------------------
-- Records of stock_info
-- ----------------------------

-- ----------------------------
-- Table structure for stock_racks_info
-- ----------------------------
DROP TABLE IF EXISTS `stock_racks_info`;
CREATE TABLE `stock_racks_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `stock_id` int DEFAULT NULL COMMENT '所属仓库',
  `capacity` int DEFAULT NULL COMMENT '容量',
  `code` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编号',
  `location` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '位置描述',
  `racks_model` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '货架型号',
  `layers` int DEFAULT NULL COMMENT '层数',
  `pos_per_layer` int DEFAULT NULL COMMENT '每层货位数',
  `x_axis` int DEFAULT NULL COMMENT '横坐标',
  `y_axis` int DEFAULT NULL COMMENT '纵坐标',
  `width` int DEFAULT NULL COMMENT '宽',
  `height` int DEFAULT NULL COMMENT '高',
  `square` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '货架面积',
  `is_del` varchar(1) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '删除标记',
  `status` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '状态:1 已用 2 未用 3 无法使用',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='仓库货架表';

-- ----------------------------
-- Records of stock_racks_info
-- ----------------------------

-- ----------------------------
-- Table structure for stock_racks_location
-- ----------------------------
DROP TABLE IF EXISTS `stock_racks_location`;
CREATE TABLE `stock_racks_location` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `racks_id` int DEFAULT NULL COMMENT '所属货架',
  `status` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '状态:1已用 2未用 3无法使用',
  `code` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `location` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '位置字典',
  `layer_no` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '层号',
  `layer_pos` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '层内位置',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '删除标记',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='仓库货架货位';

-- ----------------------------
-- Records of stock_racks_location
-- ----------------------------

-- ----------------------------
-- Table structure for supplier_info
-- ----------------------------
DROP TABLE IF EXISTS `supplier_info`;
CREATE TABLE `supplier_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '名称',
  `address` varchar(200) DEFAULT NULL COMMENT '地址',
  `phone_num` varchar(30) DEFAULT NULL COMMENT '联系电话',
  `contact_person` varchar(10) DEFAULT NULL COMMENT '联系人',
  `business_scope` varchar(200) DEFAULT NULL COMMENT '业务范围',
  `quality` varchar(200) DEFAULT NULL COMMENT '资质能力',
  `create_by` varchar(200) DEFAULT NULL COMMENT '考核情况',
  `credit_rate` varchar(200) DEFAULT NULL COMMENT '信用评级',
  `service_quality` varchar(200) DEFAULT NULL COMMENT '服务质量',
  `item_quality` varchar(200) DEFAULT NULL COMMENT '物品质量',
  `delivery_cycle` varchar(200) DEFAULT NULL COMMENT '交货周期',
  `AS_capability` varchar(200) DEFAULT NULL COMMENT '售后能力',
  `AS_time` varchar(200) DEFAULT NULL COMMENT '售后反馈时间',
  `supp_other1` varchar(200) DEFAULT NULL COMMENT '其他信息1',
  `supp_other2` varchar(200) DEFAULT NULL COMMENT '其他信息2',
  `supp_other3` varchar(200) DEFAULT NULL COMMENT '其他信息3',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='供应商信息表';

-- ----------------------------
-- Records of supplier_info
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `value` varchar(1000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '值',
  `type` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '档案类别',
  `path` varchar(1000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL,
  `remark` varchar(1000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  `category` int DEFAULT NULL COMMENT '1:纸制档案 2:电子档案',
  `appendix` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '附件地址',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES ('1', '编码生成', '1', '2', null, null, null, null, null, null, null, null, null);

-- ----------------------------
-- Table structure for sys_data_bak
-- ----------------------------
DROP TABLE IF EXISTS `sys_data_bak`;
CREATE TABLE `sys_data_bak` (
  `id` int NOT NULL AUTO_INCREMENT,
  `frequency` int DEFAULT NULL COMMENT '几天执行一次',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_data_bak
-- ----------------------------

-- ----------------------------
-- Table structure for sys_delivery
-- ----------------------------
DROP TABLE IF EXISTS `sys_delivery`;
CREATE TABLE `sys_delivery` (
  `id` int NOT NULL AUTO_INCREMENT,
  `code` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '单号',
  `sender` varchar(500) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '寄件人姓名',
  `send_tel` varchar(200) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '寄件人手机号码',
  `send_address` varchar(500) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '寄件人地址',
  `send_time` bigint DEFAULT NULL COMMENT '寄件时间',
  `receiver` varchar(500) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '收件人姓名',
  `receive_tel` varchar(200) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '件人手机号码',
  `receive_address` varchar(500) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '收件人地址',
  `sign_time` bigint DEFAULT NULL COMMENT '签收时间',
  `sign_status` varchar(600) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '签收状态',
  `remark` varchar(1000) CHARACTER SET utf16 COLLATE utf16_general_ci DEFAULT NULL COMMENT '备注信息',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `org` int DEFAULT NULL COMMENT '部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf16;

-- ----------------------------
-- Records of sys_delivery
-- ----------------------------

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典名称',
  `code` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `des` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `data_type` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT '0' COMMENT '字典数据类型',
  `status` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '状态',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `is_del` tinyint(1) DEFAULT '0' COMMENT '删除标志1 删除 0 未删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='系统字典表';

-- ----------------------------
-- Records of sys_dict
-- ----------------------------
INSERT INTO `sys_dict` VALUES ('1', '区域', 'AREA', '区域下拉，非级联树', '0', null, '1', '1652927452061', '1', '1652927452061', '0');
INSERT INTO `sys_dict` VALUES ('2', '来源', 'SOURCE', '装备来源', '0', null, '1', '1652927452061', '1', '1652927452061', '0');
INSERT INTO `sys_dict` VALUES ('3', '物资类别', 'SPARE_CATEGORY', '', '0', null, '1', '1652927452061', '1', '1652927452061', '0');
INSERT INTO `sys_dict` VALUES ('4', '日志类型', 'LOG_TYPE', '日志类型枚举', '0', null, '1', '1653102372504', '1', '1653102372504', '0');
INSERT INTO `sys_dict` VALUES ('7', '归属岗位', 'BELONGING_POSITION', '故障案例-归属岗位', '0', null, '1', '1653291707520', '1', '1653291707520', '0');
INSERT INTO `sys_dict` VALUES ('8', '库房类型', 'WAREHOUSE_TYPE', '', '0', null, '1', '1653466243558', '1', '1653466243558', '0');
INSERT INTO `sys_dict` VALUES ('9', '职位', 'POST', '人员职位码值', '0', null, '1', '1693895843075', '1', '1693895843075', '0');

-- ----------------------------
-- Table structure for sys_dict_item
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_item`;
CREATE TABLE `sys_dict_item` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dict_id` int DEFAULT NULL COMMENT '字典id',
  `text` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典文本',
  `value` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典项值',
  `des` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `sort` int DEFAULT NULL COMMENT '排序',
  `status` tinyint(1) DEFAULT NULL COMMENT '状态（1启用 0不启用）',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '删除标记',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='系统字典数据项';

-- ----------------------------
-- Records of sys_dict_item
-- ----------------------------
INSERT INTO `sys_dict_item` VALUES ('1', '3', '单点件', '1', '单点件', '1', '1', '0', '1', '1657524405498', '1', '1657524405498');
INSERT INTO `sys_dict_item` VALUES ('2', '3', '关键件', '2', '关键件', '2', '1', '0', '1', '1657524419501', '1', '1657524419501');
INSERT INTO `sys_dict_item` VALUES ('3', '3', '易损件', '3', '易损件', '3', '1', '0', '1', '1657524447101', '1', '1657524447101');
INSERT INTO `sys_dict_item` VALUES ('4', '9', '普通用户', '1', '普通用户', '1', '1', '0', '1', '1657524549637', '1', '1657524549637');
INSERT INTO `sys_dict_item` VALUES ('7', '9', '仓库管理员', '2', '仓库管理员', '2', '1', '0', '1', '1657595928892', '1', '1657595928892');
INSERT INTO `sys_dict_item` VALUES ('8', '9', '外务对接', '3', '外务对接', '1', '1', '0', '1', '1657595961152', '1', '1657595961152');
INSERT INTO `sys_dict_item` VALUES ('9', '7', '一般人员', '1', '一般人员', '1', '1', '0', '1', '1693895886773', '1', '1693895886773');
INSERT INTO `sys_dict_item` VALUES ('10', '7', '库管人员', '2', '库管人员', '2', '1', '0', '1', '1693895933462', '1', '1693895933462');
INSERT INTO `sys_dict_item` VALUES ('11', '8', '特殊物资库房', '2', '特殊物资库房', '2', '1', '0', '8', '1694159868744', '8', '1694159868744');
INSERT INTO `sys_dict_item` VALUES ('12', '8', '普通库房', '1', '普通库房', '1', '1', '0', '8', '1694159868744', '8', '1694159868744');

-- ----------------------------
-- Table structure for sys_dict_tree
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_tree`;
CREATE TABLE `sys_dict_tree` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `parent_id` int DEFAULT NULL COMMENT '父级id',
  `label` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `code` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `value` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '值',
  `des` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除 1 删除 0 正常',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_dict_tree
-- ----------------------------
INSERT INTO `sys_dict_tree` VALUES ('1', null, '区域', 'AREA', null, null, '0', '1', '1657529435403', '1', '1657529435403');

-- ----------------------------
-- Table structure for sys_file
-- ----------------------------
DROP TABLE IF EXISTS `sys_file`;
CREATE TABLE `sys_file` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '文件名称',
  `type` varchar(40) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '文件类型',
  `url` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '文件链接',
  `path` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '存储路径',
  `suffixes` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '文件后缀',
  `des` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `remark` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  `md5` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'md5值',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除 1 删除 0 正常',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_file
-- ----------------------------

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `module` int DEFAULT NULL COMMENT '日志类型 1、系统设置 2，装备管理 3，备品管理',
  `param` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '日志内容',
  `operate_type` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '操作类型',
  `user_id` int DEFAULT NULL COMMENT '操作用户id',
  `user_name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '操作用户',
  `ip` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'ip地址',
  `is_success` tinyint(1) DEFAULT NULL COMMENT '操作结果',
  `times` bigint DEFAULT NULL COMMENT '耗时',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='系统日志表';

-- ----------------------------
-- Records of sys_log
-- ----------------------------
INSERT INTO `sys_log` VALUES ('1', '0', '{\"account\":\"admin\",\"password\":\"123456\",\"code\":\"\",\"key\":1695883893412}', '用户登录', '1', 'administrator', '192.168.110.98', '1', '38', '0', '1', '1695883899425', '1', '1695883899425');
INSERT INTO `sys_log` VALUES ('2', '1', '{\"id\":\"\",\"code\":\"\",\"name\":\"仓库管理员\",\"des\":\"仓库管理员\"}', '新增角色', '1', 'administrator', '192.168.110.98', '1', '114', '0', '1', '1695883924662', '1', '1695883924662');
INSERT INTO `sys_log` VALUES ('3', '1', '{\"roleId\":2,\"permissionIds\":[330,424,425,426,63,87,49,329,368,369,370,371,372,373,374,375,376,337,377,378,379,380,381,295,248,284,285,286,328,364,365,294,324,325,326,327,366,367,67,287,250,252,253,258,259,436,308,317,320,384,385,386,387,340,200,205,271,272,273,274,275,276,277,278,279,280,281,282,283,414,304,321,332,333,388,389,390,391,392,335,393,394,336,395,396,338,341,404,405,406,407,408,409,342,363,339,410,411,343,344,397,398,399,400,401,345,402,403,346,347,412,352,413,354,348,349,415,416,417,350,418,351,355,356,357,358,359,360,361,419,420,421,422,423,362,6]}', '角色授权', '1', 'administrator', '192.168.110.98', '1', '12782', '0', '1', '1695884011187', '1', '1695884011187');
INSERT INTO `sys_log` VALUES ('4', '1', '{\"id\":\"\",\"code\":\"\",\"name\":\"普通用户\",\"des\":\"普通用户\"}', '新增角色', '1', 'administrator', '192.168.110.98', '1', '78', '0', '1', '1695884022521', '1', '1695884022521');
INSERT INTO `sys_log` VALUES ('5', '1', '{\"roleId\":3,\"permissionIds\":[304,321,370,375,379,248,324,259,385,391,394,396,399,406,413,352,279,274,349,415,416,417,348,350,418,351,356,357,358,359,360,361,419,420,421,422,423,355,329,49,337,295,294,287,67,308,333,332,335,336,344,343,341,338,346,271,200]}', '角色授权', '1', 'administrator', '192.168.110.98', '1', '5350', '0', '1', '1695884145565', '1', '1695884145565');

-- ----------------------------
-- Table structure for sys_message
-- ----------------------------
DROP TABLE IF EXISTS `sys_message`;
CREATE TABLE `sys_message` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `title` varchar(1000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '标题',
  `content` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '内容',
  `type` int DEFAULT NULL COMMENT '类别',
  `status` int DEFAULT NULL COMMENT '状态',
  `param` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '参数',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `org` int NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf16 COMMENT='系统信息表';

-- ----------------------------
-- Records of sys_message
-- ----------------------------

-- ----------------------------
-- Table structure for sys_org
-- ----------------------------
DROP TABLE IF EXISTS `sys_org`;
CREATE TABLE `sys_org` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `parent_id` int DEFAULT NULL COMMENT '父级机构',
  `name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构名称',
  `sort_no` int DEFAULT NULL COMMENT '顺序',
  `des` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `category` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '种类;机构类别 1总行 2城商行 3一级支行 4二级支行',
  `type` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类型;机构类型 1部门 2机构',
  `code` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构编号',
  `level` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构级别',
  `tel` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '联系电话',
  `fax` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '传真',
  `address` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '地址',
  `remark` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  `status` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '状态;状态（1启用，0不启用）',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除;删除状态（0，正常，1已删除）',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='系统机构表';

-- ----------------------------
-- Records of sys_org
-- ----------------------------
INSERT INTO `sys_org` VALUES ('1', null, 'system', null, null, null, null, '0000', '0', null, null, null, '系统机构', null, '0', '1', null, null, null);

-- ----------------------------
-- Table structure for sys_permission
-- ----------------------------
DROP TABLE IF EXISTS `sys_permission`;
CREATE TABLE `sys_permission` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `parent_id` int DEFAULT NULL COMMENT '父级菜单id',
  `name` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单名称',
  `path` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '路径',
  `component` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '组件',
  `component_name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '组件名称',
  `type` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单类型',
  `perms` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单权限编码',
  `perms_type` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '权限策略1显示2禁用',
  `sort_no` int DEFAULT NULL COMMENT '菜单排序',
  `always_show` tinyint(1) DEFAULT NULL COMMENT '总是展示',
  `icon` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '图片',
  `redirect` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '默认跳转地址',
  `is_route` tinyint(1) DEFAULT NULL COMMENT '是否路由菜单',
  `is_leaf` tinyint(1) DEFAULT NULL COMMENT '是否叶子节点',
  `keep_alive` tinyint(1) DEFAULT NULL COMMENT '是否缓存该页面',
  `hidden` tinyint(1) DEFAULT NULL COMMENT '是否隐藏路由',
  `hide_tab` tinyint(1) DEFAULT NULL COMMENT '是否隐藏tab',
  `description` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `grand` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '授权标识',
  `status` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '状态',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '删除标记',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=437 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='菜单权限管理';

-- ----------------------------
-- Records of sys_permission
-- ----------------------------
INSERT INTO `sys_permission` VALUES ('6', null, '系统管理', '/system', '/Index', null, '1', null, null, '11', '0', 'setting', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('7', '6', '用户管理', '/system/account', '/system/account/AccountList', null, '2', null, null, '3', '0', '', '', '0', '1', '0', '0', null, null, '', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('8', '6', '角色管理', '/system/role', '/system/role/RoleList', null, '2', null, null, '2', '0', '', null, '0', '0', '0', '0', null, null, '', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('9', '6', '部门管理', '/system/org', '/system/org/OrgList', null, '2', null, null, '1', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('10', '6', '菜单管理', '/system/menu', '/system/menu/MenuList', null, '2', null, null, '4', '0', '', '', '0', '0', '1', '0', null, null, '', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('11', '6', '数据字典', '/system/dictionary', '/system/dictionary/DictionaryList', null, '2', null, null, '5', '0', '', null, '0', '0', '0', '0', null, null, '', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('15', '10', '新增', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'menu:add', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('16', '10', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'menu:edit', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('17', '10', '增加下级', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'menu:addSub', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('18', '10', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'menu:details', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('19', '10', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'menu:del', '1', '0', '1', null, null, null);
INSERT INTO `sys_permission` VALUES ('20', '7', '新建用户', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'account:add', '1', '0', '1', '20220511100523', '4', '20220511100523');
INSERT INTO `sys_permission` VALUES ('21', '7', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'account:edit', '1', '0', '1', '20220511100538', '4', '20220511100538');
INSERT INTO `sys_permission` VALUES ('23', '7', '重置密码', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'account:reset', '1', '0', '1', '20220511100810', '4', '20220511100810');
INSERT INTO `sys_permission` VALUES ('24', '7', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'account:del', '1', '0', '1', '20220511100831', '4', '20220511100831');
INSERT INTO `sys_permission` VALUES ('27', '8', '新建角色', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'role:add', '1', '0', '1', '20220511101049', '4', '20220511101049');
INSERT INTO `sys_permission` VALUES ('28', '8', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'role:edit', '1', '0', '1', '20220511101107', '4', '20220511101107');
INSERT INTO `sys_permission` VALUES ('29', '8', '授权', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'role:auth', '1', '0', '1', '20220511101116', '4', '20220511101116');
INSERT INTO `sys_permission` VALUES ('30', '8', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'role:del', '1', '0', '1', '20220511101126', '4', '20220511101126');
INSERT INTO `sys_permission` VALUES ('31', '9', '新增机构', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'org:add', '1', '0', '1', '20220511101223', '4', '20220511101223');
INSERT INTO `sys_permission` VALUES ('32', '9', '增加下级', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'org:addSub', '1', '0', '1', '20220511101237', '4', '20220511101237');
INSERT INTO `sys_permission` VALUES ('33', '9', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'org:del', '1', '0', '1', '20220511101307', '4', '20220511101307');
INSERT INTO `sys_permission` VALUES ('34', '9', '修改', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'org:edit', '1', '0', '1', '20220511101334', '4', '20220511101334');
INSERT INTO `sys_permission` VALUES ('35', '11', '添加', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'dict:add', '1', '0', '1', '20220511101357', '4', '20220511101357');
INSERT INTO `sys_permission` VALUES ('36', '11', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'dict:edit', '1', '0', '1', '20220511101412', '4', '20220511101412');
INSERT INTO `sys_permission` VALUES ('37', '11', '字典配置', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'dict:item', '1', '0', '1', '20220511101425', '4', '20220511101425');
INSERT INTO `sys_permission` VALUES ('38', '11', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'dict:del', '1', '0', '1', '20220511101437', '4', '20220511101437');
INSERT INTO `sys_permission` VALUES ('49', null, '物料单管理', '/goodsListManage', '/Index', null, '1', null, null, '2', '0', 'qrcode', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '20220517005918', '4', '20220517005918');
INSERT INTO `sys_permission` VALUES ('51', '6', '分类字典', '/system/category', '/system/category/CategoryList', null, '2', null, null, '6', '0', '', null, '0', '0', '0', '0', null, null, '', '1', '0', '1', '20220517233116', '4', '20220517233116');
INSERT INTO `sys_permission` VALUES ('52', '51', '新增', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'category:add', '1', '0', '1', '20220517233306', '4', '20220517233306');
INSERT INTO `sys_permission` VALUES ('53', '51', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'category:edit', '1', '0', '1', '20220517233327', '4', '20220517233327');
INSERT INTO `sys_permission` VALUES ('54', '51', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'category:del', '1', '0', '1', '20220517233338', '4', '20220517233338');
INSERT INTO `sys_permission` VALUES ('55', '51', '增加下级', '', '', null, '3', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, 'category:addSub', '1', '0', '1', '20220517233353', '4', '20220517233353');
INSERT INTO `sys_permission` VALUES ('63', '6', '系统日志', '/system/log', '/system/log/LogList', null, '2', null, null, '9', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1653027779692', '4', '1653027779692');
INSERT INTO `sys_permission` VALUES ('67', null, '物料管理', '/spare', '/Index', null, '1', null, null, '3', '0', 'desktop', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1653282946795', '4', '1653282946795');
INSERT INTO `sys_permission` VALUES ('87', '63', '查看', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'log:details', '1', '0', '1', '1653980750647', '4', '1653980750647');
INSERT INTO `sys_permission` VALUES ('173', '6', '文件备份', '/system/backups', '/system/Backups', null, '2', null, null, '10', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1654839420589', '1', '1654839420589');
INSERT INTO `sys_permission` VALUES ('200', null, '库房管理', '/storeroom', '/Index', null, '1', null, null, '8', '0', 'fund', '', '0', '1', '0', '0', null, null, '', '1', '0', '1', '1656488333052', '1', '1656488333052');
INSERT INTO `sys_permission` VALUES ('205', '200', '库房统计', '/statistics/storageRoomStatistics', '/statistics/storageRoomStatistics', null, '2', null, null, null, '0', '', '', '0', '1', '0', '0', null, null, '', '1', '0', '1', '1656557478257', '1', '1656557478257');
INSERT INTO `sys_permission` VALUES ('248', '295', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warehouse:detail', '1', '0', '1', '1660700432899', '1', '1660700432899');
INSERT INTO `sys_permission` VALUES ('250', '287', '新增', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'material:add', '1', '0', '1', '1660701993368', '1', '1660701993368');
INSERT INTO `sys_permission` VALUES ('252', '287', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'material:edit', '1', '0', '1', '1660702049783', '1', '1660702049783');
INSERT INTO `sys_permission` VALUES ('253', '287', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'material:del', '1', '0', '1', '1660702069716', '1', '1660702069716');
INSERT INTO `sys_permission` VALUES ('258', '287', '打印', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'material:print', '1', '0', '1', '1660702252085', '1', '1660702252085');
INSERT INTO `sys_permission` VALUES ('259', '287', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'material:detail', '1', '0', '1', '1660702268908', '1', '1660702268908');
INSERT INTO `sys_permission` VALUES ('271', '200', '库房设置', '/storage/storage', '/storage/storage/StorageList', null, '2', null, null, '9', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1660715075460', '1', '1660715075460');
INSERT INTO `sys_permission` VALUES ('272', '271', '添加', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'storage:add', '1', '0', '1', '1660715112290', '1', '1660715112290');
INSERT INTO `sys_permission` VALUES ('273', '271', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'storage:edit', '1', '0', '1', '1660715129317', '1', '1660715129317');
INSERT INTO `sys_permission` VALUES ('274', '271', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'storage:detail', '1', '0', '1', '1660715145081', '1', '1660715145081');
INSERT INTO `sys_permission` VALUES ('275', '271', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'storage:del', '1', '0', '1', '1660715165507', '1', '1660715165507');
INSERT INTO `sys_permission` VALUES ('276', '271', '导出', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'storage:export', '1', '0', '1', '1660715195693', '1', '1660715195693');
INSERT INTO `sys_permission` VALUES ('277', '271', '新建货架', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'shelves:add', '1', '0', '1', '1660715213362', '1', '1660715213362');
INSERT INTO `sys_permission` VALUES ('278', '271', '编辑货架', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'shelves:edit', '1', '0', '1', '1660715233483', '1', '1660715233483');
INSERT INTO `sys_permission` VALUES ('279', '271', '货架详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'shelves:detail', '1', '0', '1', '1660715256744', '1', '1660715256744');
INSERT INTO `sys_permission` VALUES ('280', '271', '货架删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'shelves:del', '1', '0', '1', '1660715295846', '1', '1660715295846');
INSERT INTO `sys_permission` VALUES ('281', '271', '货位正常', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allocation:normal', '1', '0', '1', '1660715317158', '1', '1660715317158');
INSERT INTO `sys_permission` VALUES ('282', '271', '货位损坏', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allocation:damage', '1', '0', '1', '1660715339735', '1', '1660715339735');
INSERT INTO `sys_permission` VALUES ('283', '271', '货架导出', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'shelves:export', '1', '0', '1', '1660715375164', '1', '1660715375164');
INSERT INTO `sys_permission` VALUES ('284', '295', '新建', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warehouse:add', '1', '0', '1', '1660719261619', '1', '1660719261619');
INSERT INTO `sys_permission` VALUES ('285', '295', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warehouse:edit', '1', '0', '1', '1660722655845', '1', '1660722655845');
INSERT INTO `sys_permission` VALUES ('286', '295', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warehouse:del', '1', '0', '1', '1660722687701', '1', '1660722687701');
INSERT INTO `sys_permission` VALUES ('287', '67', '物料清单', '/spare/material', '/material/MaterialList', null, '2', null, null, '1', '0', '', '', '0', '1', '0', '0', null, null, '', '1', '0', '1', '1660788175301', '1', '1660788175301');
INSERT INTO `sys_permission` VALUES ('294', '49', '出库管理', '/collectManage', '/storage/collectIssue/CollectIssueList', null, '2', null, null, '2', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1660793449311', '1', '1660793449311');
INSERT INTO `sys_permission` VALUES ('295', '49', '入库管理', '/warehousingManage', '/storage/warehousing/WarehousingList', null, '2', null, null, '1', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1660793539448', '1', '1660793539448');
INSERT INTO `sys_permission` VALUES ('304', null, '首页', '/home', '/Home', null, '1', null, null, '1', '0', 'home', '', '1', null, '0', '0', null, null, '', '1', '0', '1', '1660872050730', '1', '1660872050730');
INSERT INTO `sys_permission` VALUES ('308', '67', '调拨管理', '/spare/allocation', '/spare/allocation/allocationList', null, '2', null, null, '8', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1663551316490', '1', '1663551316490');
INSERT INTO `sys_permission` VALUES ('317', '308', '新建', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allot:add', '1', '0', '1', '1664363581463', '1', '1664363581463');
INSERT INTO `sys_permission` VALUES ('320', '308', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allot:del', '1', '0', '1', '1664445884887', '1', '1664445884887');
INSERT INTO `sys_permission` VALUES ('321', null, '首页（new）', '/newhome', '/Newhome', null, '1', null, null, '1', '0', 'bank', '', '0', null, '0', '1', null, null, '', '1', '0', '1', '1666340520818', '1', '1666340520818');
INSERT INTO `sys_permission` VALUES ('324', '294', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'collectIssue:detail', '1', '0', '1', '1691463939407', '1', '1691463939407');
INSERT INTO `sys_permission` VALUES ('325', '294', '新建', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'collectIssue:add', '1', '0', '1', '1691463973302', '1', '1691463973302');
INSERT INTO `sys_permission` VALUES ('326', '294', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'collectIssue:edit', '1', '0', '1', '1691463988716', '1', '1691463988716');
INSERT INTO `sys_permission` VALUES ('327', '294', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'collectIssue:del', '1', '0', '1', '1691464002947', '1', '1691464002947');
INSERT INTO `sys_permission` VALUES ('328', '295', '导出', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warehouse:export', '1', '0', '1', '1691476677142', '1', '1691476677142');
INSERT INTO `sys_permission` VALUES ('329', '49', '盘点管理', '/inventoryManage', '/inventoryManage/InventoryManageList', null, '2', null, null, null, '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1691720897230', '1', '1691720897230');
INSERT INTO `sys_permission` VALUES ('330', '6', '供应商管理', '/sys/supplier', '/system/supplier/supplierList', null, '2', null, null, '4', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1693535082690', '9', '1693535082690');
INSERT INTO `sys_permission` VALUES ('331', '6', '黑白名单管理', '/system/black', '/system/blacklist/blackList', null, '2', null, null, '4', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1693558334017', '9', '1693558334017');
INSERT INTO `sys_permission` VALUES ('332', null, '特殊物资管理', '/special', '/Index', null, '1', null, null, '4', '0', 'alert', '', '0', '1', '0', '0', null, null, '', '1', '0', '9', '1693815545915', '9', '1693815545915');
INSERT INTO `sys_permission` VALUES ('333', '332', '物资台账', '/special/typeManage/index', '/special/typeManage/index', null, '2', null, null, '1', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1693879566585', '9', '1693879566585');
INSERT INTO `sys_permission` VALUES ('335', '332', '入库管理', '/special/warehousing/index', '/special/warehousing/index', null, '2', null, null, '3', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1693879793299', '9', '1693879793299');
INSERT INTO `sys_permission` VALUES ('336', '332', '领用管理', '/special/useManage/index', '/special/useManage/index', null, '2', null, null, '4', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1693879831123', '9', '1693879831123');
INSERT INTO `sys_permission` VALUES ('337', '49', '回收入库', '/storage/warehousingRecovery', '/storage/warehousingRecovery/WarehousingList', null, '2', null, null, null, '0', '', '', '1', '0', '0', '0', null, null, '', '1', '0', '6', '1693977163984', '6', '1693977163984');
INSERT INTO `sys_permission` VALUES ('338', null, '报损管理', '/lossManage', '/Index', null, '1', null, null, '5', '0', 'thunderbolt', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1694589431738', '1', '1694589431738');
INSERT INTO `sys_permission` VALUES ('339', null, '库存管理', '/inventory/adjust', '/adjust/Inventory', null, '1', null, null, '6', '0', 'sliders', '', '1', '0', '0', '0', null, null, '', '1', '0', '6', '1694660356575', '6', '1694660356575');
INSERT INTO `sys_permission` VALUES ('340', '67', '调拨统计', '/spare/allotStatistic', '/spare/allotStatistic/index', null, '2', null, null, '9', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '9', '1694671722378', '9', '1694671722378');
INSERT INTO `sys_permission` VALUES ('341', '338', '报损登记', '/LossRegister', '/lossManage/LossRegister', null, '2', null, null, '1', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '1', '1694672237713', '1', '1694672237713');
INSERT INTO `sys_permission` VALUES ('342', '338', '报损查询', '/lossQuery', '/lossManage/LossQuery', null, '2', null, null, '2', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '1', '1694673089393', '1', '1694673089393');
INSERT INTO `sys_permission` VALUES ('343', null, '固定资产管理', '/fixed', '/Index', null, '1', null, null, '4', '0', 'lock', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1694675866608', '9', '1694675866608');
INSERT INTO `sys_permission` VALUES ('344', '343', '资产登记', '/fixed/registration', '/fixed/registration/index', null, '2', null, null, '1', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1694675964358', '9', '1694675964358');
INSERT INTO `sys_permission` VALUES ('345', '343', '资产报废', '/fixed/scrap', '/fixed/scrap/index', null, '2', null, null, '2', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1694676014999', '9', '1694676014999');
INSERT INTO `sys_permission` VALUES ('346', null, '预警管理', '/warning', '/Index', null, '1', null, null, '7', '0', 'bell', '', '0', '0', '0', '0', null, null, '', '1', '0', '6', '1694766086922', '6', '1694766086922');
INSERT INTO `sys_permission` VALUES ('347', '346', '预警设置', '/warning/setting', '/warning/WarningSetting', null, '2', null, null, '1', '0', '', '', '1', '0', '0', '0', null, null, '', '1', '0', '6', '1694766158861', '6', '1694766158861');
INSERT INTO `sys_permission` VALUES ('348', null, '数据统计', '/statistics', '/Index', null, '1', null, null, '9', '0', 'area-chart', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1695088420053', '9', '1695088420053');
INSERT INTO `sys_permission` VALUES ('349', '348', '库存统计', '/statistics/inventory', '/statistics/inventory/index', null, '2', null, null, '1', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1695088538464', '9', '1695088538464');
INSERT INTO `sys_permission` VALUES ('350', '348', '耗损统计', '/statistics/depletion', '/statistics/depletion/index', null, '2', null, null, '2', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1695088594915', '9', '1695088594915');
INSERT INTO `sys_permission` VALUES ('351', '348', '库存周转率', '/statistics/turnover', '/statistics/turnover/index', null, '2', null, null, '3', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '9', '1695088641622', '9', '1695088641622');
INSERT INTO `sys_permission` VALUES ('352', '346', '预警列表', '/message/notice', '/message/notice/NoticeList', null, '2', null, null, '2', '0', '', '', '1', '0', '0', '0', null, null, '', '1', '0', '6', '1695089430851', '6', '1695089430851');
INSERT INTO `sys_permission` VALUES ('354', '346', '预警统计', '/warning/statistics', '/warning/Statistics', null, '2', null, null, '3', '0', '', '', '1', null, '0', '0', null, null, '', '1', '0', '6', '1695091300270', '6', '1695091300270');
INSERT INTO `sys_permission` VALUES ('355', null, '数据查询', '/search', '/Index', null, '1', null, null, '10', '0', 'search', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1695187417930', '9', '1695187417930');
INSERT INTO `sys_permission` VALUES ('356', '355', '物资种类维度', '/search/type', '/search/type/index', null, '2', null, null, '1', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '9', '1695187510182', '9', '1695187510182');
INSERT INTO `sys_permission` VALUES ('357', '355', '时间维度', '/search/time', '/search/time/index', null, '2', null, null, '2', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '9', '1695187545970', '9', '1695187545970');
INSERT INTO `sys_permission` VALUES ('358', '355', '部门维度', '/search/department', '/search/department/index', null, '2', null, null, '3', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '9', '1695187641803', '9', '1695187641803');
INSERT INTO `sys_permission` VALUES ('359', '355', '仓库区域维度', '/search/warehouse', '/search/warehouse/index', null, '2', null, null, '4', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '9', '1695187699908', '9', '1695187699908');
INSERT INTO `sys_permission` VALUES ('360', '355', '物资属性维度', '/search/attribute', '/search/attribute/index', null, '2', null, null, '5', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '9', '1695187741592', '9', '1695187741592');
INSERT INTO `sys_permission` VALUES ('361', '355', '快递辅助分拣', '/search/sorting', '/search/sorting/index', null, '2', null, null, '6', '0', '', '', '0', '0', '0', '0', null, null, '', '1', '0', '9', '1695187797027', '9', '1695187797027');
INSERT INTO `sys_permission` VALUES ('362', null, '仓库数据可视化', '/screeen', '/Index', null, '1', null, null, '15', '0', 'pie-chart', 'http://192.168.110.189:8089/#/screen/overview', '0', null, '0', '0', null, null, '', '1', '0', '6', '1695187803210', '6', '1695187803210');
INSERT INTO `sys_permission` VALUES ('363', '338', '报损统计', '/LossStatistics', '/lossManage/LossStatistics', null, '2', null, null, '3', '0', '', '', '0', null, '0', '0', null, null, '', '1', '0', '1', '1695283148067', '1', '1695283148067');
INSERT INTO `sys_permission` VALUES ('364', '295', '物资验收入库', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warehouse:checkin', '1', '0', '1', '1695691426446', '1', '1695691426446');
INSERT INTO `sys_permission` VALUES ('365', '295', '审核', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warehouse:examine', '1', '0', '1', '1695691463784', '1', '1695691463784');
INSERT INTO `sys_permission` VALUES ('366', '294', '审核', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'collectIssue:examine', '1', '0', '1', '1695691541621', '1', '1695691541621');
INSERT INTO `sys_permission` VALUES ('367', '294', '确认出库', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'collectIssue:confirm', '1', '0', '1', '1695691556569', '1', '1695691556569');
INSERT INTO `sys_permission` VALUES ('368', '329', '新建', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:add', '1', '0', '1', '1695691605759', '1', '1695691605759');
INSERT INTO `sys_permission` VALUES ('369', '329', '开始盘点', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:start', '1', '0', '1', '1695691620760', '1', '1695691620760');
INSERT INTO `sys_permission` VALUES ('370', '329', '应盘列表', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:list', '1', '0', '1', '1695691637729', '1', '1695691637729');
INSERT INTO `sys_permission` VALUES ('371', '329', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:edit', '1', '0', '1', '1695691650544', '1', '1695691650544');
INSERT INTO `sys_permission` VALUES ('372', '329', '处理盘点', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:deal', '1', '0', '1', '1695691663935', '1', '1695691663935');
INSERT INTO `sys_permission` VALUES ('373', '329', '审核', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:examine', '1', '0', '1', '1695691675815', '1', '1695691675815');
INSERT INTO `sys_permission` VALUES ('374', '329', '提交盘点结果', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:submit', '1', '0', '1', '1695691690807', '1', '1695691690807');
INSERT INTO `sys_permission` VALUES ('375', '329', '盘点报告', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:report', '1', '0', '1', '1695691704314', '1', '1695691704314');
INSERT INTO `sys_permission` VALUES ('376', '329', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventory:del', '1', '0', '1', '1695691724224', '1', '1695691724224');
INSERT INTO `sys_permission` VALUES ('377', '337', '回收入库', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'recovery:add', '1', '0', '1', '1695691754488', '1', '1695691754488');
INSERT INTO `sys_permission` VALUES ('378', '337', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'recovery:edit', '1', '0', '1', '1695691768748', '1', '1695691768748');
INSERT INTO `sys_permission` VALUES ('379', '337', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'recovery:detail', '1', '0', '1', '1695691785237', '1', '1695691785237');
INSERT INTO `sys_permission` VALUES ('380', '337', '审核', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'recovery:examine', '1', '0', null, '1695691805751', null, '1695691805751');
INSERT INTO `sys_permission` VALUES ('381', '337', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'recovery:del', '1', '0', '2', '1695691872976', '2', '1695691872976');
INSERT INTO `sys_permission` VALUES ('384', '308', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allot:edit', '1', '0', '1', '1695692333114', '1', '1695692333114');
INSERT INTO `sys_permission` VALUES ('385', '308', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allot:detail', '1', '0', '1', '1695692346992', '1', '1695692346992');
INSERT INTO `sys_permission` VALUES ('386', '308', '审核', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allot:examine', '1', '0', '1', '1695692359399', '1', '1695692359399');
INSERT INTO `sys_permission` VALUES ('387', '308', '执行', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'allot:execute', '1', '0', '1', '1695692374526', '1', '1695692374526');
INSERT INTO `sys_permission` VALUES ('388', '333', '新增分类', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'special:type', '1', '0', '1', '1695692420638', '1', '1695692420638');
INSERT INTO `sys_permission` VALUES ('389', '333', '新增', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'special:add', '1', '0', '1', '1695692468480', '1', '1695692468480');
INSERT INTO `sys_permission` VALUES ('390', '333', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'special:edit', '1', '0', '1', '1695692482181', '1', '1695692482181');
INSERT INTO `sys_permission` VALUES ('391', '333', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'special:detail', '1', '0', '1', '1695692498328', '1', '1695692498328');
INSERT INTO `sys_permission` VALUES ('392', '333', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'special:del', '1', '0', '1', '1695692512206', '1', '1695692512206');
INSERT INTO `sys_permission` VALUES ('393', '335', '新建', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'specialwarehouse:add', '1', '0', '1', '1695692556882', '1', '1695692556882');
INSERT INTO `sys_permission` VALUES ('394', '335', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'specialwarehouse:detail', '1', '0', '1', '1695692570666', '1', '1695692570666');
INSERT INTO `sys_permission` VALUES ('395', '336', '新建', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'specialuse:add', '1', '0', '1', '1695692593874', '1', '1695692593874');
INSERT INTO `sys_permission` VALUES ('396', '336', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'specialuse:detail', '1', '0', '1', '1695692608013', '1', '1695692608013');
INSERT INTO `sys_permission` VALUES ('397', '344', '资产登记', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'property:regis', '1', '0', '1', '1695692646540', '1', '1695692646540');
INSERT INTO `sys_permission` VALUES ('398', '344', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'property:edit', '1', '0', '1', '1695692662722', '1', '1695692662722');
INSERT INTO `sys_permission` VALUES ('399', '344', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'property:detail', '1', '0', '1', '1695692674849', '1', '1695692674849');
INSERT INTO `sys_permission` VALUES ('400', '344', '报废', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'property:scrap', '1', '0', '1', '1695692687230', '1', '1695692687230');
INSERT INTO `sys_permission` VALUES ('401', '344', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'property:del', '1', '0', '1', '1695692699819', '1', '1695692699819');
INSERT INTO `sys_permission` VALUES ('402', '345', '审核', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'scrap:examine', '1', '0', '1', '1695692736279', '1', '1695692736279');
INSERT INTO `sys_permission` VALUES ('403', '345', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'scrap:del', '1', '0', '1', '1695692751835', '1', '1695692751835');
INSERT INTO `sys_permission` VALUES ('404', '341', '报损登记', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'loss:add', '1', '0', '1', '1695692796255', '1', '1695692796255');
INSERT INTO `sys_permission` VALUES ('405', '341', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'loss:edit', '1', '0', '1', '1695692809206', '1', '1695692809206');
INSERT INTO `sys_permission` VALUES ('406', '341', '详情', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'loss:detail', '1', '0', '1', '1695692819383', '1', '1695692819383');
INSERT INTO `sys_permission` VALUES ('407', '341', '审核', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'loss:examine', '1', '0', '1', '1695692830246', '1', '1695692830246');
INSERT INTO `sys_permission` VALUES ('408', '341', '处理', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'loss:deal', '1', '0', '1', '1695692841800', '1', '1695692841800');
INSERT INTO `sys_permission` VALUES ('409', '341', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'loss:del', '1', '0', '1', '1695692855673', '1', '1695692855673');
INSERT INTO `sys_permission` VALUES ('410', '339', '库存盘点', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventorycount:examine', '1', '0', '1', '1695693014494', '1', '1695693014494');
INSERT INTO `sys_permission` VALUES ('411', '339', '库存调整', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'inventorycount:adjust', '1', '0', '1', '1695693034438', '1', '1695693034438');
INSERT INTO `sys_permission` VALUES ('412', '347', '预警设置', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warning:set', '1', '0', '1', '1695693107846', '1', '1695693107846');
INSERT INTO `sys_permission` VALUES ('413', '352', '查看', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'warning:look', '1', '0', '1', '1695693134328', '1', '1695693134328');
INSERT INTO `sys_permission` VALUES ('414', '271', '货架打印', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'shelves:print', '1', '0', '1', '1695693253640', '1', '1695693253640');
INSERT INTO `sys_permission` VALUES ('415', '349', '入库记录', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'statistics:in', '1', '0', '1', '1695693439949', '1', '1695693439949');
INSERT INTO `sys_permission` VALUES ('416', '349', '出库记录', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'statistics:out', '1', '0', '1', '1695693451614', '1', '1695693451614');
INSERT INTO `sys_permission` VALUES ('417', '349', '回收记录', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'statistics:re', '1', '0', '1', '1695693463070', '1', '1695693463070');
INSERT INTO `sys_permission` VALUES ('418', '350', '报损记录', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'depletion:record', '1', '0', '1', '1695693500644', '1', '1695693500644');
INSERT INTO `sys_permission` VALUES ('419', '361', '新建', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'delivery:add', '1', '0', '1', '1695693539696', '1', '1695693539696');
INSERT INTO `sys_permission` VALUES ('420', '361', '导入', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'delivery:import', '1', '0', '1', '1695693556441', '1', '1695693556441');
INSERT INTO `sys_permission` VALUES ('421', '361', '模板下载', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'delivery:download', '1', '0', '1', '1695693570670', '1', '1695693570670');
INSERT INTO `sys_permission` VALUES ('422', '361', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'delivery:edit', '1', '0', '1', '1695693585996', '1', '1695693585996');
INSERT INTO `sys_permission` VALUES ('423', '361', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'delivery:del', '1', '0', '1', '1695693600702', '1', '1695693600702');
INSERT INTO `sys_permission` VALUES ('424', '330', '新建供应商', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'supplier:add', '1', '0', '1', '1695693652564', '1', '1695693652564');
INSERT INTO `sys_permission` VALUES ('425', '330', '编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'supplier:edit', '1', '0', '1', '1695693669188', '1', '1695693669188');
INSERT INTO `sys_permission` VALUES ('426', '330', '删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'supplier:del', '1', '0', '1', '1695693684357', '1', '1695693684357');
INSERT INTO `sys_permission` VALUES ('427', '331', '新建黑名单', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'black:add', '1', '0', '1', '1695693720308', '1', '1695693720308');
INSERT INTO `sys_permission` VALUES ('428', '331', '黑名单编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'black:edit', '1', '0', '1', '1695693739056', '1', '1695693739056');
INSERT INTO `sys_permission` VALUES ('429', '331', '黑名单删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'black:del', '1', '0', '1', '1695693759828', '1', '1695693759828');
INSERT INTO `sys_permission` VALUES ('430', '331', '新建白名单', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'white:add', '1', '0', '1', '1695693781319', '1', '1695693781319');
INSERT INTO `sys_permission` VALUES ('431', '331', '白名单编辑', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'white:edit', '1', '0', '1', '1695693798302', '1', '1695693798302');
INSERT INTO `sys_permission` VALUES ('432', '331', '白名单删除', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'white:del', '1', '0', '1', '1695693825279', '1', '1695693825279');
INSERT INTO `sys_permission` VALUES ('433', '173', '设置', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'backup:set', '1', '0', '1', '1695693863196', '1', '1695693863196');
INSERT INTO `sys_permission` VALUES ('434', '173', '立即备份', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'backup:backup', '1', '0', '1', '1695693878526', '1', '1695693878526');
INSERT INTO `sys_permission` VALUES ('435', '173', '下载', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'backup:download', '1', '0', '1', '1695693893957', '1', '1695693893957');
INSERT INTO `sys_permission` VALUES ('436', '287', '新增类型', '', '', null, '3', null, null, null, '0', '', '', '0', null, '0', '0', null, null, 'material:type', '1', '0', '1', '1695695290385', '1', '1695695290385');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色名称',
  `code` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色代码',
  `des` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `manager` tinyint(1) DEFAULT '0',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='角色管理';

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES ('1', '超级管理员', 'admin', '超级管理员', '1', '0', '1', '1652927025292', '1', '1652927025292');
INSERT INTO `sys_role` VALUES ('2', '仓库管理员', '', '仓库管理员', '0', '0', '1', '1695883924556', '1', '1695883924556');
INSERT INTO `sys_role` VALUES ('3', '普通用户', '', '普通用户', '0', '0', '1', '1695884022446', '1', '1695884022446');

-- ----------------------------
-- Table structure for sys_role_permission
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_permission`;
CREATE TABLE `sys_role_permission` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `role_id` int NOT NULL COMMENT '角色Id',
  `permission_id` int NOT NULL COMMENT '权限id',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=524 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_role_permission
-- ----------------------------
INSERT INTO `sys_role_permission` VALUES ('1', '1', '6', '0', '1', '1655168765422', '1', '1655168765422');
INSERT INTO `sys_role_permission` VALUES ('2', '1', '7', '0', '1', '1655168765422', '1', '1655168765422');
INSERT INTO `sys_role_permission` VALUES ('3', '1', '20', '0', '1', '1655168765422', '1', '1655168765422');
INSERT INTO `sys_role_permission` VALUES ('4', '1', '21', '0', '1', '1655168765422', '1', '1655168765422');
INSERT INTO `sys_role_permission` VALUES ('5', '1', '23', '0', '1', '1655168765423', '1', '1655168765423');
INSERT INTO `sys_role_permission` VALUES ('6', '1', '24', '0', '1', '1655168765423', '1', '1655168765423');
INSERT INTO `sys_role_permission` VALUES ('7', '1', '8', '0', '1', '1655168765424', '1', '1655168765424');
INSERT INTO `sys_role_permission` VALUES ('8', '1', '27', '0', '1', '1655168765425', '1', '1655168765425');
INSERT INTO `sys_role_permission` VALUES ('9', '1', '28', '0', '1', '1655168765425', '1', '1655168765425');
INSERT INTO `sys_role_permission` VALUES ('10', '1', '29', '0', '1', '1655168765425', '1', '1655168765425');
INSERT INTO `sys_role_permission` VALUES ('11', '1', '30', '0', '1', '1655168765425', '1', '1655168765425');
INSERT INTO `sys_role_permission` VALUES ('12', '1', '9', '0', '1', '1655168765425', '1', '1655168765425');
INSERT INTO `sys_role_permission` VALUES ('13', '1', '31', '0', '1', '1655168765426', '1', '1655168765426');
INSERT INTO `sys_role_permission` VALUES ('14', '1', '32', '0', '1', '1655168765426', '1', '1655168765426');
INSERT INTO `sys_role_permission` VALUES ('15', '1', '33', '0', '1', '1655168765427', '1', '1655168765427');
INSERT INTO `sys_role_permission` VALUES ('16', '1', '34', '0', '1', '1655168765427', '1', '1655168765427');
INSERT INTO `sys_role_permission` VALUES ('17', '1', '10', '0', '1', '1655168765427', '1', '1655168765427');
INSERT INTO `sys_role_permission` VALUES ('18', '1', '15', '0', '1', '1655168765427', '1', '1655168765427');
INSERT INTO `sys_role_permission` VALUES ('19', '1', '16', '0', '1', '1655168765427', '1', '1655168765427');
INSERT INTO `sys_role_permission` VALUES ('20', '1', '17', '0', '1', '1655168765428', '1', '1655168765428');
INSERT INTO `sys_role_permission` VALUES ('21', '1', '18', '0', '1', '1655168765428', '1', '1655168765428');
INSERT INTO `sys_role_permission` VALUES ('22', '1', '19', '0', '1', '1655168765428', '1', '1655168765428');
INSERT INTO `sys_role_permission` VALUES ('23', '1', '11', '0', '1', '1655168765428', '1', '1655168765428');
INSERT INTO `sys_role_permission` VALUES ('24', '1', '35', '0', '1', '1655168765428', '1', '1655168765428');
INSERT INTO `sys_role_permission` VALUES ('25', '1', '36', '0', '1', '1655168765428', '1', '1655168765428');
INSERT INTO `sys_role_permission` VALUES ('26', '1', '37', '0', '1', '1655168765429', '1', '1655168765429');
INSERT INTO `sys_role_permission` VALUES ('27', '1', '38', '0', '1', '1655168765429', '1', '1655168765429');
INSERT INTO `sys_role_permission` VALUES ('28', '1', '49', '0', '1', '1655168765431', '1', '1655168765431');
INSERT INTO `sys_role_permission` VALUES ('29', '1', '51', '0', '1', '1655168765431', '1', '1655168765431');
INSERT INTO `sys_role_permission` VALUES ('30', '1', '52', '0', '1', '1655168765431', '1', '1655168765431');
INSERT INTO `sys_role_permission` VALUES ('31', '1', '53', '0', '1', '1655168765431', '1', '1655168765431');
INSERT INTO `sys_role_permission` VALUES ('32', '1', '54', '0', '1', '1655168765432', '1', '1655168765432');
INSERT INTO `sys_role_permission` VALUES ('33', '1', '55', '0', '1', '1655168765432', '1', '1655168765432');
INSERT INTO `sys_role_permission` VALUES ('34', '1', '63', '0', '1', '1655168765432', '1', '1655168765432');
INSERT INTO `sys_role_permission` VALUES ('35', '1', '67', '0', '1', '1655168765433', '1', '1655168765433');
INSERT INTO `sys_role_permission` VALUES ('36', '1', '6', '0', '1', '1655168765435', '1', '1655168765435');
INSERT INTO `sys_role_permission` VALUES ('37', '1', '7', '0', '1', '1655168765435', '1', '1655168765435');
INSERT INTO `sys_role_permission` VALUES ('38', '1', '20', '0', '1', '1655168765435', '1', '1655168765435');
INSERT INTO `sys_role_permission` VALUES ('39', '1', '21', '0', '1', '1655168765436', '1', '1655168765436');
INSERT INTO `sys_role_permission` VALUES ('40', '1', '23', '0', '1', '1655168765436', '1', '1655168765436');
INSERT INTO `sys_role_permission` VALUES ('41', '1', '24', '0', '1', '1655168765436', '1', '1655168765436');
INSERT INTO `sys_role_permission` VALUES ('42', '1', '8', '0', '1', '1655168765437', '1', '1655168765437');
INSERT INTO `sys_role_permission` VALUES ('43', '1', '27', '0', '1', '1655168765437', '1', '1655168765437');
INSERT INTO `sys_role_permission` VALUES ('44', '1', '28', '0', '1', '1655168765437', '1', '1655168765437');
INSERT INTO `sys_role_permission` VALUES ('45', '1', '29', '0', '1', '1655168765437', '1', '1655168765437');
INSERT INTO `sys_role_permission` VALUES ('46', '1', '30', '0', '1', '1655168765437', '1', '1655168765437');
INSERT INTO `sys_role_permission` VALUES ('47', '1', '9', '0', '1', '1655168765437', '1', '1655168765437');
INSERT INTO `sys_role_permission` VALUES ('48', '1', '31', '0', '1', '1655168765437', '1', '1655168765437');
INSERT INTO `sys_role_permission` VALUES ('49', '1', '32', '0', '1', '1655168765438', '1', '1655168765438');
INSERT INTO `sys_role_permission` VALUES ('50', '1', '33', '0', '1', '1655168765438', '1', '1655168765438');
INSERT INTO `sys_role_permission` VALUES ('51', '1', '34', '0', '1', '1655168765438', '1', '1655168765438');
INSERT INTO `sys_role_permission` VALUES ('52', '1', '10', '0', '1', '1655168765438', '1', '1655168765438');
INSERT INTO `sys_role_permission` VALUES ('53', '1', '15', '0', '1', '1655168765439', '1', '1655168765439');
INSERT INTO `sys_role_permission` VALUES ('54', '1', '16', '0', '1', '1655168765439', '1', '1655168765439');
INSERT INTO `sys_role_permission` VALUES ('55', '1', '17', '0', '1', '1655168765439', '1', '1655168765439');
INSERT INTO `sys_role_permission` VALUES ('56', '1', '18', '0', '1', '1655168765439', '1', '1655168765439');
INSERT INTO `sys_role_permission` VALUES ('57', '1', '19', '0', '1', '1655168765439', '1', '1655168765439');
INSERT INTO `sys_role_permission` VALUES ('58', '1', '11', '0', '1', '1655168765439', '1', '1655168765439');
INSERT INTO `sys_role_permission` VALUES ('59', '1', '35', '0', '1', '1655168765439', '1', '1655168765439');
INSERT INTO `sys_role_permission` VALUES ('60', '1', '36', '0', '1', '1655168765440', '1', '1655168765440');
INSERT INTO `sys_role_permission` VALUES ('61', '1', '37', '0', '1', '1655168765440', '1', '1655168765440');
INSERT INTO `sys_role_permission` VALUES ('62', '1', '38', '0', '1', '1655168765440', '1', '1655168765440');
INSERT INTO `sys_role_permission` VALUES ('63', '1', '49', '0', '1', '1655168765441', '1', '1655168765441');
INSERT INTO `sys_role_permission` VALUES ('64', '1', '51', '0', '1', '1655168765442', '1', '1655168765442');
INSERT INTO `sys_role_permission` VALUES ('65', '1', '52', '0', '1', '1655168765442', '1', '1655168765442');
INSERT INTO `sys_role_permission` VALUES ('66', '1', '53', '0', '1', '1655168765442', '1', '1655168765442');
INSERT INTO `sys_role_permission` VALUES ('67', '1', '54', '0', '1', '1655168765442', '1', '1655168765442');
INSERT INTO `sys_role_permission` VALUES ('68', '1', '55', '0', '1', '1655168765442', '1', '1655168765442');
INSERT INTO `sys_role_permission` VALUES ('69', '1', '63', '0', '1', '1655168765443', '1', '1655168765443');
INSERT INTO `sys_role_permission` VALUES ('70', '1', '67', '0', '1', '1655168765443', '1', '1655168765443');
INSERT INTO `sys_role_permission` VALUES ('71', '1', '6', '0', '1', '1655168765445', '1', '1655168765445');
INSERT INTO `sys_role_permission` VALUES ('72', '1', '7', '0', '1', '1655168765446', '1', '1655168765446');
INSERT INTO `sys_role_permission` VALUES ('73', '1', '20', '0', '1', '1655168765446', '1', '1655168765446');
INSERT INTO `sys_role_permission` VALUES ('74', '1', '21', '0', '1', '1655168765446', '1', '1655168765446');
INSERT INTO `sys_role_permission` VALUES ('75', '1', '23', '0', '1', '1655168765446', '1', '1655168765446');
INSERT INTO `sys_role_permission` VALUES ('76', '1', '24', '0', '1', '1655168765447', '1', '1655168765447');
INSERT INTO `sys_role_permission` VALUES ('77', '1', '8', '0', '1', '1655168765447', '1', '1655168765447');
INSERT INTO `sys_role_permission` VALUES ('78', '1', '27', '0', '1', '1655168765447', '1', '1655168765447');
INSERT INTO `sys_role_permission` VALUES ('79', '1', '28', '0', '1', '1655168765447', '1', '1655168765447');
INSERT INTO `sys_role_permission` VALUES ('80', '1', '29', '0', '1', '1655168765447', '1', '1655168765447');
INSERT INTO `sys_role_permission` VALUES ('81', '1', '30', '0', '1', '1655168765447', '1', '1655168765447');
INSERT INTO `sys_role_permission` VALUES ('82', '1', '9', '0', '1', '1655168765448', '1', '1655168765448');
INSERT INTO `sys_role_permission` VALUES ('83', '1', '31', '0', '1', '1655168765448', '1', '1655168765448');
INSERT INTO `sys_role_permission` VALUES ('84', '1', '32', '0', '1', '1655168765448', '1', '1655168765448');
INSERT INTO `sys_role_permission` VALUES ('85', '1', '33', '0', '1', '1655168765448', '1', '1655168765448');
INSERT INTO `sys_role_permission` VALUES ('86', '1', '34', '0', '1', '1655168765448', '1', '1655168765448');
INSERT INTO `sys_role_permission` VALUES ('87', '1', '10', '0', '1', '1655168765448', '1', '1655168765448');
INSERT INTO `sys_role_permission` VALUES ('88', '1', '15', '0', '1', '1655168765448', '1', '1655168765448');
INSERT INTO `sys_role_permission` VALUES ('89', '1', '16', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('90', '1', '17', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('91', '1', '18', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('92', '1', '19', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('93', '1', '11', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('94', '1', '35', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('95', '1', '36', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('96', '1', '37', '0', '1', '1655168765449', '1', '1655168765449');
INSERT INTO `sys_role_permission` VALUES ('97', '1', '38', '0', '1', '1655168765450', '1', '1655168765450');
INSERT INTO `sys_role_permission` VALUES ('98', '1', '49', '0', '1', '1655168765451', '1', '1655168765451');
INSERT INTO `sys_role_permission` VALUES ('99', '1', '51', '0', '1', '1655168765451', '1', '1655168765451');
INSERT INTO `sys_role_permission` VALUES ('100', '1', '52', '0', '1', '1655168765451', '1', '1655168765451');
INSERT INTO `sys_role_permission` VALUES ('101', '1', '53', '0', '1', '1655168765451', '1', '1655168765451');
INSERT INTO `sys_role_permission` VALUES ('102', '1', '54', '0', '1', '1655168765452', '1', '1655168765452');
INSERT INTO `sys_role_permission` VALUES ('103', '1', '55', '0', '1', '1655168765452', '1', '1655168765452');
INSERT INTO `sys_role_permission` VALUES ('104', '1', '63', '0', '1', '1655168765452', '1', '1655168765452');
INSERT INTO `sys_role_permission` VALUES ('105', '1', '67', '0', '1', '1655168765453', '1', '1655168765453');
INSERT INTO `sys_role_permission` VALUES ('106', '1', '6', '0', '1', '1655168765455', '1', '1655168765455');
INSERT INTO `sys_role_permission` VALUES ('107', '1', '7', '0', '1', '1655168765456', '1', '1655168765456');
INSERT INTO `sys_role_permission` VALUES ('108', '1', '20', '0', '1', '1655168765456', '1', '1655168765456');
INSERT INTO `sys_role_permission` VALUES ('109', '1', '21', '0', '1', '1655168765456', '1', '1655168765456');
INSERT INTO `sys_role_permission` VALUES ('110', '1', '23', '0', '1', '1655168765456', '1', '1655168765456');
INSERT INTO `sys_role_permission` VALUES ('111', '1', '24', '0', '1', '1655168765456', '1', '1655168765456');
INSERT INTO `sys_role_permission` VALUES ('112', '1', '8', '0', '1', '1655168765457', '1', '1655168765457');
INSERT INTO `sys_role_permission` VALUES ('113', '1', '27', '0', '1', '1655168765457', '1', '1655168765457');
INSERT INTO `sys_role_permission` VALUES ('114', '1', '28', '0', '1', '1655168765457', '1', '1655168765457');
INSERT INTO `sys_role_permission` VALUES ('115', '1', '29', '0', '1', '1655168765457', '1', '1655168765457');
INSERT INTO `sys_role_permission` VALUES ('116', '1', '30', '0', '1', '1655168765457', '1', '1655168765457');
INSERT INTO `sys_role_permission` VALUES ('117', '1', '9', '0', '1', '1655168765458', '1', '1655168765458');
INSERT INTO `sys_role_permission` VALUES ('118', '1', '31', '0', '1', '1655168765458', '1', '1655168765458');
INSERT INTO `sys_role_permission` VALUES ('119', '1', '32', '0', '1', '1655168765458', '1', '1655168765458');
INSERT INTO `sys_role_permission` VALUES ('120', '1', '33', '0', '1', '1655168765458', '1', '1655168765458');
INSERT INTO `sys_role_permission` VALUES ('121', '1', '34', '0', '1', '1655168765458', '1', '1655168765458');
INSERT INTO `sys_role_permission` VALUES ('122', '1', '10', '0', '1', '1655168765458', '1', '1655168765458');
INSERT INTO `sys_role_permission` VALUES ('123', '1', '15', '0', '1', '1655168765458', '1', '1655168765458');
INSERT INTO `sys_role_permission` VALUES ('124', '1', '16', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('125', '1', '17', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('126', '1', '18', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('127', '1', '19', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('128', '1', '11', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('129', '1', '35', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('130', '1', '36', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('131', '1', '37', '0', '1', '1655168765459', '1', '1655168765459');
INSERT INTO `sys_role_permission` VALUES ('132', '1', '38', '0', '1', '1655168765460', '1', '1655168765460');
INSERT INTO `sys_role_permission` VALUES ('133', '1', '49', '0', '1', '1655168765461', '1', '1655168765461');
INSERT INTO `sys_role_permission` VALUES ('134', '1', '51', '0', '1', '1655168765461', '1', '1655168765461');
INSERT INTO `sys_role_permission` VALUES ('135', '1', '52', '0', '1', '1655168765461', '1', '1655168765461');
INSERT INTO `sys_role_permission` VALUES ('136', '1', '53', '0', '1', '1655168765462', '1', '1655168765462');
INSERT INTO `sys_role_permission` VALUES ('137', '1', '54', '0', '1', '1655168765462', '1', '1655168765462');
INSERT INTO `sys_role_permission` VALUES ('138', '1', '55', '0', '1', '1655168765462', '1', '1655168765462');
INSERT INTO `sys_role_permission` VALUES ('139', '1', '63', '0', '1', '1655168765463', '1', '1655168765463');
INSERT INTO `sys_role_permission` VALUES ('140', '1', '67', '0', '1', '1655168765463', '1', '1655168765463');
INSERT INTO `sys_role_permission` VALUES ('141', '1', '87', '0', '1', '1655168765466', '1', '1655168765466');
INSERT INTO `sys_role_permission` VALUES ('142', '1', '173', '0', '1', '1655168765478', '1', '1655168765478');
INSERT INTO `sys_role_permission` VALUES ('143', '1', '200', '0', '1', '1656483026753', '1', '1656483026753');
INSERT INTO `sys_role_permission` VALUES ('144', '1', '205', '0', '1', '1656551579629', '1', '1656551579629');
INSERT INTO `sys_role_permission` VALUES ('145', '1', '214', '0', '1', '1657163104609', '1', '1657163104609');
INSERT INTO `sys_role_permission` VALUES ('146', '1', '221', '0', '1', '1658122883819', '1', '1658122883819');
INSERT INTO `sys_role_permission` VALUES ('147', '1', '222', '0', '1', '1658122883819', '1', '1658122883819');
INSERT INTO `sys_role_permission` VALUES ('148', '1', '226', '0', '1', '1660027897274', '1', '1660027897274');
INSERT INTO `sys_role_permission` VALUES ('149', '1', '227', '0', '1', '1660119773817', '1', '1660119773817');
INSERT INTO `sys_role_permission` VALUES ('150', '1', '228', '0', '1', '1660119773817', '1', '1660119773817');
INSERT INTO `sys_role_permission` VALUES ('151', '1', '248', '0', '1', '1660700432925', '1', '1660700432925');
INSERT INTO `sys_role_permission` VALUES ('152', '1', '250', '0', '1', '1660701993375', '1', '1660701993375');
INSERT INTO `sys_role_permission` VALUES ('153', '1', '251', '0', '1', '1660702016103', '1', '1660702016103');
INSERT INTO `sys_role_permission` VALUES ('154', '1', '252', '0', '1', '1660702049789', '1', '1660702049789');
INSERT INTO `sys_role_permission` VALUES ('155', '1', '253', '0', '1', '1660702069722', '1', '1660702069722');
INSERT INTO `sys_role_permission` VALUES ('156', '1', '257', '0', '1', '1660702232868', '1', '1660702232868');
INSERT INTO `sys_role_permission` VALUES ('157', '1', '258', '0', '1', '1660702252091', '1', '1660702252091');
INSERT INTO `sys_role_permission` VALUES ('158', '1', '259', '0', '1', '1660702268914', '1', '1660702268914');
INSERT INTO `sys_role_permission` VALUES ('159', '1', '260', '0', '1', '1660702333620', '1', '1660702333620');
INSERT INTO `sys_role_permission` VALUES ('160', '1', '261', '0', '1', '1660714114741', '1', '1660714114741');
INSERT INTO `sys_role_permission` VALUES ('161', '1', '262', '0', '1', '1660714169339', '1', '1660714169339');
INSERT INTO `sys_role_permission` VALUES ('162', '1', '263', '0', '1', '1660714207733', '1', '1660714207733');
INSERT INTO `sys_role_permission` VALUES ('163', '1', '264', '0', '1', '1660714226760', '1', '1660714226760');
INSERT INTO `sys_role_permission` VALUES ('164', '1', '265', '0', '1', '1660714266149', '1', '1660714266149');
INSERT INTO `sys_role_permission` VALUES ('165', '1', '267', '0', '1', '1660714386105', '1', '1660714386105');
INSERT INTO `sys_role_permission` VALUES ('166', '1', '268', '0', '1', '1660714419277', '1', '1660714419277');
INSERT INTO `sys_role_permission` VALUES ('167', '1', '269', '0', '1', '1660714438984', '1', '1660714438984');
INSERT INTO `sys_role_permission` VALUES ('168', '1', '270', '0', '1', '1660714455864', '1', '1660714455864');
INSERT INTO `sys_role_permission` VALUES ('169', '1', '271', '0', '1', '1660715075482', '1', '1660715075482');
INSERT INTO `sys_role_permission` VALUES ('170', '1', '272', '0', '1', '1660715112319', '1', '1660715112319');
INSERT INTO `sys_role_permission` VALUES ('171', '1', '273', '0', '1', '1660715129342', '1', '1660715129342');
INSERT INTO `sys_role_permission` VALUES ('172', '1', '274', '0', '1', '1660715145087', '1', '1660715145087');
INSERT INTO `sys_role_permission` VALUES ('173', '1', '275', '0', '1', '1660715165513', '1', '1660715165513');
INSERT INTO `sys_role_permission` VALUES ('174', '1', '276', '0', '1', '1660715195700', '1', '1660715195700');
INSERT INTO `sys_role_permission` VALUES ('175', '1', '277', '0', '1', '1660715213367', '1', '1660715213367');
INSERT INTO `sys_role_permission` VALUES ('176', '1', '278', '0', '1', '1660715233492', '1', '1660715233492');
INSERT INTO `sys_role_permission` VALUES ('177', '1', '279', '0', '1', '1660715256752', '1', '1660715256752');
INSERT INTO `sys_role_permission` VALUES ('178', '1', '280', '0', '1', '1660715295853', '1', '1660715295853');
INSERT INTO `sys_role_permission` VALUES ('179', '1', '281', '0', '1', '1660715317181', '1', '1660715317181');
INSERT INTO `sys_role_permission` VALUES ('180', '1', '282', '0', '1', '1660715339764', '1', '1660715339764');
INSERT INTO `sys_role_permission` VALUES ('181', '1', '283', '0', '1', '1660715375169', '1', '1660715375169');
INSERT INTO `sys_role_permission` VALUES ('182', '1', '284', '0', '1', '1660719261630', '1', '1660719261630');
INSERT INTO `sys_role_permission` VALUES ('183', '1', '285', '0', '1', '1660722655850', '1', '1660722655850');
INSERT INTO `sys_role_permission` VALUES ('184', '1', '286', '0', '1', '1660722687708', '1', '1660722687708');
INSERT INTO `sys_role_permission` VALUES ('185', '1', '287', '0', '1', '1660788175315', '1', '1660788175315');
INSERT INTO `sys_role_permission` VALUES ('186', '1', '288', '0', '1', '1660788208097', '1', '1660788208097');
INSERT INTO `sys_role_permission` VALUES ('187', '1', '289', '0', '1', '1660788244959', '1', '1660788244959');
INSERT INTO `sys_role_permission` VALUES ('188', '1', '290', '0', '1', '1660788268423', '1', '1660788268423');
INSERT INTO `sys_role_permission` VALUES ('189', '1', '291', '0', '1', '1660790238388', '1', '1660790238388');
INSERT INTO `sys_role_permission` VALUES ('190', '1', '292', '0', '1', '1660790253260', '1', '1660790253260');
INSERT INTO `sys_role_permission` VALUES ('191', '1', '293', '0', '1', '1660790316593', '1', '1660790316593');
INSERT INTO `sys_role_permission` VALUES ('192', '1', '294', '0', '1', '1660793449329', '1', '1660793449329');
INSERT INTO `sys_role_permission` VALUES ('193', '1', '295', '0', '1', '1660793539454', '1', '1660793539454');
INSERT INTO `sys_role_permission` VALUES ('194', '1', '297', '0', '1', '1660799925976', '1', '1660799925976');
INSERT INTO `sys_role_permission` VALUES ('195', '1', '298', '0', '1', '1660816197671', '1', '1660816197671');
INSERT INTO `sys_role_permission` VALUES ('196', '1', '299', '0', '1', '1660871737162', '1', '1660871737162');
INSERT INTO `sys_role_permission` VALUES ('197', '1', '300', '0', '1', '1660871771513', '1', '1660871771513');
INSERT INTO `sys_role_permission` VALUES ('198', '1', '301', '0', '1', '1660871791874', '1', '1660871791874');
INSERT INTO `sys_role_permission` VALUES ('199', '1', '303', '0', '1', '1660871837959', '1', '1660871837959');
INSERT INTO `sys_role_permission` VALUES ('200', '1', '305', '0', '1', '1660872050735', '1', '1660872050735');
INSERT INTO `sys_role_permission` VALUES ('201', '1', '308', '0', '10', '1663551316529', '1', '1663551316530');
INSERT INTO `sys_role_permission` VALUES ('202', '1', '309', '0', '11', '1663740164102', '1', '1663740164102');
INSERT INTO `sys_role_permission` VALUES ('203', '1', '310', '0', '1', '1663903059276', '1', '1663903059276');
INSERT INTO `sys_role_permission` VALUES ('204', '1', '311', '0', '1', '1663903203289', '1', '1663903203289');
INSERT INTO `sys_role_permission` VALUES ('205', '1', '312', '0', '1', '1664363310286', '1', '1664363310286');
INSERT INTO `sys_role_permission` VALUES ('206', '1', '313', '0', '1', '1664363337201', '1', '1664363337201');
INSERT INTO `sys_role_permission` VALUES ('207', '1', '314', '0', '1', '1664363376272', '1', '1664363376272');
INSERT INTO `sys_role_permission` VALUES ('208', '1', '315', '0', '1', '1664363420484', '1', '1664363420484');
INSERT INTO `sys_role_permission` VALUES ('209', '1', '316', '0', '1', '1664363448164', '1', '1664363448164');
INSERT INTO `sys_role_permission` VALUES ('210', '1', '317', '0', '1', '1664363448164', '1', '1664363448164');
INSERT INTO `sys_role_permission` VALUES ('211', '1', '318', '0', '1', '1664363448164', '1', '1664363448164');
INSERT INTO `sys_role_permission` VALUES ('212', '1', '304', '0', '1', '1664419435351', '1', '1664419435351');
INSERT INTO `sys_role_permission` VALUES ('213', '1', '319', '0', '1', '1664445858128', '1', '1664445858128');
INSERT INTO `sys_role_permission` VALUES ('214', '1', '320', '0', '1', '1664445884897', '1', '1664445884897');
INSERT INTO `sys_role_permission` VALUES ('215', '1', '321', '0', '1', '1666340520826', '1', '1666340520826');
INSERT INTO `sys_role_permission` VALUES ('216', '1', '322', '0', '1', '1666770880674', '1', '1666770880674');
INSERT INTO `sys_role_permission` VALUES ('217', '1', '323', '0', '1', '1666770953575', '1', '1666770953575');
INSERT INTO `sys_role_permission` VALUES ('218', '1', '324', '0', '1', '1691463939550', '1', '1691463939550');
INSERT INTO `sys_role_permission` VALUES ('219', '1', '325', '0', '1', '1691463973400', '1', '1691463973400');
INSERT INTO `sys_role_permission` VALUES ('220', '1', '326', '0', '1', '1691463988799', '1', '1691463988799');
INSERT INTO `sys_role_permission` VALUES ('221', '1', '327', '0', '1', '1691464003016', '1', '1691464003016');
INSERT INTO `sys_role_permission` VALUES ('222', '1', '328', '0', '1', '1691476677300', '1', '1691476677300');
INSERT INTO `sys_role_permission` VALUES ('223', '1', '329', '0', '1', '1691720897316', '1', '1691720897316');
INSERT INTO `sys_role_permission` VALUES ('224', '1', '330', '0', '9', '1693535082793', '9', '1693535082793');
INSERT INTO `sys_role_permission` VALUES ('225', '1', '331', '0', '9', '1693558334097', '9', '1693558334097');
INSERT INTO `sys_role_permission` VALUES ('226', '1', '332', '0', '9', '1693815546093', '9', '1693815546093');
INSERT INTO `sys_role_permission` VALUES ('227', '1', '333', '0', '9', '1693879566748', '9', '1693879566748');
INSERT INTO `sys_role_permission` VALUES ('228', '1', '334', '0', '9', '1693879664584', '9', '1693879664584');
INSERT INTO `sys_role_permission` VALUES ('229', '1', '335', '0', '9', '1693879793350', '9', '1693879793350');
INSERT INTO `sys_role_permission` VALUES ('230', '1', '336', '0', '9', '1693879831217', '9', '1693879831217');
INSERT INTO `sys_role_permission` VALUES ('231', '1', '337', '0', '6', '1693977164094', '6', '1693977164094');
INSERT INTO `sys_role_permission` VALUES ('232', '1', '338', '0', '1', '1694589431813', '1', '1694589431813');
INSERT INTO `sys_role_permission` VALUES ('233', '1', '339', '0', '6', '1694660356643', '6', '1694660356643');
INSERT INTO `sys_role_permission` VALUES ('234', '1', '340', '0', '9', '1694671722683', '9', '1694671722683');
INSERT INTO `sys_role_permission` VALUES ('235', '1', '341', '0', '1', '1694672237843', '1', '1694672237843');
INSERT INTO `sys_role_permission` VALUES ('236', '1', '342', '0', '1', '1694673089509', '1', '1694673089509');
INSERT INTO `sys_role_permission` VALUES ('237', '1', '343', '0', '9', '1694675866662', '9', '1694675866662');
INSERT INTO `sys_role_permission` VALUES ('238', '1', '344', '0', '9', '1694675964666', '9', '1694675964666');
INSERT INTO `sys_role_permission` VALUES ('239', '1', '345', '0', '9', '1694676015064', '9', '1694676015064');
INSERT INTO `sys_role_permission` VALUES ('240', '1', '346', '0', '6', '1694766087007', '6', '1694766087007');
INSERT INTO `sys_role_permission` VALUES ('241', '1', '347', '0', '6', '1694766159038', '6', '1694766159038');
INSERT INTO `sys_role_permission` VALUES ('242', '1', '348', '0', '9', '1695088420145', '9', '1695088420145');
INSERT INTO `sys_role_permission` VALUES ('243', '1', '349', '0', '9', '1695088538643', '9', '1695088538643');
INSERT INTO `sys_role_permission` VALUES ('244', '1', '350', '0', '9', '1695088595018', '9', '1695088595018');
INSERT INTO `sys_role_permission` VALUES ('245', '1', '351', '0', '9', '1695088641706', '9', '1695088641706');
INSERT INTO `sys_role_permission` VALUES ('246', '1', '352', '0', '6', '1695089430933', '6', '1695089430933');
INSERT INTO `sys_role_permission` VALUES ('247', '1', '353', '0', '6', '1695089491743', '6', '1695089491743');
INSERT INTO `sys_role_permission` VALUES ('248', '1', '354', '0', '6', '1695091300353', '6', '1695091300353');
INSERT INTO `sys_role_permission` VALUES ('249', '1', '355', '0', '9', '1695187418041', '9', '1695187418041');
INSERT INTO `sys_role_permission` VALUES ('250', '1', '356', '0', '9', '1695187510374', '9', '1695187510374');
INSERT INTO `sys_role_permission` VALUES ('251', '1', '357', '0', '9', '1695187546094', '9', '1695187546094');
INSERT INTO `sys_role_permission` VALUES ('252', '1', '358', '0', '9', '1695187641886', '9', '1695187641886');
INSERT INTO `sys_role_permission` VALUES ('253', '1', '359', '0', '9', '1695187700012', '9', '1695187700012');
INSERT INTO `sys_role_permission` VALUES ('254', '1', '360', '0', '9', '1695187741676', '9', '1695187741676');
INSERT INTO `sys_role_permission` VALUES ('255', '1', '361', '0', '9', '1695187797114', '9', '1695187797114');
INSERT INTO `sys_role_permission` VALUES ('256', '1', '362', '0', '6', '1695187803281', '6', '1695187803282');
INSERT INTO `sys_role_permission` VALUES ('257', '1', '363', '0', '1', '1695283148169', '1', '1695283148169');
INSERT INTO `sys_role_permission` VALUES ('258', '1', '364', '0', '1', '1695691426541', '1', '1695691426541');
INSERT INTO `sys_role_permission` VALUES ('259', '1', '365', '0', '1', '1695691463879', '1', '1695691463879');
INSERT INTO `sys_role_permission` VALUES ('260', '1', '366', '0', '1', '1695691541699', '1', '1695691541699');
INSERT INTO `sys_role_permission` VALUES ('261', '1', '367', '0', '1', '1695691556658', '1', '1695691556658');
INSERT INTO `sys_role_permission` VALUES ('262', '1', '368', '0', '1', '1695691605940', '1', '1695691605940');
INSERT INTO `sys_role_permission` VALUES ('263', '1', '369', '0', '1', '1695691620853', '1', '1695691620853');
INSERT INTO `sys_role_permission` VALUES ('264', '1', '370', '0', '1', '1695691637815', '1', '1695691637815');
INSERT INTO `sys_role_permission` VALUES ('265', '1', '371', '0', '1', '1695691650628', '1', '1695691650628');
INSERT INTO `sys_role_permission` VALUES ('266', '1', '372', '0', '1', '1695691664019', '1', '1695691664019');
INSERT INTO `sys_role_permission` VALUES ('267', '1', '373', '0', '1', '1695691675919', '1', '1695691675919');
INSERT INTO `sys_role_permission` VALUES ('268', '1', '374', '0', '1', '1695691690928', '1', '1695691690928');
INSERT INTO `sys_role_permission` VALUES ('269', '1', '375', '0', '1', '1695691704393', '1', '1695691704393');
INSERT INTO `sys_role_permission` VALUES ('270', '1', '376', '0', '1', '1695691724303', '1', '1695691724303');
INSERT INTO `sys_role_permission` VALUES ('271', '1', '377', '0', '1', '1695691754690', '1', '1695691754690');
INSERT INTO `sys_role_permission` VALUES ('272', '1', '378', '0', '1', '1695691768827', '1', '1695691768827');
INSERT INTO `sys_role_permission` VALUES ('273', '1', '379', '0', '1', '1695691785312', '1', '1695691785312');
INSERT INTO `sys_role_permission` VALUES ('274', '1', '380', '0', null, '1695691805837', null, '1695691805837');
INSERT INTO `sys_role_permission` VALUES ('275', '1', '381', '0', '2', '1695691873053', '2', '1695691873053');
INSERT INTO `sys_role_permission` VALUES ('276', '1', '382', '0', '1', '1695692161550', '1', '1695692161550');
INSERT INTO `sys_role_permission` VALUES ('277', '1', '383', '0', '1', '1695692215067', '1', '1695692215067');
INSERT INTO `sys_role_permission` VALUES ('278', '1', '384', '0', '1', '1695692333374', '1', '1695692333374');
INSERT INTO `sys_role_permission` VALUES ('279', '1', '385', '0', '1', '1695692347078', '1', '1695692347078');
INSERT INTO `sys_role_permission` VALUES ('280', '1', '386', '0', '1', '1695692359493', '1', '1695692359493');
INSERT INTO `sys_role_permission` VALUES ('281', '1', '387', '0', '1', '1695692374624', '1', '1695692374624');
INSERT INTO `sys_role_permission` VALUES ('282', '1', '388', '0', '1', '1695692420817', '1', '1695692420817');
INSERT INTO `sys_role_permission` VALUES ('283', '1', '389', '0', '1', '1695692468553', '1', '1695692468553');
INSERT INTO `sys_role_permission` VALUES ('284', '1', '390', '0', '1', '1695692482253', '1', '1695692482253');
INSERT INTO `sys_role_permission` VALUES ('285', '1', '391', '0', '1', '1695692498419', '1', '1695692498419');
INSERT INTO `sys_role_permission` VALUES ('286', '1', '392', '0', '1', '1695692512287', '1', '1695692512287');
INSERT INTO `sys_role_permission` VALUES ('287', '1', '393', '0', '1', '1695692557066', '1', '1695692557066');
INSERT INTO `sys_role_permission` VALUES ('288', '1', '394', '0', '1', '1695692570753', '1', '1695692570753');
INSERT INTO `sys_role_permission` VALUES ('289', '1', '395', '0', '1', '1695692594074', '1', '1695692594074');
INSERT INTO `sys_role_permission` VALUES ('290', '1', '396', '0', '1', '1695692608094', '1', '1695692608094');
INSERT INTO `sys_role_permission` VALUES ('291', '1', '397', '0', '1', '1695692646741', '1', '1695692646741');
INSERT INTO `sys_role_permission` VALUES ('292', '1', '398', '0', '1', '1695692662802', '1', '1695692662802');
INSERT INTO `sys_role_permission` VALUES ('293', '1', '399', '0', '1', '1695692674919', '1', '1695692674919');
INSERT INTO `sys_role_permission` VALUES ('294', '1', '400', '0', '1', '1695692687315', '1', '1695692687315');
INSERT INTO `sys_role_permission` VALUES ('295', '1', '401', '0', '1', '1695692699902', '1', '1695692699902');
INSERT INTO `sys_role_permission` VALUES ('296', '1', '402', '0', '1', '1695692736459', '1', '1695692736459');
INSERT INTO `sys_role_permission` VALUES ('297', '1', '403', '0', '1', '1695692751913', '1', '1695692751913');
INSERT INTO `sys_role_permission` VALUES ('298', '1', '404', '0', '1', '1695692796459', '1', '1695692796459');
INSERT INTO `sys_role_permission` VALUES ('299', '1', '405', '0', '1', '1695692809280', '1', '1695692809280');
INSERT INTO `sys_role_permission` VALUES ('300', '1', '406', '0', '1', '1695692819488', '1', '1695692819488');
INSERT INTO `sys_role_permission` VALUES ('301', '1', '407', '0', '1', '1695692830322', '1', '1695692830322');
INSERT INTO `sys_role_permission` VALUES ('302', '1', '408', '0', '1', '1695692841889', '1', '1695692841889');
INSERT INTO `sys_role_permission` VALUES ('303', '1', '409', '0', '1', '1695692855815', '1', '1695692855815');
INSERT INTO `sys_role_permission` VALUES ('304', '1', '410', '0', '1', '1695693014682', '1', '1695693014682');
INSERT INTO `sys_role_permission` VALUES ('305', '1', '411', '0', '1', '1695693034518', '1', '1695693034518');
INSERT INTO `sys_role_permission` VALUES ('306', '1', '412', '0', '1', '1695693107989', '1', '1695693107989');
INSERT INTO `sys_role_permission` VALUES ('307', '1', '413', '0', '1', '1695693134481', '1', '1695693134481');
INSERT INTO `sys_role_permission` VALUES ('308', '1', '414', '0', '1', '1695693253706', '1', '1695693253706');
INSERT INTO `sys_role_permission` VALUES ('309', '1', '415', '0', '1', '1695693440099', '1', '1695693440099');
INSERT INTO `sys_role_permission` VALUES ('310', '1', '416', '0', '1', '1695693451744', '1', '1695693451744');
INSERT INTO `sys_role_permission` VALUES ('311', '1', '417', '0', '1', '1695693463153', '1', '1695693463153');
INSERT INTO `sys_role_permission` VALUES ('312', '1', '418', '0', '1', '1695693500798', '1', '1695693500798');
INSERT INTO `sys_role_permission` VALUES ('313', '1', '419', '0', '1', '1695693539889', '1', '1695693539889');
INSERT INTO `sys_role_permission` VALUES ('314', '1', '420', '0', '1', '1695693556510', '1', '1695693556510');
INSERT INTO `sys_role_permission` VALUES ('315', '1', '421', '0', '1', '1695693570760', '1', '1695693570760');
INSERT INTO `sys_role_permission` VALUES ('316', '1', '422', '0', '1', '1695693586076', '1', '1695693586076');
INSERT INTO `sys_role_permission` VALUES ('317', '1', '423', '0', '1', '1695693600843', '1', '1695693600843');
INSERT INTO `sys_role_permission` VALUES ('318', '1', '424', '0', '1', '1695693652714', '1', '1695693652714');
INSERT INTO `sys_role_permission` VALUES ('319', '1', '425', '0', '1', '1695693669276', '1', '1695693669276');
INSERT INTO `sys_role_permission` VALUES ('320', '1', '426', '0', '1', '1695693684436', '1', '1695693684436');
INSERT INTO `sys_role_permission` VALUES ('321', '1', '427', '0', '1', '1695693720490', '1', '1695693720490');
INSERT INTO `sys_role_permission` VALUES ('322', '1', '428', '0', '1', '1695693739127', '1', '1695693739127');
INSERT INTO `sys_role_permission` VALUES ('323', '1', '429', '0', '1', '1695693759918', '1', '1695693759918');
INSERT INTO `sys_role_permission` VALUES ('324', '1', '430', '0', '1', '1695693781393', '1', '1695693781393');
INSERT INTO `sys_role_permission` VALUES ('325', '1', '431', '0', '1', '1695693798409', '1', '1695693798409');
INSERT INTO `sys_role_permission` VALUES ('326', '1', '432', '0', '1', '1695693825384', '1', '1695693825384');
INSERT INTO `sys_role_permission` VALUES ('327', '1', '433', '0', '1', '1695693863388', '1', '1695693863388');
INSERT INTO `sys_role_permission` VALUES ('328', '1', '434', '0', '1', '1695693878601', '1', '1695693878601');
INSERT INTO `sys_role_permission` VALUES ('329', '1', '435', '0', '1', '1695693894017', '1', '1695693894017');
INSERT INTO `sys_role_permission` VALUES ('330', '1', '436', '0', '1', '1695695290531', '1', '1695695290531');
INSERT INTO `sys_role_permission` VALUES ('331', '2', '330', '0', '1', '1695883998410', '1', '1695883998410');
INSERT INTO `sys_role_permission` VALUES ('332', '2', '424', '0', '1', '1695883998411', '1', '1695883998411');
INSERT INTO `sys_role_permission` VALUES ('333', '2', '425', '0', '1', '1695883998412', '1', '1695883998412');
INSERT INTO `sys_role_permission` VALUES ('334', '2', '426', '0', '1', '1695883998412', '1', '1695883998412');
INSERT INTO `sys_role_permission` VALUES ('335', '2', '63', '0', '1', '1695883998412', '1', '1695883998412');
INSERT INTO `sys_role_permission` VALUES ('336', '2', '87', '0', '1', '1695883998413', '1', '1695883998413');
INSERT INTO `sys_role_permission` VALUES ('337', '2', '49', '0', '1', '1695883998413', '1', '1695883998413');
INSERT INTO `sys_role_permission` VALUES ('338', '2', '329', '0', '1', '1695883998413', '1', '1695883998413');
INSERT INTO `sys_role_permission` VALUES ('339', '2', '368', '0', '1', '1695883998413', '1', '1695883998413');
INSERT INTO `sys_role_permission` VALUES ('340', '2', '369', '0', '1', '1695883998413', '1', '1695883998413');
INSERT INTO `sys_role_permission` VALUES ('341', '2', '370', '0', '1', '1695883998414', '1', '1695883998414');
INSERT INTO `sys_role_permission` VALUES ('342', '2', '371', '0', '1', '1695883998414', '1', '1695883998414');
INSERT INTO `sys_role_permission` VALUES ('343', '2', '372', '0', '1', '1695883998414', '1', '1695883998414');
INSERT INTO `sys_role_permission` VALUES ('344', '2', '373', '0', '1', '1695883998414', '1', '1695883998414');
INSERT INTO `sys_role_permission` VALUES ('345', '2', '374', '0', '1', '1695883998415', '1', '1695883998415');
INSERT INTO `sys_role_permission` VALUES ('346', '2', '375', '0', '1', '1695883998415', '1', '1695883998415');
INSERT INTO `sys_role_permission` VALUES ('347', '2', '376', '0', '1', '1695883998415', '1', '1695883998415');
INSERT INTO `sys_role_permission` VALUES ('348', '2', '337', '0', '1', '1695883998416', '1', '1695883998416');
INSERT INTO `sys_role_permission` VALUES ('349', '2', '377', '0', '1', '1695883998416', '1', '1695883998416');
INSERT INTO `sys_role_permission` VALUES ('350', '2', '378', '0', '1', '1695883998416', '1', '1695883998416');
INSERT INTO `sys_role_permission` VALUES ('351', '2', '379', '0', '1', '1695883998416', '1', '1695883998416');
INSERT INTO `sys_role_permission` VALUES ('352', '2', '380', '0', '1', '1695883998417', '1', '1695883998417');
INSERT INTO `sys_role_permission` VALUES ('353', '2', '381', '0', '1', '1695883998417', '1', '1695883998417');
INSERT INTO `sys_role_permission` VALUES ('354', '2', '295', '0', '1', '1695883998417', '1', '1695883998417');
INSERT INTO `sys_role_permission` VALUES ('355', '2', '248', '0', '1', '1695883998417', '1', '1695883998417');
INSERT INTO `sys_role_permission` VALUES ('356', '2', '284', '0', '1', '1695883998417', '1', '1695883998417');
INSERT INTO `sys_role_permission` VALUES ('357', '2', '285', '0', '1', '1695883998417', '1', '1695883998417');
INSERT INTO `sys_role_permission` VALUES ('358', '2', '286', '0', '1', '1695883998418', '1', '1695883998418');
INSERT INTO `sys_role_permission` VALUES ('359', '2', '328', '0', '1', '1695883998418', '1', '1695883998418');
INSERT INTO `sys_role_permission` VALUES ('360', '2', '364', '0', '1', '1695883998418', '1', '1695883998418');
INSERT INTO `sys_role_permission` VALUES ('361', '2', '365', '0', '1', '1695883998418', '1', '1695883998418');
INSERT INTO `sys_role_permission` VALUES ('362', '2', '294', '0', '1', '1695883998418', '1', '1695883998418');
INSERT INTO `sys_role_permission` VALUES ('363', '2', '324', '0', '1', '1695883998418', '1', '1695883998418');
INSERT INTO `sys_role_permission` VALUES ('364', '2', '325', '0', '1', '1695883998418', '1', '1695883998419');
INSERT INTO `sys_role_permission` VALUES ('365', '2', '326', '0', '1', '1695883998419', '1', '1695883998419');
INSERT INTO `sys_role_permission` VALUES ('366', '2', '327', '0', '1', '1695883998419', '1', '1695883998419');
INSERT INTO `sys_role_permission` VALUES ('367', '2', '366', '0', '1', '1695883998419', '1', '1695883998419');
INSERT INTO `sys_role_permission` VALUES ('368', '2', '367', '0', '1', '1695883998419', '1', '1695883998419');
INSERT INTO `sys_role_permission` VALUES ('369', '2', '67', '0', '1', '1695883998419', '1', '1695883998419');
INSERT INTO `sys_role_permission` VALUES ('370', '2', '287', '0', '1', '1695883998419', '1', '1695883998419');
INSERT INTO `sys_role_permission` VALUES ('371', '2', '250', '0', '1', '1695883998420', '1', '1695883998420');
INSERT INTO `sys_role_permission` VALUES ('372', '2', '252', '0', '1', '1695883998420', '1', '1695883998420');
INSERT INTO `sys_role_permission` VALUES ('373', '2', '253', '0', '1', '1695883998420', '1', '1695883998420');
INSERT INTO `sys_role_permission` VALUES ('374', '2', '258', '0', '1', '1695883998420', '1', '1695883998420');
INSERT INTO `sys_role_permission` VALUES ('375', '2', '259', '0', '1', '1695883998420', '1', '1695883998420');
INSERT INTO `sys_role_permission` VALUES ('376', '2', '436', '0', '1', '1695883998420', '1', '1695883998420');
INSERT INTO `sys_role_permission` VALUES ('377', '2', '308', '0', '1', '1695883998421', '1', '1695883998421');
INSERT INTO `sys_role_permission` VALUES ('378', '2', '317', '0', '1', '1695883998421', '1', '1695883998421');
INSERT INTO `sys_role_permission` VALUES ('379', '2', '320', '0', '1', '1695883998421', '1', '1695883998421');
INSERT INTO `sys_role_permission` VALUES ('380', '2', '384', '0', '1', '1695883998421', '1', '1695883998421');
INSERT INTO `sys_role_permission` VALUES ('381', '2', '385', '0', '1', '1695883998421', '1', '1695883998421');
INSERT INTO `sys_role_permission` VALUES ('382', '2', '386', '0', '1', '1695883998421', '1', '1695883998421');
INSERT INTO `sys_role_permission` VALUES ('383', '2', '387', '0', '1', '1695883998421', '1', '1695883998421');
INSERT INTO `sys_role_permission` VALUES ('384', '2', '340', '0', '1', '1695883998422', '1', '1695883998422');
INSERT INTO `sys_role_permission` VALUES ('385', '2', '200', '0', '1', '1695883998422', '1', '1695883998422');
INSERT INTO `sys_role_permission` VALUES ('386', '2', '205', '0', '1', '1695883998422', '1', '1695883998422');
INSERT INTO `sys_role_permission` VALUES ('387', '2', '271', '0', '1', '1695883998422', '1', '1695883998422');
INSERT INTO `sys_role_permission` VALUES ('388', '2', '272', '0', '1', '1695883998422', '1', '1695883998422');
INSERT INTO `sys_role_permission` VALUES ('389', '2', '273', '0', '1', '1695883998422', '1', '1695883998422');
INSERT INTO `sys_role_permission` VALUES ('390', '2', '274', '0', '1', '1695883998423', '1', '1695883998423');
INSERT INTO `sys_role_permission` VALUES ('391', '2', '275', '0', '1', '1695883998423', '1', '1695883998423');
INSERT INTO `sys_role_permission` VALUES ('392', '2', '276', '0', '1', '1695883998423', '1', '1695883998423');
INSERT INTO `sys_role_permission` VALUES ('393', '2', '277', '0', '1', '1695883998423', '1', '1695883998423');
INSERT INTO `sys_role_permission` VALUES ('394', '2', '278', '0', '1', '1695883998423', '1', '1695883998423');
INSERT INTO `sys_role_permission` VALUES ('395', '2', '279', '0', '1', '1695883998423', '1', '1695883998423');
INSERT INTO `sys_role_permission` VALUES ('396', '2', '280', '0', '1', '1695883998423', '1', '1695883998423');
INSERT INTO `sys_role_permission` VALUES ('397', '2', '281', '0', '1', '1695883998424', '1', '1695883998424');
INSERT INTO `sys_role_permission` VALUES ('398', '2', '282', '0', '1', '1695883998424', '1', '1695883998424');
INSERT INTO `sys_role_permission` VALUES ('399', '2', '283', '0', '1', '1695883998424', '1', '1695883998424');
INSERT INTO `sys_role_permission` VALUES ('400', '2', '414', '0', '1', '1695883998424', '1', '1695883998424');
INSERT INTO `sys_role_permission` VALUES ('401', '2', '304', '0', '1', '1695883998424', '1', '1695883998424');
INSERT INTO `sys_role_permission` VALUES ('402', '2', '321', '0', '1', '1695883998424', '1', '1695883998424');
INSERT INTO `sys_role_permission` VALUES ('403', '2', '332', '0', '1', '1695883998424', '1', '1695883998424');
INSERT INTO `sys_role_permission` VALUES ('404', '2', '333', '0', '1', '1695883998425', '1', '1695883998425');
INSERT INTO `sys_role_permission` VALUES ('405', '2', '388', '0', '1', '1695883998425', '1', '1695883998425');
INSERT INTO `sys_role_permission` VALUES ('406', '2', '389', '0', '1', '1695883998425', '1', '1695883998425');
INSERT INTO `sys_role_permission` VALUES ('407', '2', '390', '0', '1', '1695883998425', '1', '1695883998425');
INSERT INTO `sys_role_permission` VALUES ('408', '2', '391', '0', '1', '1695883998425', '1', '1695883998425');
INSERT INTO `sys_role_permission` VALUES ('409', '2', '392', '0', '1', '1695883998425', '1', '1695883998425');
INSERT INTO `sys_role_permission` VALUES ('410', '2', '335', '0', '1', '1695883998426', '1', '1695883998426');
INSERT INTO `sys_role_permission` VALUES ('411', '2', '393', '0', '1', '1695883998426', '1', '1695883998426');
INSERT INTO `sys_role_permission` VALUES ('412', '2', '394', '0', '1', '1695883998426', '1', '1695883998426');
INSERT INTO `sys_role_permission` VALUES ('413', '2', '336', '0', '1', '1695883998426', '1', '1695883998426');
INSERT INTO `sys_role_permission` VALUES ('414', '2', '395', '0', '1', '1695883998426', '1', '1695883998426');
INSERT INTO `sys_role_permission` VALUES ('415', '2', '396', '0', '1', '1695883998426', '1', '1695883998426');
INSERT INTO `sys_role_permission` VALUES ('416', '2', '338', '0', '1', '1695883998426', '1', '1695883998426');
INSERT INTO `sys_role_permission` VALUES ('417', '2', '341', '0', '1', '1695883998427', '1', '1695883998427');
INSERT INTO `sys_role_permission` VALUES ('418', '2', '404', '0', '1', '1695883998427', '1', '1695883998427');
INSERT INTO `sys_role_permission` VALUES ('419', '2', '405', '0', '1', '1695883998427', '1', '1695883998427');
INSERT INTO `sys_role_permission` VALUES ('420', '2', '406', '0', '1', '1695883998427', '1', '1695883998427');
INSERT INTO `sys_role_permission` VALUES ('421', '2', '407', '0', '1', '1695883998427', '1', '1695883998427');
INSERT INTO `sys_role_permission` VALUES ('422', '2', '408', '0', '1', '1695883998427', '1', '1695883998427');
INSERT INTO `sys_role_permission` VALUES ('423', '2', '409', '0', '1', '1695883998428', '1', '1695883998428');
INSERT INTO `sys_role_permission` VALUES ('424', '2', '342', '0', '1', '1695883998428', '1', '1695883998428');
INSERT INTO `sys_role_permission` VALUES ('425', '2', '363', '0', '1', '1695883998428', '1', '1695883998428');
INSERT INTO `sys_role_permission` VALUES ('426', '2', '339', '0', '1', '1695883998428', '1', '1695883998428');
INSERT INTO `sys_role_permission` VALUES ('427', '2', '410', '0', '1', '1695883998428', '1', '1695883998428');
INSERT INTO `sys_role_permission` VALUES ('428', '2', '411', '0', '1', '1695883998428', '1', '1695883998428');
INSERT INTO `sys_role_permission` VALUES ('429', '2', '343', '0', '1', '1695883998428', '1', '1695883998428');
INSERT INTO `sys_role_permission` VALUES ('430', '2', '344', '0', '1', '1695883998429', '1', '1695883998429');
INSERT INTO `sys_role_permission` VALUES ('431', '2', '397', '0', '1', '1695883998429', '1', '1695883998429');
INSERT INTO `sys_role_permission` VALUES ('432', '2', '398', '0', '1', '1695883998429', '1', '1695883998429');
INSERT INTO `sys_role_permission` VALUES ('433', '2', '399', '0', '1', '1695883998429', '1', '1695883998429');
INSERT INTO `sys_role_permission` VALUES ('434', '2', '400', '0', '1', '1695883998429', '1', '1695883998429');
INSERT INTO `sys_role_permission` VALUES ('435', '2', '401', '0', '1', '1695883998429', '1', '1695883998429');
INSERT INTO `sys_role_permission` VALUES ('436', '2', '345', '0', '1', '1695883998429', '1', '1695883998429');
INSERT INTO `sys_role_permission` VALUES ('437', '2', '402', '0', '1', '1695883998430', '1', '1695883998430');
INSERT INTO `sys_role_permission` VALUES ('438', '2', '403', '0', '1', '1695883998430', '1', '1695883998430');
INSERT INTO `sys_role_permission` VALUES ('439', '2', '346', '0', '1', '1695883998430', '1', '1695883998430');
INSERT INTO `sys_role_permission` VALUES ('440', '2', '347', '0', '1', '1695883998430', '1', '1695883998430');
INSERT INTO `sys_role_permission` VALUES ('441', '2', '412', '0', '1', '1695883998430', '1', '1695883998430');
INSERT INTO `sys_role_permission` VALUES ('442', '2', '352', '0', '1', '1695883998430', '1', '1695883998430');
INSERT INTO `sys_role_permission` VALUES ('443', '2', '413', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('444', '2', '354', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('445', '2', '348', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('446', '2', '349', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('447', '2', '415', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('448', '2', '416', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('449', '2', '417', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('450', '2', '350', '0', '1', '1695883998431', '1', '1695883998431');
INSERT INTO `sys_role_permission` VALUES ('451', '2', '418', '0', '1', '1695883998432', '1', '1695883998432');
INSERT INTO `sys_role_permission` VALUES ('452', '2', '351', '0', '1', '1695883998432', '1', '1695883998432');
INSERT INTO `sys_role_permission` VALUES ('453', '2', '355', '0', '1', '1695883998432', '1', '1695883998432');
INSERT INTO `sys_role_permission` VALUES ('454', '2', '356', '0', '1', '1695883998432', '1', '1695883998432');
INSERT INTO `sys_role_permission` VALUES ('455', '2', '357', '0', '1', '1695883998432', '1', '1695883998432');
INSERT INTO `sys_role_permission` VALUES ('456', '2', '358', '0', '1', '1695883998432', '1', '1695883998432');
INSERT INTO `sys_role_permission` VALUES ('457', '2', '359', '0', '1', '1695883998432', '1', '1695883998432');
INSERT INTO `sys_role_permission` VALUES ('458', '2', '360', '0', '1', '1695883998433', '1', '1695883998433');
INSERT INTO `sys_role_permission` VALUES ('459', '2', '361', '0', '1', '1695883998433', '1', '1695883998433');
INSERT INTO `sys_role_permission` VALUES ('460', '2', '419', '0', '1', '1695883998433', '1', '1695883998433');
INSERT INTO `sys_role_permission` VALUES ('461', '2', '420', '0', '1', '1695883998433', '1', '1695883998433');
INSERT INTO `sys_role_permission` VALUES ('462', '2', '421', '0', '1', '1695883998433', '1', '1695883998433');
INSERT INTO `sys_role_permission` VALUES ('463', '2', '422', '0', '1', '1695883998433', '1', '1695883998433');
INSERT INTO `sys_role_permission` VALUES ('464', '2', '423', '0', '1', '1695883998433', '1', '1695883998433');
INSERT INTO `sys_role_permission` VALUES ('465', '2', '362', '0', '1', '1695883998434', '1', '1695883998434');
INSERT INTO `sys_role_permission` VALUES ('466', '2', '6', '0', '1', '1695883998434', '1', '1695883998434');
INSERT INTO `sys_role_permission` VALUES ('467', '3', '304', '0', '1', '1695884140218', '1', '1695884140218');
INSERT INTO `sys_role_permission` VALUES ('468', '3', '321', '0', '1', '1695884140218', '1', '1695884140218');
INSERT INTO `sys_role_permission` VALUES ('469', '3', '370', '0', '1', '1695884140218', '1', '1695884140218');
INSERT INTO `sys_role_permission` VALUES ('470', '3', '375', '0', '1', '1695884140218', '1', '1695884140218');
INSERT INTO `sys_role_permission` VALUES ('471', '3', '379', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('472', '3', '248', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('473', '3', '324', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('474', '3', '259', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('475', '3', '385', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('476', '3', '391', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('477', '3', '394', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('478', '3', '396', '0', '1', '1695884140219', '1', '1695884140219');
INSERT INTO `sys_role_permission` VALUES ('479', '3', '399', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('480', '3', '406', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('481', '3', '413', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('482', '3', '352', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('483', '3', '279', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('484', '3', '274', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('485', '3', '349', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('486', '3', '415', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('487', '3', '416', '0', '1', '1695884140220', '1', '1695884140220');
INSERT INTO `sys_role_permission` VALUES ('488', '3', '417', '0', '1', '1695884140221', '1', '1695884140221');
INSERT INTO `sys_role_permission` VALUES ('489', '3', '348', '0', '1', '1695884140221', '1', '1695884140221');
INSERT INTO `sys_role_permission` VALUES ('490', '3', '350', '0', '1', '1695884140221', '1', '1695884140221');
INSERT INTO `sys_role_permission` VALUES ('491', '3', '418', '0', '1', '1695884140221', '1', '1695884140221');
INSERT INTO `sys_role_permission` VALUES ('492', '3', '351', '0', '1', '1695884140221', '1', '1695884140221');
INSERT INTO `sys_role_permission` VALUES ('493', '3', '356', '0', '1', '1695884140221', '1', '1695884140221');
INSERT INTO `sys_role_permission` VALUES ('494', '3', '357', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('495', '3', '358', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('496', '3', '359', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('497', '3', '360', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('498', '3', '361', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('499', '3', '419', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('500', '3', '420', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('501', '3', '421', '0', '1', '1695884140222', '1', '1695884140222');
INSERT INTO `sys_role_permission` VALUES ('502', '3', '422', '0', '1', '1695884140222', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('503', '3', '423', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('504', '3', '355', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('505', '3', '329', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('506', '3', '49', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('507', '3', '337', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('508', '3', '295', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('509', '3', '294', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('510', '3', '287', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('511', '3', '67', '0', '1', '1695884140223', '1', '1695884140223');
INSERT INTO `sys_role_permission` VALUES ('512', '3', '308', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('513', '3', '333', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('514', '3', '332', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('515', '3', '335', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('516', '3', '336', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('517', '3', '344', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('518', '3', '343', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('519', '3', '341', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('520', '3', '338', '0', '1', '1695884140224', '1', '1695884140224');
INSERT INTO `sys_role_permission` VALUES ('521', '3', '346', '0', '1', '1695884140225', '1', '1695884140225');
INSERT INTO `sys_role_permission` VALUES ('522', '3', '271', '0', '1', '1695884140225', '1', '1695884140225');
INSERT INTO `sys_role_permission` VALUES ('523', '3', '200', '0', '1', '1695884140225', '1', '1695884140225');

-- ----------------------------
-- Table structure for sys_task_record
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_record`;
CREATE TABLE `sys_task_record` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` int DEFAULT NULL COMMENT '类型',
  `result` int DEFAULT NULL,
  `remark` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL,
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task_record
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `org_id` int DEFAULT NULL COMMENT '所属部门',
  `post` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '职务',
  `account` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '登录账号',
  `password` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户密码',
  `salt` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '盐',
  `name` varchar(90) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户名称',
  `pic` varchar(1000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户头像图片',
  `type` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户类型;待枚举',
  `birthday` datetime DEFAULT NULL COMMENT '生日',
  `gender` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '性别 1,男 2，女',
  `email` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '邮件',
  `manager` tinyint(1) DEFAULT '0',
  `work_num` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '工号',
  `phone` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '联系电话',
  `id_card` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '身份证',
  `tel` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '座机号',
  `status` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户状态;待枚举',
  `is_del` tinyint(1) DEFAULT NULL,
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  `pwd_error_times` int NOT NULL DEFAULT '0' COMMENT '密码错误次数',
  `is_lock` int NOT NULL DEFAULT '0' COMMENT '是否锁定 0未锁定1锁定',
  `lock_time` bigint DEFAULT NULL COMMENT '锁定时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `accountUni` (`account`) USING BTREE COMMENT '账号唯一索引'
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='系统用户表';

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES ('1', '1', '', 'admin', '123456', '111', 'administrator', 'http://192.168.1.111:8098/e7389bfc-c19e-4e9b-af60-ffb8c883ed0c.jpg', null, '2022-05-20 00:00:00', '1', '1112@qq.com', '1', '510522', '15281062209', '123', '11344566', '1', '0', null, '1652926865099', null, '1652926865099', '2', '0', '1695106738139');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` int DEFAULT NULL COMMENT '用户id',
  `role_id` int DEFAULT NULL COMMENT '角色id',
  `remark` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '是否删除',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='用户角色表关联';

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES ('1', '1', '1', null, '0', '1', '1654592284706', '1', '1654592284706');

-- ----------------------------
-- Table structure for sys_warning
-- ----------------------------
DROP TABLE IF EXISTS `sys_warning`;
CREATE TABLE `sys_warning` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `title` varchar(1000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '标题',
  `content` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '内容',
  `type` int DEFAULT NULL COMMENT '类别',
  `status` int DEFAULT NULL COMMENT '状态',
  `param` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8_general_ci DEFAULT NULL COMMENT '参数',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `stock_id` int DEFAULT NULL COMMENT '预警仓库',
  `month` int DEFAULT NULL,
  `year` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='系统预警信息';

-- ----------------------------
-- Records of sys_warning
-- ----------------------------

-- ----------------------------
-- Table structure for user_stock
-- ----------------------------
DROP TABLE IF EXISTS `user_stock`;
CREATE TABLE `user_stock` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` int NOT NULL COMMENT '用户id',
  `stock_id` int NOT NULL COMMENT '库房id',
  `is_del` tinyint(1) DEFAULT NULL COMMENT '删除标记',
  `create_by` int DEFAULT NULL COMMENT '创建人',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_by` int DEFAULT NULL COMMENT '更新人',
  `update_time` bigint DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='人员仓库关联表';

-- ----------------------------
-- Records of user_stock
-- ----------------------------
