<template>
  <a-tree-select :dropdownStyle="{ maxHeight: '200px', overflow: 'auto' }" :treeData="options" :disabled="disabled"
    v-model="node" :placeholder="placeholder" :multiple="multiple" :treeNodeLabelProp="treeNodeLabelProp"
    :treeCheckable="treeCheckable" :maxTagCount="maxTagCount" :replaceFields="replaceFields" @select="selectHandler">
  </a-tree-select>
</template>
<script>
import mixins from "@/utils/mixins/model";
export default {
  mixins: [mixins],
  props: {
    enumName: {
      type: String,
      default() {
        return "";
      },
    },
    multiple: {
      type: Boolean,
      default() {
        return false;
      },
    },
    disabled: {
      type: Boolean,
      default() {
        return false;
      },
    },
    placeholder: {
      type: String,
      default() {
        return '请选择';
      }
    },
    treeNodeLabelProp: {
      type: String,
      default() {
        return "title";
      },
    },
    maxTagCount: {
      type: Number,
      default() {
        return 1;
      },
    },
    treeCheckable: {
      type: Boolean,
      default() {
        return false;
      },
    },
    treeData: {
      type: Array,
      default() {
        return [];
      }
    },
    replaceFields: {
      type: Object,
      default() {
        return { children: 'children', title: 'title', key: 'key', value: 'value' };
      }
    },
  },
  data(){
    return {
      node:undefined
    }
  },
  computed: {
    options() {
      let { enumName, treeData } = this;
      if (!enumName) return treeData;
      try {
        return this.$ls.get(`TREE_${enumName}`)
      } catch (error) {
        return [];
      }
    }
  },
  methods:{
    selectHandler(value, node){
      this.$emit('select',value,node.dataRef);
    },
    _initValue() {
      this.node = (this.value === '') ? undefined : JSON.parse(JSON.stringify(this.value));
    },
    _emitInput(node) {
      this.$emit('input', (node === undefined) ? '' : node);
      this.$emit('change', (node === undefined) ? '' : node);
    }
  }
};
</script>
<style lang="less" scoped>
</style>
