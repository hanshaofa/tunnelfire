<template>
  <a-modal v-model="visible" :maskClosable="false" width="380px" title="修改密码" :zIndex="98" @cancel="closeHandler">
    <a-form-model :model="fromData" :rules="rules" ref="form" layout="horizontal" @submit="okHandler"
      @submit.native.prevent v-bind="horizontalLayout">
      <a-form-model-item prop="password" label="旧密码">
        <a-input v-model="fromData.password" type="password" placeholder="请输入密码"></a-input>
      </a-form-model-item>
      <a-form-model-item prop="newPassword" label="新密码">
        <a-input v-model="fromData.newPassword" type="password" placeholder="请输入密码"></a-input>
      </a-form-model-item>
      <a-form-model-item prop="confirm" label="确认密码">
        <a-input v-model="fromData.confirm" type="password" placeholder="请输入密码"></a-input>
      </a-form-model-item>
    </a-form-model>
    <div slot="footer" class="right">
      <a-button @click="closeHandler">取消</a-button>
      <a-button type="primary" @click="okHandler" :loading="loading">确定</a-button>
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
        password: [
          { required: true, message: "请输入密码", trigger: "change" },
        ],
        newPassword: [
          { required: true, message: "请输入密码", trigger: "change" },
          { pattern: this.$rules.password, message: "密码由8位数字、大小写字母和特殊符号组成!", trigger: "change" }
        ],
        confirm: [
          { required: true, message: "请输入密码", trigger: "change" },
          { validator: this.validatePass, trigger: "change" }
        ],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        password: "",
        newPassword: "",
        confirm: "",
      }
    };
  },
  methods: {
    validatePass(rule, value, callback) {
      if (value === '') {
        callback(new Error('请输入密码'));
      } else {
        if (this.fromData.newPassword !== value) {
          callback(new Error('密码不一致'));
        }
        callback();
      }
    },
    okHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        params.password = this.$auth.md5(params.password);
        params.newPassword = this.$auth.md5(params.newPassword);
        this.loading = true;
        this.$api.common
          .updatePassword(params)
          .then((json) => {
            this.loading = false;
             this.$message.success(json.msg);
              this.closeHandler();
              this.$bus.$emit("logout");
          })
          .catch((er) => {
            this.loading = false;
          });
      }
    },
    closeHandler() {
      this._clear(); //清空表单
      this.visible = false;
    },
  },
};
</script>
<style lang="less" scoped>
</style>