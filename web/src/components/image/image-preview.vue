<template>
  <div class="sakura-preview sakura-fixed trans" v-if="visible" :class="(!isTrans) ? 'sakura-in' : 'sakura-fade'">
    <div class="preview-content flex-layout" @click.self="handleCancel">
      <img :src="src" :class="(isDrag) ? '' : 'trans'" :style="getStyle" ref="img">
    </div>
    <div class="preview-footer sakura-fixed unselect center">
      <a-icon type="zoom-in" @click.stop="zoomIn" />
      <a-icon type="zoom-out" @click.stop="zoomOut" />
      <a-icon type="redo" @click.stop="turnOutRight" />
      <a-icon type="undo" @click.stop="turnOutLeft" />
    </div>
    <div class="preview-close trans sakura-fixed" @click.stop="handleCancel">
      <a-icon type="close" />
    </div>
  </div>
</template>

<script>

export default {
  props: {
    visible: {
      type: Boolean,
      defualt() {
        return false;
      }
    },
    src: {
      type: String,
      defualt() {
        return '';
      }
    }
  },
  data() {
    return {
      scale: 1,
      angle: 0,
      position: {
        x: document.body.offsetWidth / 2,
        y: document.body.offsetHeight / 2,
      },
      img: {
        width: '',
        height: ''
      },
      isDrag: false,
      isTrans: false,
      timer: ''
    }
  },
  computed: {
    getStyle() {
      let { scale, angle, position: { x, y }, img: { width, height } } = this;
      return {
        transform: `rotate(${angle}deg)`,
        left: `${x}px`,
        top: `${y}px`,
        width: `${scale * width}px`,
        height: `${scale * height}px`,
      };
    }
  },
  methods: {
    handleCancel() {
      let that = this;
      this.closeHandler();
      this.isTrans = true;
      if (this.timer) clearTimeout(this.timer);
      this.timer = setTimeout(() => {
        that.isTrans = false;
        this.$emit('update:visible', false);
      }, 300);
    },
    zoomIn() {
      this.scale = ((this.scale + 0.03) < 8) ? (this.scale + 0.03) : 8;
    },
    zoomOut() {
      this.scale = ((this.scale - 0.03) > 0.03) ? (this.scale - 0.03) : 0.03;
    },
    zoomHandler(e) {
      let delta = e.wheelDeltaY || - e.deltaY;
      if (delta > 0) this.zoomIn();
      else this.zoomOut();
    },
    stop() {
      let mo = function (e) {
        e.preventDefault();
      };
      document.body.style.overflow = 'hidden';
      document.addEventListener("touchmove", mo, false);
    },
    move() {
      let mo = function (e) {
        e.preventDefault();
      };
      document.body.style.overflow = '';
      document.removeEventListener("touchmove", mo, false);
    },
    turnOutLeft() {
      this.angle = this.angle - 90
    },
    turnOutRight() {
      this.angle = this.angle + 90
    },
    dragHandler(obj) {
      let that = this;
      obj.onmousedown = function (e) {
        e = e || window.event; //事件对象
        let x_down = e.clientX; //鼠标按下X的坐标
        let y_down = e.clientY; //鼠标按下Y的坐标
        let leftDown = this.offsetLeft; //获取盒子的初始left值
        let topDown = this.offsetTop; //获取盒子的初始top值
        that.isDrag = true;
        document.onmousemove = function (env) { //鼠标移动事件
          env = env || window.event;
          let x_move = env.clientX; //鼠标移动X的坐标
          let y_move = env.clientY; //鼠标移动Y的坐标
          //移动的坐标减去按下的坐标 = 移动的距离
          let x_now = x_move - (x_down - leftDown);
          let y_now = y_move - (y_down - topDown);
          that.position = { x: x_now, y: y_now };
        }
        document.onmouseup = function () {
          that.isDrag = false;
          this.onmousemove = this.onmouseup = null
        }
        e.preventDefault();
      }
    },
    resizeHandler() {
      let { width, height } = this.img;
      this.position = {
        x: (document.body.offsetWidth / 2 - width / 2),
        y: (document.body.offsetHeight / 2 - height / 2)
      };
    },
    init() {
      window.onresize = this.resizeHandler;//监听窗口变化
      let image = new Image();
      image.src = this.src;
      image.onload = () => {
        let { width, height } = image;
        this.resizeHandler();
        if (this.$refs['img']) {
          this.dragHandler(this.$refs['img']);
          document.onwheel = this.zoomHandler;
        }
        this.img = { width, height };
        let scaleW = Math.floor((document.body.offsetWidth / width) * 10) / 10;
        let scaleH = Math.floor((document.body.offsetHeight / height) * 10) / 10;
        this.scale = Math.min(scaleW, scaleH);
        this.position = {
          x: (document.body.offsetWidth - (width * this.scale)) / 2,
          y: (document.body.offsetHeight - (height * this.scale)) / 2,
        };
      }
      this.stop();
    },
    closeHandler() {
      Object.assign(this, {
        scale: 1,
        angle: 0,
        position: {
          x: document.body.offsetWidth / 2,
          y: document.body.offsetHeight / 2
        },
        img: {
          width: '',
          height: ''
        },
        isDrag: false
      });
      document.onwheel = null;
      this.move();
    }
  },
  mounted() {
    this.move();
  },
  beforeDestroy() {
    clearTimeout(this.timer);
  },
  watch: {
    visible(visible) {
      if (visible) this.init();
      else {
        document.ontransitionstart = null;
        document.ontransitionend = null;
      }
    }
  }
}
</script>

<style lang="less" scoped>
.sakura-preview {
  height: 100%;
  width: 100%;
  top: 0;
  left: 0;
  z-index: 99999;
  background-color: rgba(0, 0, 0, .5);

  .preview-content {
    position: relative;
    align-items: center;
    height: 100%;

    img {
      cursor: grab;
      position: absolute;
    }
  }

  .preview-close {
    right: 0;
    top: 0;
    width: 40px;
    height: 40px;
    background-color: rgba(0, 0, 0, .5);
    border-bottom-left-radius: 100%;
    overflow: hidden;
    position: absolute;
    cursor: pointer;

    i {
      color: #dedede;
      font-size: 18px;
      margin-left: 18px;
      margin-top: 10px;
    }
  }

  .preview-close:hover {
    background-color: rgba(0, 0, 0, 1);
  }

  .preview-footer {
    bottom: 0;
    left: 0;
    width: 100%;
    height: 30px;
    line-height: 30px;
    background-color: rgba(0, 0, 0, .5);

    i {
      color: #dedede;
      cursor: pointer;
      user-select: none;
      font-size: 18px;
    }

    i:hover {
      color: #fff;
    }
  }
}

.sakura-fixed {
  position: fixed;
}

.sakura-fade {
  opacity: 0;
}

.sakura-in {
  opacity: 1;
}
</style>