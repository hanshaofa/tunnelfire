<template>
  <a-config-provider :locale="locale">
    <div id="app">
      <router-view />
      <!--延时登录弹窗-->
      <delay-token-dialog v-model="visible" :modelKey="key"></delay-token-dialog>
    </div>
  </a-config-provider>
</template>
<script>
import zhCN from 'ant-design-vue/lib/locale-provider/zh_CN'
import delayTokenDialog from "@/pages/common/dialog/DelayToken.vue";
export default {
  components: { delayTokenDialog },
  data() {
    return {
      locale: zhCN,
      visible: false,
      key: this.queryKey()
    }
  },
  methods: {
    queryKey() {
      return Math.random();
    }
  },
  created() {
    //token失效登录
    this.$bus.$on("delay", (msg) => {
      if (this.$route.path !== `/login`) {
        if (!this.visible) {
          this.visible = true;
          this.key = this.queryKey()
        }
      } else this.$bus.$emit("fetch:message", msg);
    });
    //消息提示
    this.$bus.$on("fetch:message", (msg) => {
      switch (this.$config.errorType) {
        case 'notice':
          this.$notification['warning']({
            message: '系统提示',
            description: msg
          });
          break;
        case 'message':
          this.$message.warning(msg);
          break;
      }
    });
  },
  watch: {
    '$route.path': {
      handler(path) {
        if (path == '/login') this.visible = false;
      },
      deep: true
    }
  }
}
</script>
<style>
html,
body,
#app {
  height: 100%;
  margin: 0px;
  padding: 0px;
}

.colorWeak {
  filter: invert(80%);
}

._rich-img {
  max-width: 100% !important;
}

.tips-box {
  width: 50%;
  height: 55px;
  margin-left: 25%;
  text-align: center;
  line-height: 55px;
  position: fixed;
  top: 0px;
  z-index: 999;
  background: #2E81FA;
}

.tips-text {
  color: red;
  opacity: 1;
}

.tips-text:hover {
  cursor: pointer;
  text-decoration: underline;
}
</style>