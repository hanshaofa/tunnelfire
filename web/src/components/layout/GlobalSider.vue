<template>
  <div class="global-sider-container" :class="{ 'global-sider-dark-container': $config.theme == 'dark' }">
    <div class="flex-layout header-box">
      <div class="flex-item center">
        <img class="logo" src="/static/images/logo.png" />
        <span class="system-name" v-if="show">智慧隧道消防系统</span>
      </div>
    </div>
    <a-menu mode="inline" :open-keys.sync="openKeys" :theme="$config.theme" :default-selected-keys="['/home']"
      v-model="defaultKeys" @select="linkHandler">
      <template v-for="(item, idx) in menu">
        
        <a-sub-menu :key="item.path ? item.path : idx" v-if="item.children">
          <template slot="title">
            <a-icon :type="item.icon" v-if="item.icon" /><span>{{ item.name }}</span>
          </template>
          <a-menu-item :key="obj.path" v-for="obj in item.children">
            {{ obj.name }}<a-badge :dot="dotMenu(obj.path)"></a-badge>
          </a-menu-item>
        </a-sub-menu>
        <a-menu-item :key="item.path" v-else>
          <a-icon :type="item.icon" v-if="item.icon" />
          <span class="menu-font">{{ item.name }}</span>
        </a-menu-item>
      </template>
    </a-menu>
  </div>
</template>
<script>
export default {
  props: {
    collapsed: {
      type: Boolean,
      default() {
        return false;
      }
    }
  },
  data() {
    return {
      defaultKeys: [],
      menu: [],
      rootSubmenuKeys: [],
      openKeys: [],
      show: true,
      allocationList: [],
    };
  },
  methods: {
    onOpenChange(openKeys) {
      const latestOpenKey = openKeys.find(key => this.openKeys.indexOf(key) === -1);
      if (this.rootSubmenuKeys.indexOf(latestOpenKey) === -1) {
        this.openKeys = openKeys;
      } else {
        this.openKeys = latestOpenKey ? [latestOpenKey] : [];
      }
    },
    queryMenu(menu) {
      if (!menu) {
        menu = this.$ls.get('MENU');
      }
      menu = menu.filter(item => !item.hidden);
      menu = menu.map(item => {
        if (item.children) {
          item.children = this.queryMenu(item.children);
        }
        return item;
      })
      return menu;
    },
    linkHandler(item) {
      let { key } = item;
      if (!key) return;
      let [one] = this.$router.getRoutes().filter(obj => obj.path === key);
      if (one && key) {
        let { redirect, route } = one.meta;
        if (redirect && !route) {
          let token = sessionStorage.getItem('token');
          let url = (redirect.includes('?')) ? `${redirect}&token=${token}` : `${redirect}?token=${token}`;
          window.open(url);
          this.$router.go(0);
          return;
        }
      }
      if (key) {
        this.$router.push({ path: key });
      }
    },
    dotMenu(path) {
      let { allocationList } = this;
      let status = false;
      switch (path) {
        case '/spare/allocation':
          if (allocationList.length > 0) {
            status = !!allocationList.map(item => item.number).reduce((a, b) => a + b);
          }
          break;
      }
      return status;
    },
    init() {
      this.menu = this.queryMenu();
      this.rootSubmenuKeys = this.menu.filter(item => !item.parentId).map(item => item.path);
      this.$bus.$on('message:allocation:data', (arr) => this.allocationList = arr);
    }
  },
  created() {
    this.init();
  },
  watch: {
    "$route.path": {
      handler(path) {
        if (path) this.defaultKeys = [path];
      },
      immediate: true,
    },
    collapsed(val) {
      if (!val) {
        setTimeout(() => {
          this.show = true;
        }, 100)
      } else this.show = false;
    }
  },
};
</script>
<style lang="less" scoped>
.global-sider-container {
  .logo {
    height: 35px;
  }

  .system-name {
    display: inline-block;
    vertical-align: middle;
  }

  .header-box {
    background-color: @primary-color;
    height: @global-header-height;
    align-items: center;
    color: #fff;
  }

  .ant-menu-inline,
  .ant-menu-vertical {
    border-right: none;
  }
}

.global-sider-dark-container {
  background-color: @dark-color;

  .header-box {
    background-color: @dark-color !important;
  }
}

.menu-font {
  margin-left: -5px;
}
</style>