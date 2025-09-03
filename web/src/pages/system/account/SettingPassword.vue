<template>
  <a-modal v-model="visible" width="420px" :maskClosable="false" title="重新设定密码" @cancel="closeHandler">
    <a-form-model :model="fromData" :rules="rules" ref="form" layout="horizontal" @submit="okHandler"
      @submit.native.prevent v-bind="horizontalLayout">
      <a-form-model-item label="用户账号">
        <a-input v-model="row.account" placeholder="请输入用户账号" disabled></a-input>
      </a-form-model-item>
      <a-form-model-item prop="password" label="重置密码">
        <a-input v-model="fromData.password" placeholder="请输入重置密码"></a-input>
      </a-form-model-item>
      <!-- <a-form-model-item prop="confirm" label="确认密码">
        <a-input v-model="fromData.confirm" type="password" placeholder="请重新输入登录密码"></a-input>
      </a-form-model-item> -->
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
  props: {
    id: {
      type: [String, Number],
      default() {
        return '';
      }
    },
    row: {
      type: Object,
      default() {
        return {};
      }
    }
  },
  data() {
    return {
      loading: false,
      rules: {
        password: [
          { required: true, message: "请输入重置的密码", trigger: "change" },
          //{ pattern: this.$rules.password, message: "密码由8位数字、大小写字母和特殊符号组成!", trigger: "change" }
        ],
        // confirm: [
        //   { required: true, message: "请输入密码", trigger: "change" },
        //   { validator: this.validatePass, trigger: "change" }
        // ],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: '',
        password: "",
        //confirm: "",
      }
    };
  },
  methods: {
    validatePass(rule, value, callback) {
      if (value === '') {
        callback(new Error('请输入密码'));
      } else {
        if (this.fromData.password !== value) {
          callback(new Error('密码不一致'));
        }
        callback();
      }
    },
    okHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        //params.password = this.$auth.md5(params.password);
        params.password = params.password;
        //delete params.confirm;
        this.loading = true;
        this.$api.user.resetUser(params).then((json) => {
          this.loading = false;
          this._refreshHandler();
          this.closeHandler();
        }).catch(() => {
          this.loading = false;
        });
      }
    },
    closeHandler() {
      this._clear(); //清空表单
      this.$emit("update:row", {});
      this.$emit("update:id", '');
      this.visible = false;
    },
    _openHandler() {
      let { id } = this;
      if (id) {
        this.$global.loadData(this.fromData, { id });
      }
    },
  },
};
</script>
<style lang="less" scoped>
</style>