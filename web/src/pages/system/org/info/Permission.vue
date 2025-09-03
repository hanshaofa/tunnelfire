<template>
  <div class="permission-container">
    <div class="permission-header f14">所拥有的权限:</div>
    <div class="permission-box"></div>
    <div class="permission-footer flex-layout">
      <div class="flex-item left">
        <a-dropdown :trigger="['click']" placement="topCenter">
          <a-menu slot="overlay">
            <a-menu-item key="3" @click="checkALL">全部勾选</a-menu-item>
            <a-menu-item key="4" @click="cancelCheckALL">取消全选</a-menu-item>
            <a-menu-item key="5" @click="expandAll">展开所有</a-menu-item>
            <a-menu-item key="6" @click="closeAll">合并所有</a-menu-item>
          </a-menu>
          <a-button> 树操作 <a-icon type="up" /> </a-button>
        </a-dropdown>
      </div>
      <div class="right">
        <a-button type="primary" icon="form" :loading="loading">
          保存
        </a-button>
      </div>
    </div>
  </div>
</template>
<script>
export default {
  data() {
    return {
      loading: false,
      allTreeKeys: [],
      checkedKeys: [],
      iExpandedKeys: [],
    };
  },
  methods: {
    checkALL() {
      this.checkedKeys = this.allTreeKeys;
    },
    cancelCheckALL() {
      this.checkedKeys = [];
    },
    expandAll() {
      this.iExpandedKeys = this.allTreeKeys;
    },
    closeAll() {
      this.iExpandedKeys = [];
    },
  },
};
</script>
<style lang="less" scoped>
.permission-container {
  .permission-box {
    padding: 10px 0;
  }
  .permission-footer {
    align-items: center;
  }
}
</style>