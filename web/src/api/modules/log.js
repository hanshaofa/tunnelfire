import http from '../../utils/Fetch';

export default {
  queryLogList: (params) => { //查询系统日志列表信息
    return http.get(`/logs/list/${params.current}/${params.pageSize}`, { params });
  },
}

