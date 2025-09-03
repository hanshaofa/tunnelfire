import http from '../../utils/Fetch';

export default {
  downloadTemplate:`/user/exportTemplate`,
  importUser:`/user/import`,

  queryUserList: (params) => { //查询用户列表信息
    return http.get(`/user/list/${params.current}/${params.pageSize}`, { params });
  },
  queryUserInfo: (id) => { //查询用户详情信息
    return http.get(`/user/detail/${id}`);
  },
  addUser: (params) => { //新增用户信息
    return http.post(`/user/add`, params);
  },
  updateUser: (params) => { //修改用户信息
    return http.put(`/user/update`, params);
  },
  deleteUser(id) {// 删除用户信息
    return http.delete(`/user/del/${id}`);
  },
  resetUser: (params) => { //重置用户密码
    return http.put(`/user/resetPwd`, params);
  },

  queryUserInfoByOrgId: (id) => { //获取指定单位下的所有用户
    return http.get(`/user/getUserByOrg/${id}`);
  },
  getAllUserList: () => { //查询所有用户
    return http.get(`/user/all`);
  },
  getAllPostList: (code) => { //查询所有职位
    return http.get(`/dict/dictItemByCode/${code}`);
  },
  getUserList: (orgId) => { //获取当前机构下的所有用户
    return http.get(`/user/getUserList/${orgId}`);
  },
}

