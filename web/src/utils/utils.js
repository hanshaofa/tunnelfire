import { v4 as uuidv4 } from 'uuid';
import moment from 'moment';
import Vue from 'vue'
/**
 * 列表下拉转化
 * list:需要转化的列表
 * val:需要转化的值
 * key:转化时的key名称
 * value:转化时的value名称
 * reverse:是否反向转化
 * */

export const CONVERSIONTABLE = function (list, val, key, value, reverse) {
  key = key || 'label';
  value = value || 'value';
  if (reverse) [key, value] = [value, key];
  let status = list.filter(obj => obj[value] == val)[0];
  return (status) ? status[key] : val;
};
//防抖
export const DEBOUNCE = function (fn, delay) {
  let timer = null;
  return function () {
    let args = arguments;
    let context = this;
    if (timer) clearTimeout(timer);
    timer = setTimeout(function () {
      fn.apply(context, args);
    }, delay);
  }
}
/*
* 去重
* key数组对象唯一值属性，如果没有则表示为单一数组
* */
export const UNIQUE = function (arr, key) {
  const res = new Map();
  if (key) return arr.filter((a) => !res.has(a[key]) && res.set(a[key], 1));
  else return [...new Set(arr)];
};
/*
* 表单赋值
* init被赋值的对象
* info赋值来源对象
* times需要时间的时间数组(字段名)
* */
export const LOAD_DATA = function (init, info, times = []) {
  Object.keys(init).forEach(key => {
    if (info[key] || info[key] == '' || info[key] == 0 || info[key] == false) {
      let val = info[key];
      if (times.indexOf(key) >= 0) {
        val = moment(val).format('x');
      }
      init[key] = val;
    }
  });
};
//简易深度拷贝方法
export const DEEPCOPY = function (obj) {
  return JSON.parse(JSON.stringify(obj))
};
export const LKT_DATE = {
  /*
  * 日期毫秒数
  * */
  milliscond(date) {
    return LKT_DATE.newDate(date).getTime();
  },
  newDate(date) {
    if (typeof date == 'number') return new Date(date);
    else return new Date(date.replace(/-/g, "/"))
  },
  /*
 * 日期格式化
 * */
  format(date, fmt) {
    if (!date) return '';
    date = LKT_DATE.newDate(date);
    if (/(y+)/.test(fmt)) fmt = fmt.replace(RegExp.$1, (date.getFullYear() + '').substr(4 - RegExp.$1.length));
    let o = {
      'M+': date.getMonth() + 1,
      'd+': date.getDate(),
      'h+': date.getHours(),
      'm+': date.getMinutes(),
      's+': date.getSeconds()
    };
    // 遍历这个对象
    for (let k in o) {
      if (new RegExp(`(${k})`).test(fmt)) {
        let str = o[k] + '';
        fmt = fmt.replace(RegExp.$1, (RegExp.$1.length === 1) ? str : padLeftZero(str));
      }
    }

    function padLeftZero(str) {
      return ('00' + str).substr(str.length);
    }

    return fmt;
  },
  /*
  * 获取日期区间内所有日期
  * format 区间日期格式以及返回的日期格式
  * 目前只支持年年日操作
  * */
  rangeDay(range = [], format = 'yyyy-MM-dd') {
    if (range.length == 0) return range;
    let [start, end] = range;
    const startTimestamp = HUI_DATE.milliscond(HUI_DATE.format(start, format));
    const endTimestamp = HUI_DATE.milliscond(HUI_DATE.format(end, format));
    const intervals = [];
    let timestamp = startTimestamp;
    while (timestamp <= endTimestamp) {
      const now = new Date(timestamp);
      const year = now.getFullYear();
      const month = now.getMonth();
      const day = now.getDate();
      intervals.push(HUI_DATE.format(`${year}-${month + 1}-${day}`, format));
      timestamp = new Date(year, month, day + 1).getTime();
    }
    return intervals;
  }
};

//获取url参数
export const GET_REQUEST = function () {
  let obj = {};
  let str = location.href.split('?')[1];
  if (str) {
    let arr = str.split('&');
    arr.forEach(item => {
      let [key, name] = item.split('=');
      if (key) obj[key] = name;
    })
  }
  return obj;
}

