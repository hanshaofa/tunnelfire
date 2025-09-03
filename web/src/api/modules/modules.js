import http from '../../utils/Fetch';

export default {
  importModules:`/plcModel/import`, 
  exportModules:`/plcModel/export`,

  queryModulesList: (params) => { //分页查询所有数据
    return http.get(`/plcModel/queryByPage/${params.current}/${params.pageSize}`, {params});
  },
  addModules: (params) => { //新增数据
    return http.post(`/plcModel/insert`, params);
  },
  queryModulesInfo: (id) => { //通过主键查询单条数据
    return http.get(`/plcModel/getById/${id}`);
  },
  updateModules: (params) => { //主键 修改数据
    return http.put(`/plcModel/update`,params);
  },
  deleteModules(id) {// 主键删除数据
    return http.delete(`/plcModel/deleteById/${id}`);
  },


  queryConfigList: (params) => { //分页查询所有数据
    return http.get(`/plcModelConf/queryByPage/${params.current}/${params.pageSize}`, {params});
  },
  addConfig: (params) => { //新增数据
    return http.post(`/plcModelConf/insert`, params);
  },
  queryConfigInfo: (id) => { //通过主键查询单条数据
    return http.get(`/plcModelConf/getById/${id}`);
  },
  updateConfig: (params) => { //主键 修改数据
    return http.put(`/plcModelConf/update`,params);
  },
  deleteConfig(id) {// 主键删除数据
    return http.delete(`/plcModelConf/deleteById/${id}`);
  },
}

