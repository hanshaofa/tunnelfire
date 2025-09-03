<template>
  <a-modal
    v-model="visible"
    width="580px"
    :maskClosable="false"
    :title="title"
    @cancel="closeHandler"
  >
    <a-form-model
      :model="fromData"
      :rules="rules"
      ref="form"
      layout="horizontal"
      @submit="sureHandler"
      @submit.native.prevent
      v-bind="horizontalLayout"
    >
      <a-form-model-item prop="plcName" label="PLC名称">
        <a-input v-model="fromData.plcName" placeholder="请输入"></a-input>
      </a-form-model-item>
      <a-form-model-item prop="plcType" label="PLC类型">
        <lk-choose
          v-model="fromData.plcType"
          :list="$ls.get('PLC_TYPE')"
          type="select"
          style="width: 100%"
          placeholder="请选择"
        >
        </lk-choose>
      </a-form-model-item>

        <a-form-model-item prop="status" label="PLC状态">
          <lk-choose v-model="fromData.status" type="select"  style="width: 100%" enumName="PLC_STATUS"></lk-choose>
        </a-form-model-item>
        <a-form-model-item prop="remark" label="备注">
          <a-textarea
            v-model="fromData.remark"
            placeholder="请输入"
            :auto-size="{ minRows: 3, maxRows: 6 }"
          ></a-textarea>
        </a-form-model-item>
    </a-form-model>


    <div slot="footer" class="right">
      <a-button @click="closeHandler">取消</a-button>
      <a-button type="primary" @click="sureHandler" :loading="loading"
        >确定</a-button
      >
    </div>
  </a-modal>
</template>
<script>
import dialog from "@/utils/mixins/dialog";

import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [ fromMixins,dialog],
  data() {
    return {
      loading: false,
      horizontalLayout: {
        labelCol: { span: 5 },
        wrapperCol: { span: 19 },
      },
      rules: {
        plcType: {
          required: true,
          message: "请选择PLC类型",
          trigger: "change",
        },
        plcName: { required: true, message: "请输入PLC名称", trigger: "change" },
        status: { required: true, message: "请选择PLC状态", trigger: "change" },
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: "",
        status:"",
        plcName: "",
        plcType:"",
        remark:""
      },
    };
  },
  computed: {
    isEdit() {
      return !!this.option.id;
    },
  },
  methods: {
    sureHandler() {
      if (this._validate()) {
        let method = this.isEdit ? "updateModules" : "addModules";
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        if (params.creationDate) {
          params.creationDate = new Date(params.creationDate).getTime();
        }
        this.$api.modules[method](params)
          .then((json) => {
            this.loading = false;
            this.$message.success(json.msg);
            this._refreshHandler();
            this.closeHandler();
          })
          .catch(() => {
            this.loading = false;
          });
      }
    },
    closeHandler() {
      this._clear(); //清空表单
      this._handleClose();
    },
    _openHandler() {
      let { option } = this;
      if (option.id) {
        this.$api.modules.queryModulesInfo(option.id).then((json) => {
          this.$global.loadData(this.fromData, json.data);
        });
      }
    },
  },
};
</script>
<style lang="less" scoped>
.drawer-footer {
  position: absolute;
  right: 0;
  bottom: 0;
  width: 100%;
  border-top: 1px solid #e9e9e9;
  padding: 10px 16px;
  background: #fff;
  text-align: right;
  z-index: 1;
}

.number-item {
  margin-right: 10px;
}
</style>