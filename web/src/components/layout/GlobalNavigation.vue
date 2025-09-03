<template>
  <div class="navigation-container trans">
    <template v-if="$config.multipage">
      <context-menu :itemList="menuItemList" :visible.sync="menuVisible" @select="onMenuSelect"></context-menu>
      <a-tabs class="lkt-tabs" v-model="tab" hide-add type="editable-card" @change="changeTabHandler" @edit="onEdit"
        @contextmenu.native="onContextmenu">
        <a-tab-pane class="lkt-pane" :key="item.fullPath" v-for="item in pages" :closable="!(item.title == '首页')">
          <span slot="tab">
            {{ item.title }}
            <a-icon type="reload" class="refresh-icon cursor" v-if="item.fullPath == tab" @click="refreshTab" />
          </span>
        </a-tab-pane>
        <div class="tab-toolbar" slot="tabBarExtraContent">
          <a-dropdown>
            <a-icon type="ellipsis" class="cursor" />
            <a-menu slot="overlay" @click="menuSelect">
              <a-menu-item key="1">关闭其他</a-menu-item>
              <a-menu-item key="2">刷新当前页</a-menu-item>
            </a-menu>
          </a-dropdown>
        </div>
      </a-tabs>
    </template>
    <template v-else>
      <a-breadcrumb :routes="breadcrumbs" class="lkt-breadcrumb">
        <a-breadcrumb-item>
          <template slot="itemRender" slot-scope="{ route, routes, paths }">
            <span v-if="routes.indexOf(route) === routes.length - 1">
              {{ route.breadcrumbName }}
            </span>
            <router-link v-else :to="paths.join('/')">
              {{ route.breadcrumbName }}
            </router-link>
          </template>
        </a-breadcrumb-item>
      </a-breadcrumb>
    </template>
  </div>
</template>
<script>
import contextMenu from "@/components/menu/ContextMenu";
export default {
  components: { contextMenu },
  data() {
    return {
      tab: "",
      pages: [],
      breadcrumbs: [],
      menuVisible: false,
      menuItemList: [
        { key: "4", icon: "reload", text: "刷 新" },
        { key: "1", icon: "arrow-left", text: "关闭左侧" },
        { key: "2", icon: "arrow-right", text: "关闭右侧" },
        { key: "3", icon: "close", text: "关闭其它" },
      ],
    }
  },
  created() {
    this.initBreadcrumbs();
  },
  methods: {
    queryTabIndex(target) {
      let arr = document
        .querySelector(".lkt-tabs")
        .querySelectorAll(".ant-tabs-tab");
      while (target.classList && !target.classList.contains('ant-tabs-tab')) {
        target = target.parentNode;
      }
      return [].indexOf.call(arr, target);
    },
    onMenuSelect(key, target) {
      let index = this.queryTabIndex(target);
      if (index < 0) return;
      switch (key) {
        case "1":
          this.closeLeft(index);
          break;
        case "2":
          this.closeRight(index);
          break;
        case "3":
          this.closeOthers(index);
          break;
        case "4":
          this.refreshTab();
          break;
        default:
          break;
      }
    },
    closeLeft(index) {
      let [home] = this.pages.filter(item => item.fullPath == '/home');
      this.pages.splice(0, index);
      let page = this.pages.filter(item => item.fullPath !== '/home');
      this.pages = [home, ...page];
    },
    closeRight(index) {
      let len = this.pages.length - (index + 1);
      this.pages.splice(index + 1, len);
    },
    closeOthers(index) {
      let [home] = this.pages.filter(item => item.fullPath == '/home');
      let node = this.pages[index];
      if (node.fullPath == '/home') {
        this.pages = [home];
      } else {
        this.pages = [home, node];
      }
    },
    onContextmenu(e) {
      e.preventDefault();
      this.menuVisible = true;
    },
    initTab() {
      let [one] = this.pages.filter((item) => item.fullPath == "/home");
      if (!one) {
        this.addTab("/home", "首页");
      }
    },
    initBreadcrumbs() {
      this.breadcrumbs = this.$route.matched.map((item) => {
        return { path: item.path, breadcrumbName: item.meta.title };
      });
    },
    menuSelect({ key }) {
      switch (key) {
        case "1":
          this.closeOther();
          break;
        case "2":
          this.refreshTab();
          break;
        default:
          break;
      }
    },
    closeOther() {
      let [home] = this.pages.filter(item => item.fullPath == '/home');
      let [node] = this.pages.filter(item => item.fullPath == this.tab);
      if (node.fullPath == '/home') {
        this.pages = [home];
      } else {
        this.pages = [home, node];
      }
    },
    refreshTab() {
      this.$emit("refresh");
    },
    isExistTab(path) {
      let [one] = this.pages.filter((item) => item.fullPath == path);
      return !!one;
    },
    onEdit(targetKey, action) {
      if (action == 'remove') {
        let index = this.pages.map(item => item.fullPath).indexOf(targetKey);
        if (index >= 0) this.deleteTab(index);
      }
    },
    addTab(fullPath, title) {
      let { meta } = this.$route;
      if (!fullPath) fullPath = this.$route.fullPath;
      if (meta) {
        if (!title) title = meta.title;
        this.pages.push({ title, fullPath });
        this.tab = fullPath;
      }
    },
    deleteTab(index) {
      let one = this.pages[index - 1 ? index - 1 : 0];
      this.pages.splice(index, 1);
      this.$router.push(one.fullPath);
    },
    dealTab(path) {
      this.initTab(); //初始化tab
      this.initBreadcrumbs();
      if (this.isExistTab(path)) {
        this.tab = path;
      } else {
        this.addTab(path);
      }
    },
    changeTabHandler(key) {
      if (key) this.$router.push({ path: key });
    },
  },
  watch: {
    "$route.fullPath": {
      handler(path) {
        if (path) this.dealTab(path);
      },
      immediate: true,
    },
  },
}
</script>
<style lang="less" scoped>
.navigation-container {
  padding-top: 10px;
  height: 65px;
  background-color: #fff;

  .tab-toolbar {
    padding-right: 10px;
  }

  /deep/ .ant-tabs-nav-wrap {
    padding-left: 10px;
  }

  .refresh-icon {
    color: #00000073;
    font-size: 12px;
    margin-right: -1px;
  }

  .lkt-breadcrumb {
    padding: 0 0 10px 10px;
  }
}
</style>