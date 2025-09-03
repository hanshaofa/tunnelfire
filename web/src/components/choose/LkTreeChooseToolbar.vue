<template>
  <a-dropdown :trigger="['click']" placement="topCenter">
    <a-menu slot="overlay">
      <!-- <a-menu-item key="relation" @click="switchCheckStrictly(1)" v-if="options.indexOf('relation') > -1">
        <a-tooltip title="需要手动选择复选框数据才能生效">
          <span>父子关联</span>
        </a-tooltip>
      </a-menu-item>
      <a-menu-item key="disassociate" @click="switchCheckStrictly(2)" v-if="options.indexOf('disassociate')">取消关联
      </a-menu-item> -->
      <a-menu-item key="checkALL" @click="checkALL" v-if="options.indexOf('checkALL')">全部勾选</a-menu-item>
      <a-menu-item key="cancelCheckALL" @click="cancelCheckALL" v-if="options.indexOf('cancelCheckALL')">取消全选
      </a-menu-item>
      <a-menu-item key="expandAll" @click="expandAll" v-if="options.indexOf('expandAll')">展开所有</a-menu-item>
      <a-menu-item key="closeAll" @click="closeAll" v-if="options.indexOf('closeAll')">合并所有</a-menu-item>
    </a-menu>
    <a-button> 树操作
      <a-icon type="up" />
    </a-button>
  </a-dropdown>
</template>
<script>
export default {
  props: {
    options: {
      type: Array,
      default() {
        return [
          "relation",
          "disassociate",
          "checkALL",
          "cancelCheckALL",
          "expandAll",
          "closeAll",
        ];
      },
    },
    checkStrictly: {
      type: Boolean,
      default() {
        return false;
      },
    },
    expandedKeys: {
      type: Array,
      default() {
        return [];
      },
    },
    allTreeKeys: {
      type: Array,
      default() {
        return [];
      },
    },
    checkedKeys: {
      type: Array,
      default() {
        return [];
      },
    },
  },
  methods: {
    expandAll() {
      this.updateHandler("expandedKeys", this.allTreeKeys);
    },
    closeAll() {
      this.updateHandler("expandedKeys", []);
    },
    checkALL() {
      this.updateHandler("checkedKeys", this.allTreeKeys);
    },
    cancelCheckALL() {
      this.updateHandler("checkedKeys", []);
    },
    switchCheckStrictly(v) {
      if (v == 1) {
        this.updateHandler("checkStrictly", false);
      } else if (v == 2) {
        this.updateHandler("checkStrictly", true);
      }
    },
    updateHandler(key, value) {
      this.$emit(`update:${key}`, value);
    },
  },
};
</script>
<style lang="less" scoped>
</style>