/**
 * 图片查看
 */
import Vue from 'vue'
export default {
    bind(el, binding) {
        const { value } = binding;
        el.onclick = (ev) => {
            let src = ev.target.src;
            if (value) src = value;
            Vue.prototype.$bus.$emit("preview", src);
        }

    }
}
