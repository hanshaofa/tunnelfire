<template>
  <div
    class="global-header-container flex-layout"
    :class="{ 'global-header-dark-container': $config.theme == 'dark' }"
  >
    <div class="left">
      <a-icon
        class="trigger f20"
        :type="collapsed ? 'menu-unfold' : 'menu-fold'"
        @click="() => $emit('update:collapsed', !collapsed)"
      />
    </div>
    <a-button
      type="primary"
      size="small"
      style="margin-top: 20px"
      @click="goback"
      >返回主系统</a-button
    >
    <div class="system-name flex-item left"></div>
    <!-- <div class="heaer-toolbar">
      <a-dropdown>
        <span class="user-dropdown-menu">
          <span>欢迎您，{{ username }}</span>
        </span>
        <a-menu slot="overlay" class="user-dropdown-menu-wrapper" @click="dropdownHandler">
          <a-menu-item key="3">
            <a-icon type="tool" />
            <span>系统设置</span>
          </a-menu-item>
          <a-menu-item key="4">
            <a-icon type="setting" />
            <span>密码修改</span>
          </a-menu-item>
          <a-menu-item key="6">
            <a-icon type="sync" />
            <span>清理缓存</span>
          </a-menu-item>
        </a-menu>
      </a-dropdown>
      <div class="lkt-button" @click.stop="logout">安全退出</div>
    </div> -->
  </div>
</template>
<script>
import messageInfo from "../../pages/common/message/MessageInfo.vue";
export default {
  components: { messageInfo },
  props: {
    collapsed: {
      type: Boolean,
      default() {
        return false;
      },
    },
  },
  data() {
    return {
      username: sessionStorage.getItem("account"),
    };
  },
  methods: {
    goback() {
      window.open("http://10.143.50.91:8000/web/networking","_self");
    },
    initImport() {
      this.$router.go(0);
    },
    exportHandler() {
      let url = `${this.$global.fetchApi(this.$api.common.daochu)}`;
      window.open(url, "_blank");
    },
    dropdownHandler({ key }) {
      switch (key) {
        case "0":
          break;
        case "1":
          break;
        case "2":
          break;
        case "3":
          this.$bus.$emit("settings");
          break;
        case "4":
          this.$bus.$emit("changePassword");
          break;
        case "5":
          break;
        case "6":
          this.$ls.clear();
          this.$bus.$emit("initUserData");
          this.$bus.$emit("initDict");
          this.$message.success("清除成功");
          break;
      }
    },
    logout() {
      this.$confirm({
        title: "您确定退出吗?",
        content: "",
        okText: "确定",
        okType: "danger",
        cancelText: "取消",
        onOk: () => {
          this.doLogout();
        },
        onCancel() {},
      });
    },
    doLogout() {
      this.$api.common
        .logout()
        .then(() => {
          this.$bus.$emit("logout");
        })
        .catch(() => {
          this.$bus.$emit("logout");
        });
    },
  },
};
</script>
<style lang="less" scoped>
.global-header-container {
  align-items: center;

  .trigger {
    font-size: 18px;
    padding: 10px 15px;
    cursor: pointer;
    color: #fff;
    display: inherit;
    transition: color 300ms, background 300ms;
  }

  .trigger:hover {
    background: rgba(255, 255, 255, 0.3);
    transition: 0.3s;
  }

  .system-name {
    color: #fff;
  }

  .heaer-toolbar {
    .user-dropdown-menu {
      color: #fff;
      padding: 0 5px;
    }
  }
}

.global-header-dark-container {
  color: #fff;

  .system-name,
  .trigger,
  .lkt-button,
  .heaer-toolbar .user-dropdown-menu,
  /deep/ .bell-box {
    color: #fff;
  }

  .trigger {
    margin-top: 20px;
  }
}
</style>
