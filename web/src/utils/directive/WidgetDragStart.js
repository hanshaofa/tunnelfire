/**
 * 组件拖拽开始指令
 */
export default {
  bind(el, binding) {
    const {value} = binding;
    if (!value) return;
    el.draggable = true;
    el.dataset.type = value;
    el.ondragstart = function (e) {
      let {offsetX, offsetY} = e;
      let node = e.target;
      while (!node.dataset.type) {
        node = node.parentNode;
      }
      let obj = {mark: node.dataset.type, offsetX, offsetY};
      e.dataTransfer.setData("text/plain", JSON.stringify(obj));
      e.dataTransfer.dropEffect = 'copy';
    };
  }
}
