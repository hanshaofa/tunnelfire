//故障状态
export const GZ_STATUS = [ {
  label: '有故障',
  value: "1"
}, {
  label: '无故障',
  value: "0"
}];

//控制模式
export const WORK_MODE = [ {
  label: '自动',
  value: 1
}, {
  label: '手动',
  value: 0
}];

//启停状态
export const POWER = [ {
  label: '启动',
  value: "1"
}, {
  label: '停止',
  value: "0"
}];


//主备状态
export const ZB_STATUS = [{
  label: '自动（2主1备）',
  value: "2"
}, {
  label: '自动（1主2备）',
  value: "1"
}, {
  label: '手动',
  value: "0"
}];

//泵状态
export const BENG_STATUS = [{
  label: '故障',
  value: "2"
}, {
  label: '运行',
  value: "1"
}, {
  label: '待机',
  value: "0"
}];

//PLC状态
export const PLC_STATUS = [{
  label: '启用',
  value: "1"
}, {
  label: '不启用',
  value: "0"
}];

//字典列表状态
export const STATUS_TYPE = [{
  label: '启用',
  value: 1
}, {
  label: '禁用',
  value: 0
}];
//菜单类别
export const MENU_TYPE = [{
  label: '一级菜单',
  value: '1'
}, {
  label: '子菜单',
  value: '2'
}, {
  label: '按钮/权限',
  value: '3'
}];
//授权状态
export const PERMS_STATUS = [{
  label: '有效',
  value: '1'
}, {
  label: '无效',
  value: '0'
}];

//授权状态
export const REPAIR_TYPE = [{
  label: '维修',
  value: '1'
}, {
  label: '更换',
  value: '2'
}];

