import axios from 'axios';
import Auth from './Auth'
import Vue from 'vue'
// 创建axios实例
const service = axios.create({
  baseURL: (process.env.NODE_ENV === 'production') ? window.network.BASE_API : process.env.BASE_API, // api的base_url
  timeout: 50000                 // 请求超时时间
});

// request拦截器
service.interceptors.request.use((config) => {
  const sign = querySign(config);
  if (sessionStorage.getItem('token')) {
    config.headers['token'] = sessionStorage.getItem('token');
  }
  config.headers['sign'] = sign;
  return config;
}, (error) => {
  // 可以在这里统一处理请求错误
  Promise.reject(error);
});

// respone拦截器
service.interceptors.response.use((response) => {
  let { data } = response;
  switch (data.code) {
    case 0:
      return data;
    case 401://token失效
      if (!sessionStorage.getItem("account")) {
        Vue.prototype.$bus.$emit("fetch:message", data.msg);
        Vue.prototype.$bus.$emit('logout');
      } else {
        Vue.prototype.$bus.$emit('delay', data.msg);
      }
      break;
    case 402://踢下线
      Vue.prototype.$bus.$emit('logout');
      break;
    default:
      Vue.prototype.$bus.$emit("fetch:message", data.msg);
      break;
  }
  return Promise.reject(data)
}, (error) => {
  // 可以在这里统一处理响应错误
  return Promise.reject(error);
});

//sign计算
function querySign(config) {
  let obj = {};
  let { method, data, params } = config;
  if (method == 'get' || method == 'delete') {
    if (params) obj = params;
  } else if (data) {
    obj = data;
  }
  return Auth.sign(obj);
}

export default service;
