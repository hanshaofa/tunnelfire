import http from '../../utils/Fetch';

export default {
  queryTunnelList: (params) => { //分页查询所有数据
    return http.get(`/tunnel/queryByPage/${params.current}/${params.pageSize}`, {params});
  },
  addTunnel: (params) => { //新增数据
    return http.post(`/tunnel/insert`, params);
  },
  queryTunnelInfo: (id) => { //通过主键查询单条数据
    return http.get(`/tunnel/getById/${id}`);
  },
  updateTunnel: (params) => { //主键 修改数据
    return http.put(`/tunnel/update`,params);
  },
  deleteTunnel(id) {// 主键删除数据
    return http.delete(`/tunnel/deleteById/${id}`);
  },


  queryTunnelConfigList: (params) => { //分页查询所有数据
    return http.get(`/tunnelConf/queryByPage/${params.current}/${params.pageSize}`, {params});
  },
  addTunnelConfig: (params) => { //新增数据
    return http.post(`/tunnelConf/insert`, params);
  },
  queryTunnelConfigInfo: (id) => { //通过主键查询单条数据
    return http.get(`/tunnelConf/getById/${id}`);
  },
  updateTunnelConfig: (params) => { //主键 修改数据
    return http.put(`/tunnelConf/update`,params);
  },
  deleteTunnelConfig(id) {// 主键删除数据
    return http.delete(`/tunnelConf/deleteById/${id}`);
  },


  queryTunnelAll: () => { //查询所有数据
    return http.get(`/tunnel/all`);
  },

  pumpDataInit: (id) => { //初始化泵数据
    return http.get(`/plcControl/pumpDataInit/${id}`);
  },
}

