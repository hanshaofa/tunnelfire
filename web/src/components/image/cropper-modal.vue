<template>
  <a-drawer :title="title" :width="width" :closable="false" :visible="visible" @close="_handleClose"
  :bodyStyle="{ overflow: 'auto', padding: '10px 20px 53px' }">
    <lk-info-box class="info-box">
      <div slot="title">裁剪效果区<span class="f12">(鼠标置于左侧裁剪区滚动鼠标中间滚轮可以放大缩小图片)</span></div>
      <div class="origin-box">
        <vue-cropper ref="cropper" :img="options.img" :info="true" :original="true" :outputType="options.outputType"
          :centerBox="options.centerBox" :autoCrop="options.autoCrop" :autoCropWidth="options.autoCropWidth"
          :autoCropHeight="options.autoCropHeight" :fixedBox="options.fixedBox" @realTime="realTime">
        </vue-cropper>
      </div>
    </lk-info-box>
    <lk-info-box title="裁剪效果区" class="info-box">
      <div class="cropper-box">
        <div class="tar-img" :style="previews.div">
          <img :src="previews.url" :style="previews.img" />
        </div>
      </div>
    </lk-info-box>

    <div class="drawer-footer">
      <a-button :style="{ marginRight: '8px' }" @click="closeHandler">
        取消
      </a-button>
      <a-button type="primary" @click="sureHandler" :loading="confirmLoading">
        确定
      </a-button>
    </div>
  </a-drawer>
</template>

<script>
import { VueCropper } from 'vue-cropper'
import mixins from "@/utils/mixins/drawer";
export default {
  mixins: [mixins],
  components: { VueCropper },
  data() {
    return {
      img: null,
      confirmLoading: false,
      options: {
        img: '',//裁剪图片的地址
        autoCrop: true, //是否默认生成截图框
        autoCropWidth: 200, //默认生成截图框宽度
        autoCropHeight: 200, //默认生成截图框高度
        fixedBox: true, //固定截图框大小 不允许改变
        centerBox: false,//截图框是否被限制在图片里面
        outputType: 'jpg',//裁剪生成图片的格式
      },
      previews: {},
    };
  },
  methods: {
    edit(record) {
      let { options } = this;
      this.options = Object.assign({}, options, record);
      this.visible = true;
    },
    sureHandler() {
      const that = this
      that.confirmLoading = true;
      that.$refs.cropper.getCropBlob((data) => {
        that.confirmLoading = false;
        that.$emit('ok', data);
        that.closeHandler();
      })
    },
    realTime(data) {
      this.previews = data
    },
    closeHandler() {
      this.options = {
        img: '',
        autoCrop: true,
        autoCropWidth: 200,
        autoCropHeight: 200,
        fixedBox: true,
        centerBox: false,
        outputType: 'jpg',//裁剪生成图片的格式
      };
      this._handleClose();
    },
  }
}
</script>

<style lang="less" scoped>
.origin-box,
.cropper-box {
  position: relative;
}

.origin-box {
  height: 400px;
}

.info-box {
  margin: 0 -20px;
}

.cropper-box {
  height: 400px;

  .tar-img {
    margin: auto;
    overflow: hidden;
  }
}


.drawer-footer {
  position: absolute;
  right: 0;
  bottom: 0;
  width: 100%;
  border-top: 1px solid #e9e9e9;
  padding: 10px 16px;
  background: #fff;
  text-align: right;
  z-index: 1;
}
</style>