import http from '../../utils/Fetch';

export default {
  queryRoleList: (params) => { //查询角色列表信息
    return http.get(`/role/list/${params.current}/${params.pageSize}`, {params});
  },
  queryRoleInfo: (params) => { //查询角色详情信息
    return http.get(`/role/detail/${params.id}`);
  },
  addRole: (params) => { //新增角色信息
    return http.post(`/role/add`, params);
  },
  updateRole: (params) => { //修改角色信息
    return http.put(`/role/update`,params);
  },
  deleteRole(id) {// 删除角色信息
    return http.delete(`/role/del/${id}`);
  },
  queryPermissionByRoleId: (id) => { //使用角色id查询角色已有的权限
    return http.get(`/role/selected/${id}`);
  },
  saveRoleAndPermission: (params) => { //角色授权
    return http.post(`/role/grand`, params);
  },
}

