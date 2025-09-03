<template>
  <div class="lkt-table-footer right">
    <slot>
      <a-pagination
        size="small"
        :total="node.total"
        :pageSize.sync="node.pageSize"
        v-model="node.current"
        :show-size-changer="node.showSizeChanger"
        :show-quick-jumper="node.showQuickJumper"
        :show-total="(total,range) => `${range[0]}-${range[1]} 共 ${total} 条`"
      />
    </slot>
  </div>
</template>
<script>
import mixins from "@/utils/mixins/model";
export default {
  mixins: [mixins]
};
</script>
<style lang="less" scoped>
</style>