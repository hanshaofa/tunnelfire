/**
 * 自动获取焦点
 */
export default {
    inserted(el, binding) {
        setTimeout(() => {
            el.focus();
        })
    }
}
