/**
 * 按钮控制
 */
import Vue from 'vue'
import * as utils from '../utils'
export default {
    bind(el, binding) {
        setTimeout(() => {
            let opt = Vue.prototype.$ls.get('POWERS');
            if (!utils.MATCHING_VALUE(opt, 'grand', binding.value)) {
                if (el.parentNode) el.parentNode.removeChild(el);
            }
        })
    }
}
