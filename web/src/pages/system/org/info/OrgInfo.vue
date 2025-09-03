<template>
  <a-card class="org-info-container" style="width: 100%" size="small" :tab-list="tabListNoTitle" :active-tab-key="tab"
    @tabChange="(key) => onTabChange(key, 'tab')">
    <span slot="customRender" class="f14" slot-scope="item">{{
        item.title
    }}</span>
    <components :is="tab" :treeData="treeData" :orgFlag="orgFlag" :id="id" :parentId="parentId" @refresh="$emit('refresh')"></components>
  </a-card>
</template>
<script>
import basic from "./BasicInfo.vue";
import permission from "./Permission.vue";
export default {
  components: { basic, permission },
  props: {
    treeData: {
      type: Array,
      default() {
        return [];
      },
    },
    orgFlag: {
      type: Boolean,
      default() {
        return false
      },
    },
    id: {
      type: [String, Number],
      default() {
        return "";
      },
    },
    parentId: {
      type: [String, Number],
      default() {
        return "";
      },
    }
  },
  data() {
    return {
      tab: "basic",
      tabListNoTitle: [
        {
          key: "basic",
          title: "基本信息",
          scopedSlots: { tab: "customRender" },
        },
        // {
        //   key: "permission",
        //   title: "单位权限",
        //   scopedSlots: { tab: "customRender" },
        // },
      ],
    };
  },
  methods: {
    onTabChange(key, type) {
      this[type] = key;
    },
  },
};
</script>
<style lang="less" scoped>
.org-info-container {
  .org-tab {
    font-size: 14px;
  }
}
</style>