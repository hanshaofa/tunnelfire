export default {
  props: {
    value: {
      type: [Object, String, Number, Boolean, Array],
      default() {
        return '';
      }
    }
  },
  data() {
    return {
      node: ''
    }
  },
  methods: {
    _initValue() {
      this.node = JSON.parse(JSON.stringify(this.value));
    },
    _emitInput(node) {
      this.$emit('input', node);
      this.$emit('change', node);
    }
  },
  watch: {
    value: {
      handler() {
        if (JSON.stringify(this.node) === JSON.stringify(this.value)) return;
        this._initValue();
      },
      deep: true,
      immediate: true
    },
    node: {
      handler(node) {
        this._emitInput(node);
      },
      deep: true,
    }
  }
}
