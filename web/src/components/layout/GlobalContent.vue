<template>
  <div>
    <keep-alive :include="keepAlive" v-if="$config.multipage">
      <transition :name="$config.animation" mode="out-in">
        <router-view v-if="reload" />
      </transition>
    </keep-alive>
    <template v-else>
      <transition :name="$config.animation" mode="out-in">
        <router-view v-if="reload" />
      </transition>
    </template>
  </div>
</template>
<script>
export default {
  props: {
    reload: {
      type: Boolean,
      default() {
        return false;
      },
    },
  },
  data() {
    return {
      keepAlive: [],
    };
  },
  methods: {
    menuList(menu) {
      menu = this.$global.deepCopy(menu);
      menu.forEach((item) => {
        let { keepAlive, children } = item;
        if (keepAlive) this.keepAlive.push(item);
        if (children) {
          this.menuList(children);
        }
      });
    },
    dealkeepAliveRefresh(status) {
      let [one] = this.keepAlive.filter(
        (item) => item.path == this.$route.path
      );
      if (!one) return;
      one = this.$global.deepCopy(one);
      if (status) {
        this.keepAlive.push(one);
      } else {
        this.keepAlive = this.keepAlive.filter((item) => item.id != node.id);
      }
    },
  },
  created() {
    this.menuList(this.$ls.get("MENU"));
  },
  watch: {
    reload(val) {
      this.dealkeepAliveRefresh(val);
    },
  },
};
</script>