<template>
  <a-modal v-model="visible" width="520px" :maskClosable="false" :title="isEdit ? '编辑' : '新增'" @cancel="closeHandler">
    <a-form-model :model="fromData" :rules="rules" ref="form" layout="horizontal" @submit="okHandler"
      @submit.native.prevent v-bind="horizontalLayout">
      <!-- <a-form-model-item prop="code" label="角色编码">
        <a-input v-model="fromData.code" placeholder="请输入角色编码"></a-input>
      </a-form-model-item> -->
      <a-form-model-item prop="name" label="角色类别">
        <a-input v-model="fromData.name" placeholder="请输入角色类别"></a-input>
      </a-form-model-item>
      <a-form-model-item prop="des" label="描述">
        <a-textarea placeholder="请输入备注" v-model="fromData.des" />
      </a-form-model-item>
    </a-form-model>
    <div slot="footer" class="right">
      <a-button @click="closeHandler">关闭</a-button>
      <a-button type="primary" html-type="submit" @click="okHandler" :loading="loading">确定</a-button>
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
      horizontalLayout: {
        labelCol: { span: 4 },
        wrapperCol: { span: 20 },
      },
      rules: {
        code: [
          { required: true, message: "请输入角色编码", trigger: "change" },
        ],
        name: [
          { required: true, message: "请输入角色名称", trigger: "change" },
        ],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: "",
        code: "",
        name: "",
        des: ""
      }
    };
  },
  methods: {
    okHandler() {
      if (this._validate()) {
        let method = this.isEdit ? "updateRole" : "addRole";
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        this.$api.role[method](params)
          .then((json) => {
            this.loading = false;
            this.$message.success(json.msg);
            this._refreshHandler();
            if (!this.isEdit) this.$emit('auth', json.data);
            this.closeHandler();
          })
          .catch(() => {
            this.loading = false;
          });
      }
    },
    closeHandler() {
      this._clear(); //清空表单
      this.$emit("update:id", "");
      this.visible = false;
    },
    _openHandler() {
      let { id } = this;
      if (!id) return;
      this.$api.role.queryRoleInfo({ id }).then((json) => {
        this.$global.loadData(this.fromData, json.data);
      });
    },
  },
};
</script>
<style lang="less" scoped>
</style>