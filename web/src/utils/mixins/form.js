export default {
  data() {
    let {fromData} =this.$global.deepCopy(this.initData);
    return {
      rules: {},//规则对象
      fromData,//表单对象
      initFromData: {},//原始表单对象值
      //horizontal
      horizontalLayout: {
        // labelCol: { span: 6 },
        // wrapperCol: { span: 18 },
        labelCol: {
          xs: { span: 24 },
          sm: { span: 6 }
        },
        wrapperCol: {
          xs: { span: 24 },
          sm: { span: 16 }
        },
      },
      verticalLayout: {},//Vertical
    }
  },
  beforeCreate() {
    this.initData = {
      fromData: {}
    }
  },
  methods: {
    //表单ref默认form
    _validate() {
      let status = true;
      if (this.$refs.form) {
        this.$refs.form.validate((valid) => {
          status = (valid);
        });
      }
      return status;
    },
    //清空表单
    _clear() {
      let {fromData} =this.$global.deepCopy(this.initData);
      if (this.$refs.form) {
        this.$refs.form.resetFields();
        Object.assign(this, { fromData, initFromData: {} });
      }
    },
    //清空表单验证格式
    _clearValidate() {
      if (this.$refs.form) {
        this.$refs.form.clearValidate();
      }
    },
    //处理图片上传对象为路径
    _uploadChange(list, isImg = true) {
      list = list.map(item => {
        if (typeof item !== 'string') {
          let { url, name } = item;
          if (isImg) return url;
          else return { url, name }
        }
        return item;
      });
      return list;
    },
    //处理上传路径
    _dealImage(info, names) {
      if (Array.isArray(names)) {
        names.forEach(key => {
          info[key] = this._uploadChange(info[key])
        })
      } else {
        info[names] = this._uploadChange(info[names])
      }
      return info;
    },
    /**
     * 级联赋值
     * @param {*} data 
     * @param {*} times 
     */
    _cascaderLoadData(data, times = []) {
      this.initFromData = this.$global.deepCopy(data);
      this.$global.loadData(this.fromData, data, times);
    }
  }
}
