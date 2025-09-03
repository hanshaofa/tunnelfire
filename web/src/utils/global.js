import Vue from 'vue';
import moment from 'moment';
import api from '../api';
import Auth from './Auth'
import * as conversion from './conversion'
import * as utils from './utils'
import rules from './rules'
import './filters';
import './directive/Directive'
import Config from '@/Config';
import { v4 as uuidv4 } from 'uuid';
import components from '../components';

Vue.prototype.$global = {
    deepCopy: utils.DEEPCOPY,//浅拷贝
    date: utils.LKT_DATE,//日期操作
    loadData: utils.LOAD_DATA,//表单赋值
    restoreFileList: utils.RESTORE_FILE_LIST,//附件列表还原
    dealFileList: utils.DEAL_FILE_LIST,//附件列表处理
    verifyAccept: utils.VERIFY_FORMAT,//上传格式验证,
    unique: utils.UNIQUE,//去重对象数组
    regexRich: utils.REGEX_RICH,//处理富文本图片大小
    fetchApi: utils.FETCH_API,//处理请求地址(非ajax)
    exportParams: utils.EXPORT_PARAMS,//处理导出参数
    imageLook: utils.IMAGE_LOOK,//全局富文本图片查看
    debounce: utils.DEBOUNCE,//防抖
    momentTime: utils.MOMENT_TIME,//时间戳转化为moment格式
    uuid: uuidv4,//获取uuid
    conversion: utils.CONVERSIONTABLE,//下拉转化方法
};
Vue.prototype.$api = api;//请求
Vue.prototype.$auth = Auth;//认证
Vue.prototype.$config = Vue.observable(Config);//全局配置
Vue.prototype.$enum = conversion;//全局配置
Vue.prototype.$rules = rules;//全局验证配置
Vue.prototype.$transform = utils.TRANSFORM;//全局转化
Vue.prototype.$moment = moment;//全局日期处理对象

//自定义组件自动注册
Object.keys(components).forEach(key => {
    Vue.component(key, components[key]);
})