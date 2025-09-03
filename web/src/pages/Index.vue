<template>
  <a-layout class="layout-container">
    <a-layout-sider
      v-model="collapsed"
      :trigger="null"
      collapsible
      class="lkt-layout-sider"
      :class="{ 'lkt-layout-sider-dark': $config.theme == 'dark' }"
    >
      <global-sider ref="sider" :collapsed="collapsed"></global-sider>
    </a-layout-sider>
    <a-layout class="lkt-layout-right">
      <a-layout-header
        class="lkt-layout-header"
        :class="{ 'lkt-layout-header-dark': $config.theme == 'dark' }"
      >
        <global-header :collapsed.sync="collapsed"></global-header>
      </a-layout-header>
      <a-layout-content class="lkt-layout-content">
        <a-layout class="lkt-layout-content-sub">
          <!-- 顶部导航 -->
          <!-- <a-layout-header class="content-header">
            <global-navigation @refresh="refreshHandler"></global-navigation>
          </a-layout-header> -->
          <a-layout-content v-if="!height" class="content-box">
            <global-content
              :reload="reload"
              style="height: 100%"
            ></global-content>
          </a-layout-content>
          <a-layout-content v-else>
            <global-content
              :reload="reload"
              style="height: 100%;"
            ></global-content>
          </a-layout-content>
        </a-layout>
      </a-layout-content>
      <a-layout-footer v-if="footer">
        <global-footer></global-footer>
      </a-layout-footer>
    </a-layout>
    <!--修改登录密码弹窗-->
    <update-password-dialog v-model="visibleU"></update-password-dialog>
    <!--系统设置页面-->
    <setting-drawer v-model="visibleS"></setting-drawer>
    <!--图片预览-->
    <lk-image-preview
      :visible.sync="visibleI"
      :src.sync="imageSrc"
    ></lk-image-preview>
  </a-layout>
