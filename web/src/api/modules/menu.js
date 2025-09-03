import http from '../../utils/Fetch';

export default {
  queryMenuList: (params) => { //查询菜单列表信息
    return http.get(`/menu/list`, {params});
  },
  queryMenuInfo: (params) => { //查询菜单详情信息
    return http.get(`/menu/detail/${params.id}`);
  },
  queryMenuInfoByUser: () => { //根据登录用户查询菜单信息
    return http.get(`/menu/menus`);
  },
  addMenu: (params) => { //新增菜单信息
    return http.post(`/menu/add`, params);
  },
  updateMenu: (params) => { //修改菜单信息
    return http.put(`/menu/update`,params);
  },
  deleteMenu(id) {// 删除菜单信息
    return http.delete(`/menu/del/${id}`);
  },
}

