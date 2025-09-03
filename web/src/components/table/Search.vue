<template>
  <div class="lkt-table-search">
    <a-form-model
      layout="inline"
      v-model="node"
      ref="form"
      @submit="searchHandler"
      @submit.native.prevent
    >
      <slot></slot>
      <template v-if="toggleSearch && toggleSearchStatus && !simple">
        <slot name="toggle"></slot>
      </template>
      <a-form-model-item>
        <slot name="buttonSlot"></slot>
        <a-button
          type="primary"
          html-type="submit"
          :icon="simple ? '' : 'search'"
          :loading="loading"
          >查询</a-button
        >
        <a-button
          type="primary"
          @click="resetHandler"
          :icon="simple ? '' : 'reload'"
          style="margin-left: 8px"
          v-if="!simple"
          >重置</a-button
        >
        <a
          @click="toggleSearchStatus = !toggleSearchStatus"
          style="margin-left: 8px"
          v-if="toggleSearch && !simple"
        >
          {{ toggleSearchStatus ? "收起" : "展开" }}
          <a-icon :type="toggleSearchStatus ? 'up' : 'down'" />
        </a>
      </a-form-model-item>
    </a-form-model>
  </div>
</template>
<script>
import mixins from "@/utils/mixins/model";
import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [mixins, fromMixins],
  props: {
    toggleSearch: {
      type: Boolean,
      default() {
        return true;
      },
    },
    simple: {
      type: Boolean,
      default() {
        return false;
      },
    },
    loading: {
      type: Boolean,
      default() {
        return false;
      },
    },
  },
  data() {
    return {
      toggleSearchStatus: false,
    };
  },
  methods: {
    searchHandler() {
      this.$emit("search");
    },
    resetHandler() {
      this._clear(); //清空表单
      this.node = this.$global.deepCopy(this.init);
      this.$nextTick(() => {
        this.searchHandler();
      });
    },
  },
  created(){
     this.init = this.$global.deepCopy(this.value);
  }
};
</script>
<style lang="less" scoped>
.lkt-table-search{
  padding: 10px 0;
}
</style>