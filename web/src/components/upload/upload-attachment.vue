<template>
  <a-upload :action="actionUrl" :multiple="false" :accept="accept" :fileList="fileList" :beforeUpload="beforeUpload"
    @change="handleChange">
    <slot></slot>
  </a-upload>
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
    action: {
      type: String,
      default: () => {
        return ''
      }
    },
    multiple: {
      type: Boolean,
      default: () => {
        return false
      }
    },
    accept: {
      type: String,
      default: () => {
        return 'image/png,image/jpg,image/jpeg,application/msword,application/vnd.openxmlformats-officedocument.wordprocessingml.document,application/vnd.ms-excel,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet,application/pdf'
      }
    }
  },
  data() {
    return {
      fileList: [],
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
    exist(file) {
      return !!this.fileList.filter(item => item.name === file.name).length;
    },
    isFinish(fileList) {
      return !!!fileList.filter(obj => obj.status !== 'done').length;
    },
    isError(file) {
      return file.status === 'error';
    },
    handleChange({ fileList, file }) {
      if (this.isError(file)) {
        this.$message.error(`${file.name}文件上传错误!`);
      } else {
        this.fileList = fileList;
        if (this.isFinish(fileList)) this.updateHandler();
      }
      // if (file.status === 'error') {
      //   let { code, msg } = file.response;
      //   this.errorHandler(code, msg);
      // }
    },
    beforeUpload(file) {//不支持ie9
      return new Promise((resolve, reject) => {
        if (!this.$global.verifyAccept(this.accept, file.type) && file.type !== '') {
          this.$message.warning(`${file.name}文件格式错误`);
          return reject(false);
        }
        if (this.fileList.length < this.number) {//数量
          if (file.size / 1024 / 1024 <= this.limit) {//单位m
            if (!this.exist(file)) return resolve(true);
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
    updateHandler() {
      let list = this.$global.dealFileList(this.fileList);
      this.$emit('input', list);
      this.$emit('change', list);
    }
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

<style scoped>
</style>
