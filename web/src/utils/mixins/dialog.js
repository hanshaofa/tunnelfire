export default {
  props: {
    value: {
      type: Boolean,
      default() {
        return false;
      }
    },
    id: {
      type: [String, Number],
      default() {
        return '';
      }
    },
    option: {
      type: [String, Number, Array, Object],
      default() {
        return '';
      }
    },
    title: {
      type: String,
      default() {
        return '';
      }
    },
  },
  data() {
    return {
      visible: false,
      initOption:'',//option参数初始化值
    }
  },
  computed: {
    isEdit() {
      return !!this.id;
    }
  },
  methods: {
    //弹窗打开处理
    _openHandler() { },
    //弹窗关闭处理
    _closeHandler() { },
    //刷新回调
    _refreshHandler() {
      this.$emit('refresh');
    },
    _handleClose() {
      this.$emit("update:option", this.$global.deepCopy(this.initOption));
      this.visible = false;
    }
  },
  created(){
    this.initOption=this.$global.deepCopy(this.option);
  },
  watch: {
    value(val) {
      this.visible = val;
    },
    visible(val) {
      if (val) {
        this._openHandler();
      } else {
        this._closeHandler();
      }
      this.$emit('input', val);
      this.$emit('change', val);
    }
  }
}
