import { MD5 } from 'crypto-js'
export default {
    /**
     * md5加密
    */
    md5(message) {
        return MD5(message).toString();
    },
    /**
     * sign计算
    */
    sign(params) {
        return this.md5(JSON.stringify(params));
    }
}