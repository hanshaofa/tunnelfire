import http from "../../utils/Fetch";

export default {
  plcControl1: (params) => {
    //主泵控制
    return http.post(`/plcControl/main/control`, params);
  },
  plcControl2: (params) => {
    //深井泵控制
    return http.post(`/plcControl/deep/control`, params);
  },
  plcControl3: (params) => {
    //排污泵控制
    return http.post(`/plcControl/sewage/control`, params);
  },
  plcControl4: (params) => {
    //稳压泵控制
    return http.post(`/plcControl/stabiliz/control`, params);
  },
};
