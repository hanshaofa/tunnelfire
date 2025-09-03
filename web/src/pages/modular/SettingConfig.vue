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
      @submit="okHandler"
      @submit.native.prevent
      v-bind="horizontalLayout"
    >
      <a-form-model-item label="s7地址" prop="s7Address">
        <a-input v-model="fromData.s7Address" placeholder="请输入"></a-input>
      </a-form-model-item>
      <a-form-model-item label="数据名称" prop="dataName">
        <a-input v-model="fromData.dataName" placeholder="请输入"></a-input>
      </a-form-model-item>
      <a-form-model-item label="数据类型" prop="dataType">
        <lk-choose
          v-model="fromData.dataType"
          :list="$ls.get('DATA_TYPE')"
          type="select"
          style="width: 100%"
          placeholder="请选择"
        >
        </lk-choose>
      </a-form-model-item>
      <a-form-model-item label="数据长度" prop="dataLength">
        <a-input v-model="fromData.dataLength" placeholder="请输入"></a-input>
      </a-form-model-item>
      <a-form-model-item label="备注" prop="remark">
        <a-textarea v-model="fromData.remark" placeholder="请输入"   :auto-size="{ minRows: 3, maxRows: 6 }"></a-textarea>
      </a-form-model-item>
    </a-form-model>
    <div slot="footer" class="right">
      <a-button @click="closeHandler">取消</a-button>
      <a-button type="primary" @click="okHandler" :loading="loading"
        >确定</a-button
      >
    </div>
  </a-modal>
</template>
<script>
import dialog from "@/utils/mixins/dialog";
import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [dialog, fromMixins],
  props: {
    id: {
      type: [String, Number],
      default() {
        return "";
      },
    },
    modelId: {
      type: [String, Number],
      default() {
        return "";
      },
    },
  },
  data() {
    return {
      loading: false,
      rules: {
        dataType: {
          required: true,
          message: "请选择数据类型",
          trigger: "change",
        },
        dataName: {
          required: true,
          message: "请输入数据名称",
          trigger: "change",
        },
        dataLength: {
          required: true,
          message: "请输入数据长度",
          trigger: "change",
        },
        s7Address: {
          required: true,
          message: "请输入s7地址",
          trigger: "change",
        },
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id:"",
        modelId: "",
        s7Address: "",
        dataType: "",
        dataName: "",
        dataLength: "",
        remark: "",
      },
    };
  },
  computed: {
    isEdit() {
      return !!this.id;
    },
  },
  methods: {
    okHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        let method = this.isEdit ? "updateConfig" : "addConfig";
        params.modelId = this.modelId;
        this.$api.modules[method](params)
          .then((json) => {
            this.loading = false;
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
      this.visible = false;
    },
    _openHandler() {
      let { id } = this;
      if (id) {
        this.$api.modules.queryConfigInfo(id).then((json) => {
          this.$global.loadData(this.fromData, json.data);
        });
      }
    },
  },
};
</script>
<style lang="less" scoped></style>