</template>
<script>
import globalSider from "@/components/layout/GlobalSider.vue";
import globalHeader from "@/components/layout/GlobalHeader.vue";
import globalContent from "@/components/layout/GlobalContent.vue";
import globalNavigation from "@/components/layout/GlobalNavigation.vue";
import globalFooter from "@/components/layout/GlobalFooter.vue";
import updatePasswordDialog from "./common/dialog/UpdatePassword.vue";
import settingDrawer from "./common/setting/SettingDrawer.vue";
import pako from "pako";
export default {
  components: {
    globalSider,
    globalHeader,
    globalContent,
    globalNavigation,
    globalFooter,
    updatePasswordDialog,
    settingDrawer,
  },
  data() {
    return {
      socket: "",
      height:false,
      collapsed: false,
      reload: true,
      footer: false,
      visibleU: false,
      visibleS: false,
      visibleI: false,
      imageSrc: "",
    };
  },
  methods: {
    initSocket() {
      if (typeof WebSocket === "undefined") {
        alert("您的浏览器不支持socket");
      } else {
        // 实例化socket
        this.socket = new WebSocket(window.network.socket);
        
        this.socket.binaryType = "arraybuffer";
        // 监听socket连接
        this.socket.onopen = this.open;
        // 监听socket错误信息
        this.socket.onerror = this.error;
        //监听socket消息
        this.socket.onmessage = this.getMessage;
      }
    },
    open: function () {
      console.log("socket连接成功");
    },
    error: function () {
      console.log("连接错误");
    },
    getMessage(msg){
      if (msg.data) {
        let params = pako.inflate(new Uint8Array(msg.data), { to: "string" });
        let { data, ip, modelType,name } = JSON.parse(JSON.parse(params));
        localStorage.setItem(ip + name, JSON.stringify({ip, modelType,...data}))
      }
    },
    refreshHandler() {
      this.reload = false;
      this.$nextTick(() => {
        this.reload = true;
      });
    },
    initUserData() {
      this.$api.common.queryUserData().then((json) => {
        let { menus, permissions } = json.data;
        this.$ls.set("MENU", menus);
        this.$ls.set("POWERS", permissions);
        this.$refs.sider.init();
      });
    },
    initDictData() {
      this.$api.dict.queryAllDict().then((json) => {
        Object.keys(json.data).forEach((key) => {
          if (!this.$ls.get(key)) this.$ls.set(key, json.data[key]);
        });
      });
    },
    initOrgTree() {
      this.$api.org.queryOrgList().then((json) => {
        let { orgTree, ids } = json.data;
        this.$ls.set(`TREE_ORGTREE`, orgTree);
        this.$ls.set(`TREE_ORGTREEALLID`, ids);
      });
    },
    initOrgAll() {
      this.$api.org.queryAllOrgList().then((json) => {
        const orgList = json.data.map((item) => ({
          value: item.id,
          label: item.name,
        }));
        this.$ls.set(`orgAllList`, orgList);
      });
    },

    initStorageList() {
      this.$api.storage
        .queryStorageList({
          current: 1,
          pageSize: 999,
        })
        .then((json) => {
          let storageList = json.data.list.map((item) => ({
            value: item.id,
            label: item.name,
            status: item.status,
          }));
          this.$ls.set(`storageList`, storageList);
        });
    },

    initCurOrgList() {
      this.$api.org.queryCurOrgListOne().then((json) => {
        this.$ls.set(
          `orgList`,
          json.data.map((item) => ({ value: item.id, label: item.name }))
        );
        this.$bus.$emit("initHome");
      });

      this.$api.org.queryCurOrgList().then((json) => {
        this.$ls.set(
          `orgListA`,
          json.data.map((item) => ({ value: item.id, label: item.name }))
        );
      });
    },
    initEmit() {
      //初始化当前及下级单位树信息
      this.$bus.$on("changeHeight", (e) => {
        this.height = e
      });

      //退出登录
      this.$bus.$on("logout", () => {
        sessionStorage.clear();
        this.$ls.clear();
        this.$router.push("/login");
      });
      //修改密码
      this.$bus.$on("changePassword", () => {
        this.visibleU = true;
      });
      //系统设置
      this.$bus.$on("settings", () => {
        this.visibleS = true;
      });
      //图片预览
      this.$bus.$on("preview", (src) => {
        this.imageSrc = src;
        this.visibleI = true;
      });
      //初始化用户数据
      this.$bus.$on("initUserData", this.initUserData);
      //初始化数据字典
      this.$bus.$on("initDictData", this.initDictData);
      //初始化单位字典
      this.$bus.$on("initOrgTree", this.initOrgTree);
      //初始化字典信息
      this.$bus.$on("initDict", this.initDict);
      //初始化当前及下级单位树信息
      this.$bus.$on("initCurOrgList", this.initCurOrgList);
    },
    initDict() {
      this.initDictData(); //初始化数据字典
      this.initOrgTree(); //初始化单位字典
      this.initCurOrgList(); //初始化当前及下级单位树
      this.initOrgAll();
    },
    initEventHandler() {
      window.addEventListener("resize", this.resizeHandler, false);
    },
    resizeHandler(ev) {
      this.$bus.$emit("resize", ev);
    },
  },
  created() {
    this.initSocket();
    this.initEmit(); //初始化事件总线
    this.initDict(); //数据
    this.initEventHandler();
  },
  beforeDestroy() {
    window.removeEventListener("resize", this.resizeHandler, false);
  },
};
</script>
<style lang="less" scoped>
.layout-container {
  // min-height: 100vh;
  height: 100%;
  .lkt-layout-sider {
    background-color: #fff;
  }

  .lkt-layout-sider-dark {
    background-color: @dark-color;
  }

  .lkt-layout-right {
    .lkt-layout-header {
      padding: 0;
      background-color: @primary-color;
      height: @global-header-height;
    }

    .lkt-layout-header-dark {
      background-color: @dark-color !important;
    }

    .lkt-layout-content {
      background: #fff;
      min-height: 280px;

      .lkt-layout-content-sub {
        height: 100%;

        .content-header {
          height: 66px;
          padding: 0;
          background: #fff;
        }

        .content-box {
          // margin-top: 30px;
          // padding: 10px 10px;
          // height: 100%;
          overflow: auto;
        }
      }
    }
  }
}
</style>
