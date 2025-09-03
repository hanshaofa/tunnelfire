import http from '../../utils/Fetch';

export default {
  queryDictList: (params) => { //查询数据字典列表信息
    return http.get(`/dict/list/${params.current}/${params.pageSize}`, { params });
  },
  queryDictInfo: (params) => { //查询数据字典详情信息
    return http.get(`/dict/detail/${params.id}`);
  },
  addDict: (params) => { //新增数据字典信息
    return http.post(`/dict/save`, params);
  },
  updateDict: (params) => { //修改数据字典信息
    return http.put(`/dict/update`, params);
  },
  deleteDict(params) {// 删除数据字典信息
    return http.delete(`/dict/del/${params.id}`);
  },
  queryItemListByDictId: (params) => { //根据 dictId 查询所有字典项
    return http.get(`/dict/itemList/${params.dictId}/${params.current}/${params.pageSize}`, { params });
  },
  queryDictItemInfo: (params) => { //查询数据字典项详情信息
    return http.get(`/dict/itemDetail/${params.id}`);
  },
  addDictItem: (params) => { //新增数据字典项信息
    return http.post(`/dict/saveItem`, params);
  },
  updateDictItem: (params) => { //修改数据字典项信息
    return http.put(`/dict/itemUpdate`, params);
  },
  deleteDictItem(params) {// 删除数据字典项信息
    return http.delete(`/dict/itemDel/${params.id}`);
  },
  queryAllDict() {// 查询所有字典信息
    return http.get(`/dict/all`);
  },
  queryAllDictType() {// 查询所有字典类型信息
    return http.get(`/dict/types`);
  },
  queryAllDictItemByDict(id) {// 根据类型查询所有字典信息
    return http.get(`/dict/dictItem/${id}`);
  },
}

