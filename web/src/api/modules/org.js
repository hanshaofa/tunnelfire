import http from '../../utils/Fetch';

export default {
  downloadTemplate:`/org/exportTemplate`,
  importOrg:`/org/import`,


  queryCurOrgList: (params) => { //查询单位列表信息
    return http.get(`/org/getCurAndNext`, { params });
  },
  queryCurOrgListOne: (params) => { //查询单位列表信息
    return http.get(`/org/getCurAndNextAll`, { params });
  },
  queryAllOrgList: () => { //查询所有单位列表信息
    return http.get(`/org/getAllOrg`);
  },
  queryOrgList: (params) => { //查询单位列表信息
    return http.get(`/org/list`, { params });
  },
  queryOrgAllList: (params) => { //查询单位列表信息
    return http.get(`/org/all/list`, { params });
  },
  queryOrgInfo: (params) => { //查询单位详情信息
    return http.get(`/org/detail/${params.id}`);
  },
  queryOrgListByName: (params) => { //根据名称查询单位列表信息
    return http.get(`/org/searchList`, { params });
  },
  addOrg: (params) => { //新增单位信息
    return http.post(`/org/add`, params);
  },
  updateOrg: (params) => { //修改单位信息
    return http.put(`/org/update`, params);
  },
  deleteOrg(id) {// 删除单位信息
    return http.delete(`/org/del/${id}`);
  },
}

