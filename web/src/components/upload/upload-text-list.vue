<template>
  <div class="upload-text-list">
    <a-upload :multiple="false" :action="actionUrl" :fileList="fileList" :beforeUpload="beforeUpload"
      :remove="removeHandler" listType="picture-card" :accept="accept" @preview="handlePreview" @change="handleChange">
      <div v-if="fileList.length < number">
        <a-icon type="plus" />
        <div class="ant-upload-text">{{ title }}</div>
      </div>
    </a-upload>
    <lk-cropper-modal ref="cropperModal" @ok="customRequestHandler" width="760px"></lk-cropper-modal>
  </div>
</template>

<script>

export default {
  props: {
    value: {
      type: Array,
      default: () => {
        return [];
      }
    },
    number: {
      type: Number,
      default: () => {
        return 5;
      }
    },
    limit: {
      type: Number,
      default: () => {
        return 5;
      }
    },
    title: {
      type: String,
      default: '添加上传图片'
    },
    action: {
      type: String,
      default: () => {
        return ''
      }
    },
    isCropper: {
      type: Boolean,
      default: () => {
        return false;
      }
    },
    options: {
      type: Object,
      default: function () {
        return {
          autoCropWidth: 250,
          autoCropHeight: 250,
        };
      }
    },
    accept: {
      type: String,
      default() {
        return 'image/png,image/jpg,image/jpeg'
      }
    }
  },
  data() {
    return {
      previewImage: '',
      fileList: [],
      progress: 0,
      uploadSend: '',
      time: new Date().getTime(),
    }
  },
  computed: {
    actionUrl() {
      let { time } = this;
      return this.$global.fetchApi(this.action, time);
    }
  },
  methods: {
    handlePreview(file) {
      this.$bus.$emit("preview", file.url);
    },
    removeHandler(file) {
      let { isCropper } = this;
      if (isCropper) {
        this.fileList = this.fileList.filter(item => item.name !== file.name);
        this.updateHandler();
      } else return true;
    },
    exist(file) {
      return !!this.fileList.filter(item => item.name === file.name).length;
    },
    isFinish(fileList) {
      return !!!fileList.filter(obj => obj.status !== 'done').length;
    },
    isError(file) {
      return file.status === 'error';
    },
    handleChange({ file, fileList }) {
      let { cropperStart, isCropper, completeHandler } = this;
      if (isCropper) this.cropperStart(file);
      else {
        completeHandler(file, fileList);
      }
    },
    beforeUpload(file) {//不支持ie9
      let { isCropper } = this;
      return new Promise((resolve, reject) => {
        if (!this.$global.verifyAccept(this.accept, file.type)) {
          this.$message.warning(`${file.name}文件格式错误`);
          return reject(false);
        }
        if (this.fileList.length < this.number) {//数量
          if (file.size / 1024 / 1024 < this.limit) {//单位m
            if (!this.exist(file)) return resolve(!isCropper);
            else {
              this.$message.warning(`${file.name}文件重复上传`);
              return reject(false)
            }
          } else {
            this.$message.warning(`${file.name}超过限制文件大小，请上传不超过${this.limit}M大小的文件`);
            return reject(false)
          }
        } else {
          this.$message.warning(`你最多上传${this.number}项`);
          return reject(false)
        }
      });
    },
    cropperStart(file) {
      let { options } = this;
      if (file.originFileObj) {
        this.file = file;
        let target = Object.assign({}, options, {
          img: URL.createObjectURL(file.originFileObj),
          outputType: file.originFileObj.name.split('.').reverse()[0]
        })
        this.$refs['cropperModal'].edit(target);
      }
    },
    customRequestHandler(file) {
      let formData = new FormData();
      formData.append('file', file, this.file.name);
      this.$api.common.http.post(this.actionUrl, formData, { baseURL: '' }).then(json => {
        let arr = this.$global.restoreFileList([json.data]);
        arr[0].name = 'cropper';
        this.fileList.push(arr[0]);
        this.completeHandler(arr[0]);
      });
    },
    completeHandler(file, fileList) {
      if (this.isError(file)) {
        this.$message.error(`${file.name}文件上传错误!`);
      } else {
        if (fileList) this.fileList = fileList;
        if (this.isFinish(this.fileList)) this.updateHandler();
      }
      // if (file.status === 'error') {
      //   let { code, msg } = file.response;
      //   this.errorHandler(code, msg);
      // }
    },
    updateHandler() {
      let list = this.$global.dealFileList(this.fileList);
      this.$emit('input', list);
      this.$emit('change', list);
    },
    errorHandler(code, msg) {
      switch (code) {
        case 401://token失效
          if (!sessionStorage.getItem("account")) {
            this.$bus.$emit("fetch:message", msg);
            this.$bus.$emit('logout');
          } else {
            this.$bus.$emit('delay', msg);
          }
          break;
        case 402://踢下线
          this.$bus.$emit('logout');
          break;
        default:
          this.$bus.$emit("fetch:message", msg);
          break;
      }
    },
  },
  created() {
    this.$bus.$on('updateToken', () => {
      this.time = new Date().getTime();
    });
  },
  watch: {
    value: {
      handler: function (value) {
        this.fileList = this.$global.restoreFileList(value);
      },
      deep: true,
      immediate: true
    }
  }
}
</script>

<style lang="less" scoped>
.upload-text-list {
  line-height: initial;
}

.upload-item {
  float: left;
  margin: 0 8px 8px 0;
  border: 1px solid #d9d9d9;
  border-radius: 4px;
  position: relative;

  img {
    width: 150px;
    height: 150px;
    border: none;
  }

  .mask {
    width: 100%;
    height: 100%;
    display: none;
    background-color: rgba(0, 0, 0, 0.65);
    position: absolute;
    line-height: 150px;
    top: 0;
    left: 0;
    z-index: 99;

    .toolbar {
      text-align: center;

      i {
        color: #fff
      }
    }
  }
}

.upload-item:hover {
  .mask {
    display: block;
  }
}

.ant-upload.ant-upload-select-picture-card {
  width: 150px;
  height: 150px;
}
</style>
