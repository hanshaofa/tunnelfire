<template>
  <div class="lkt-table-view">
    <slot></slot>
  </div>
</template>
<script>
export default {};
</script>
<style lang="less" scoped>
// .lkt-table-view {
//   height: 700px;
//   overflow: auto;
// }
/deep/.ant-table-tbody tr:nth-child(2n)
 {
 background-color:#eee;
 }
</style>