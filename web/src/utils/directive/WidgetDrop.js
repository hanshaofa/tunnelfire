/**
 * 组件拖拽结束指令
 */
export default {
  bind(el, binding) {
    const { value } = binding;
    if (!value) return;
    el.dataset.container = true;
    // 拖动元素经过回调
    el.ondragover = function (e) {
      e.preventDefault();
    };
    el.ondrop = function (e) {
      e.stopPropagation();
      e.preventDefault();
      let target = null;
      try {
        let { mark, offsetX, offsetY } = JSON.parse(e.dataTransfer.getData("text/plain"));
        let node = e.target;
        while (!node.dataset.container) {
          if (node.classList.contains('item-box')) target = node;
          node = node.parentNode;
        }
        let el = node.getBoundingClientRect();
        let x = e.x - offsetX - el.x;
        let y = e.y - offsetY - el.y;
        let list = Array.prototype.slice.call(node.querySelectorAll('.item-box'));
        let index = list.indexOf(target);

        if (typeof value === 'function') value({ mark, x, y, index });
      } catch (error) {}
    };
  }
}