/*
* 文件格式
* str多项逗号隔开
* */
export const ACCEPT = function (mimes) {
  let arr = mimes.split(',');
  const MIME = [
    ['doc', 'application/msword'],
    ['docx', 'application/vnd.openxmlformats-officedocument.wordprocessingml.document'],
    ['xls', 'application/vnd.ms-excel'],
    ['xlsx', 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'],
    ['pdf', 'application/pdf'],
    ['png', 'image/png'],
    ['jpg', 'image/jpg'],
    ['jpeg', 'image/jpeg'],
    ['ppt', 'application/vnd.ms-powerpoint'],
    ['pptx', 'application/vnd.openxmlformats-officedocument.presentationml.presentation'],
    ['zip', 'application/x-zip-compressed'],
    ['rar', 'application/x-rar-compressed']
  ];
  let map = new Map(MIME);
  return arr.map(key => map.get(key)).join(',');
}

/**
 * 上传格式验证
 * **/
export const VERIFY_FORMAT = function (accepts, accept) {
  let list = [];
  if (accepts) list = accepts.split(',');
  return !!(list.filter(key => key == accept).length);
}

//附件列表还原
export const RESTORE_FILE_LIST = function (list) {
  if (Array.isArray(list)) {
    return list.filter(item => item).map(obj => {
      let uid = uuidv4();
      if (typeof obj === 'string') {
        obj = Object.assign({}, { uid, name: 'add', status: 'done', url: obj });
      } else {
        let { url, name, status } = obj;
        obj = Object.assign({}, { uid, name, status: (status) ? status : 'done', url });
      }
      return obj;
    });
  } else return [];
}
//附件列表处理
export const DEAL_FILE_LIST = function (list) {
  if (Array.isArray(list) && !!list.length) {
    let old = list.filter(obj => obj.name != 'add');
    let arr = list.filter(obj => obj.status === 'done' && obj.response).map(obj => {
      obj['url'] = obj.response.data
      return obj;
    });
    return UNIQUE(old.concat(arr), 'uid');
  } else return [];
}

//匹配数组key是否存在
export const MATCHING_VALUE = function (list, key, value) {
  if (typeof value != 'object') value = [value];
  return !!list.map(item => item[key]).filter(inx => value.indexOf(inx) >= 0).length;
}

//转化
export const TRANSFORM = {
  /**
   * 字符串转数组
   * @param {需要转化的字符串} string 
   * @param {是否强制把单个字符串转化未数组} force 
   * @returns 
   */
  toArray(string, force = false) {
    if (string && string.indexOf(',') >= 0) {
      return string.split(',');
    } else {
      return (force) ? [string] : string;
    }
  },
  /**
   * 数组转字符串
   * @param {需要转化的数组} array 
   * @param {自定义分隔符} separator 
   * @returns 
   */
  toString(array, separator = ',') {
    return array.join(separator);
  },
  /**
   * 转化对象中所有带数组的属性并返回对象
   * @param {需要转化的对象} object 
   * @param {指定需要转化的属性} Array 
   * @returns 
   */
  toAllString(object, arr = []) {
    Object.keys(object).forEach(key => {
      let appoint = (arr.length == 0) ? true : arr.indexOf(key) >= 0
      if (Array.isArray(object[key]) && appoint) {
        object[key] = this.toString(object[key]);
      }
    })
    return object;
  },
  /**
 * 上传附件转base64
 * @param {File} file 文件流
 */
  fileToBase64(file, callback) {
    return new Promise((resolve, reject) => {
      let reader = new FileReader();
      reader.readAsDataURL(file);
      reader.onload = function (e) {
        resolve(e.target.result)
      };
    });
  },
  /**
 * base64转Blob
 * @param {*} data
 */
  base64Tofile(base64, callback) {
    let arr = base64.split(','), mime = arr[0].match(/:(.*?);/)[1], bstr = atob(arr[1]), n = bstr.length,
      u8arr = new Uint8Array(n);
    while (n--) {
      u8arr[n] = bstr.charCodeAt(n);
    }
    return callback(new Blob([u8arr], { type: mime }));
  },
  /**
   * 将对象指定的属性转为json字符串
   * @param {需要转化的对象} object 
   * @param {需要转化对象的属性名数组} arr 
   * @returns 
   */
  toStringify(object, arr = []) {
    Object.keys(object).forEach(key => {
      if (arr.indexOf(key) >= 0) {
        try {
          object[key] = JSON.stringify(object[key]);
        } catch (error) {

        }
      }
    })
    return object;
  },
  /**
 * 将对象指定的属性转为json对象
 * @param {需要转化的对象} object 
 * @param {需要转化对象的属性名数组} arr 
 * @returns 
 */
  toParse(object, arr = []) {
    Object.keys(object).forEach(key => {
      if (arr.indexOf(key) >= 0) {
        try {
          object[key] = JSON.parse(object[key]);
        } catch (error) {

        }
      }
    })
    return object;
  },
  /**
   * 将对象指定的属性把null转为空字符串
   * @param {需要转化的对象} object 
   * @param {需要转化对象的属性名数组} arr 
   * @returns 
   */
  toNullString(object, arr = []) {
    Object.keys(object).forEach(key => {
      if (arr.includes(key) && object[key] === null) {
        object[key] = '';
      }
    })
    return object;
  }
}
//处理富文本
export const REGEX_RICH = function (res = '') {
  const regex = new RegExp('<img', 'gi');
  window.richImage = IMAGE_LOOK;
  return res.replace(regex, `<img class="_rich-img" onclick="richImage(this)"`);
}
//富文本查看
export const IMAGE_LOOK = function (ev) {
  Vue.prototype.$bus.$emit("preview", ev.src);
}

//处理远程路径 （非ajax处理）
export const FETCH_API = function (url, time) {
  let remote = (process.env.NODE_ENV === 'production') ? window.network.REMOTE_API : process.env.REMOTE_API;
  let str = `${remote}${url}?token=${sessionStorage.getItem('token')}`;
  if (time) return `${str}&t=${time}`;
  else return str;
}

//处理导出参数
export const EXPORT_PARAMS = function (params = {}) {
  params = DEEPCOPY(params);
  return Object.keys(params).map(key => {
    if (Array.isArray(params[key])) {
      return `${key}=${params[key].join(',')}`;
    } else return `${key}=${params[key]}`;
  }).join('&');
}
//时间戳转化为moment格式
export const MOMENT_TIME = function (time) {
  if (time) {
    return moment(time).format('x')
  } else {
    return time
  }

}