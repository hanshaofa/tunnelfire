<template>
  <a-radio-group :options="options" :disabled="disabled" v-model="node" v-if="type == 'radio'" />
  <a-checkbox-group v-else-if="type == 'checkbox'" :options="options" :disabled="disabled" v-model="node" />
  <a-select v-else :options="options" :mode="(multiple) ? 'multiple' : 'default'" :disabled="disabled" v-model="node"
    :placeholder="placeholder" :allowClear="allowClear"/>

</template>
<script>
import mixins from "@/utils/mixins/model";
export default {
  mixins: [mixins],
  props: {
    type: {
      type: String,
      default() {
        return "radio";
      },
      validator(value) {
        return ["radio", "checkbox", "select"].indexOf(value) !== -1;
      },
    },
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
    callback: {
      type: Function,
      default() {
        return (item) => item;
      },
    },
    dataSource: {
      type: String,
      default() {
        return 'enum';
      },
      validator(value) {
        return ["enum", "dict"].indexOf(value) !== -1;
      },
    },
    placeholder: {
      type: String,
      default() {
        return '请选择';
      }
    },
    list: {
      type: Array,
      default() {
        return [];
      }
    },
    cascader: {
      type: Boolean,
      default() {
        return false;
      },
    },
    allowClear: {
      type: Boolean,
      default() {
        return true;
      },
    },
    cascaderValue: {
      type: [Object, String, Number, Boolean, Array],
      default() {
        return {};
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
      let { $enum, dataSource, enumName, callback, list } = this;
      if (!enumName) return list;
      if (dataSource == 'enum') {
        return $enum[enumName].filter(callback)
      } else {
        try {
          return this.$ls.get(enumName).filter(callback)
        } catch (error) {
          return [];
        }

      }
    }
  },
  methods: {
    _initValue() {
      this.node = (this.value === '') ? undefined : JSON.parse(JSON.stringify(this.value));
    },
    _emitInput(node) {
      this.$emit('input', (node === undefined) ? '' : node);
      this.$emit('change', (node === undefined) ? '' : node);
    }
  },
  watch: {
    options: {
      handler(list) {
        if (this.cascader) {
          let [one] = list.filter(item => item.value == this.cascaderValue);
          if (one) this.node = this.cascaderValue;
        }
      },
      deep: true
    }
  }
};
</script>
<style lang="less" scoped>

</style>