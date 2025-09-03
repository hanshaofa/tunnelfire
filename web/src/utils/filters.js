import Vue from 'vue'
import { CONVERSIONTABLE, LKT_DATE } from './utils'
import * as conversion from './conversion'

//数据处理
Vue.filter('showData', function (value, isdefault) {
  isdefault = (isdefault) ? isdefault : '-';
  return (value) ? value : isdefault;
});
//日期格式
Vue.filter('format', function (value, fmt = 'yyyy-MM-dd hh:mm:ss') {
  return LKT_DATE.format(value, fmt);
})

/**
 * conversion文件枚举自动转化
*/
Object.keys(conversion).forEach(key => {
  Vue.filter(key.toLowerCase(), function (value) {
    return CONVERSIONTABLE(conversion[key], value);
  });
})

/**
 * 数据字典枚举自动转化
*/
Vue.filter('dict', function (value, list, key) {
  return CONVERSIONTABLE(list, value,key);
})

