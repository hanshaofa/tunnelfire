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
      <a-form-model-item prop="name" label="泵房名称">
        <a-input
          v-model="fromData.name"
          placeholder="请输入泵房名称"
        ></a-input>
      </a-form-model-item>
      <a-form-model-item prop="remark" label="备注">
        <a-textarea v-model="fromData.remark" :auto-size="{ minRows: 3, maxRows: 6 }" placeholder="请输入备注" />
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
  data() {
    return {
      loading: false,
      rules: {
        name: {
          required: true,
          message: "请输入泵房名称",
          trigger: "change",
        }
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: "",
        name: "",
        remark: "",
      },
    };
  },
  computed: {
    isEdit() {
      return !!this.option.id;
    },
  },
  methods: {
    okHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        let method = this.isEdit ? "updateTunnel" : "addTunnel";
        this.$api.scene[method](params)
          .then((json) => {
            this.loading = false;
            this.$message.success("操作成功");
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
      let { option } = this;
      if (option.id) {
        this.$api.scene.queryTunnelInfo(option.id).then((json) => {
          this.$global.loadData(this.fromData, json.data);
        });
      }
    },
  },
};
</script>
<style lang="less" scoped></style>
