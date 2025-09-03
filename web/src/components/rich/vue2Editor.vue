<template>
  <vue-editor v-model="content" :placeholder="placeholder" :editorToolbar="customToolbar"
    :customModules="customModulesForEditor" :editorOptions="editorSettings" useCustomImageHandler
    @image-added="handleImageAdded" @text-change="textChangeHandler"></vue-editor>
</template>

<script>
import { VueEditor } from "vue2-editor";
import ImageResize from "quill-image-resize-module";
export default {
  components: { VueEditor },
  props: {
    value: {
      type: String,
      default: () => {
        return '';
      }
    },
    placeholder: {
      type: String,
      default: ''
    },
    limit: {
      type: Number,
      default: () => {
        return 5;
      }
    },
    action: {
      type: String,
      default() {
        return this.$api.common.uploadUrl;
      }
    },
    customToolbar: {
      type: Array,
      default: () => {
        return [
          ['bold', 'italic', 'underline'],
          [{ 'list': 'ordered' }, { 'list': 'bullet' }],
          [{ 'indent': '-1' }, { 'indent': '+1' }],
          [{ 'background': [] }, { 'color': [] }],
          [{ 'header': '2' }], ['clean'], [{ 'align': 'center' }, { 'align': 'justify' }, { 'align': 'right' }],
          ["image"]
        ];
      }
    }
  },
  data() {
    return {
      content: '',
      customModulesForEditor: [{ alias: "imageResize", module: ImageResize }],
      editorSettings: {
        modules: {
          imageResize: {}
        }
      }
    }
  },
  computed: {
    actionUrl() {
      let { time } = this;
      return this.$global.fetchApi(this.action, time);
    }
  },
  methods: {
    beforeUpload(file) {
      if (file.type.indexOf('image/') == 0) {
        if (file.size / 1024 / 1024 < this.limit) {//单位m
          return true;
        } else {
          this.$message.warning(`${file.name}超过限制文件大小，请上传不超过${this.limit}大小的文件`);
          return false
        }
      } else {
        this.$message.warning(`请上传图片文件`);
        return false
      }
    },
    handleImageAdded: function (file, Editor, cursorLocation, resetUploader) {
      let formData = new FormData();
      if (this.beforeUpload(file)) {
        formData.append("file", file);
        this.$api.common.http.post(this.actionUrl, formData, { baseURL: '' }).then(json => {
          Editor.insertEmbed(cursorLocation, "image", json.data);
          resetUploader();
        });
      }
    },
    textChangeHandler(delta) {
      this.$emit('length', delta.ops[0].retain);
    }
  },
  watch: {
    value: {
      handler: function (value) {
        this.content = value;
      },
      immediate: true
    },
    content: function (content) {
      this.$emit('input', content);
      this.$emit('change', content);
    }
  }
}
</script>

<style scoped>
</style>
