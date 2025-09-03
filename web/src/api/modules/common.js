import http from '../../utils/Fetch';

export default {
  http,
  uploadUrl: '/file/upload',//上传路径,
  template:(type) =>  `/import/template/${type}`,

  login: (params) => { //登录
    return http.post(`/user/login`, params);
  },
  logout: () => { //登出
    return http.get(`/user/logout`);
  },
  updatePassword: (params) => { //修改登录用户密码
    return http.put(`/user/updatePwd`, params);
  },
  reLogin: (params) => { //重新登录
    return http.post(`/user/reLogin`, params);
  },
  queryUserData: () => { //获取用户菜单权限信息
    return http.get(`/user/getUserData`);
  },
  commonFetch: (url, params) => { //根据用户路径直接请求
    return http.get(url, params);
  },
  queryOrgUserList: (id) => { //获取指定单位下的所有用户
    return http.get(`/user/getUserList/${id}`);
  },
}

