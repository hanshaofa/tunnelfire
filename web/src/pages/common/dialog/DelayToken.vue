<template>
  <a-modal v-model="visible" :maskClosable="false" title="登录超时" width="380px" :key="modelKey" @cancel="closeHandler">
    <a-form-model :model="fromData" :rules="rules" ref="form" @submit="okHandler" @submit.native.prevent>
      <a-form-model-item prop="password">
        <a-input v-model="fromData.password" type="password" placeholder="请输入密码">
          <a-icon slot="prefix" type="lock" style="color: rgba(0, 0, 0, 0.25)" />
        </a-input>
      </a-form-model-item>
    </a-form-model>
    <div slot="footer" class="right">
      <a-button @click="cancelHandler">退出登录</a-button>
      <a-button type="primary" html-type="submit" @click="okHandler" :loading="loading">登录</a-button>
    </div>
  </a-modal>
</template>
<script>
import dialog from "@/utils/mixins/dialog";
import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [dialog, fromMixins],
  props: {
    modelKey: {
      type: [String, Number],
      default() {
        return '';
      }
    }
  },
  data() {
    return {
      loading: false,
      rules: {
        password: [
          { required: true, message: "请输入密码", trigger: "change" },
        ],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        password: "",
      }
    };
  },
  methods: {
    cancelHandler() {
      this.$bus.$emit("logout");
      this.closeHandler();
    },
    okHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        Object.assign(params, { account: sessionStorage.getItem("account") });
        //params.password = this.$auth.md5(params.password);
        params.password = params.password;
        this.loading = true;
        this.$api.common
          .reLogin(params)
          .then((json) => {
            this.loading = false;
            let { token } = json.data;
            this.$message.success(json.msg);
            sessionStorage.setItem("token", token);
            this.$bus.$emit('updateToken', token);
            this.closeHandler();
          })
          .catch((er) => {
            this.loading = false;
          });
      }
    },
    closeHandler() {
      this.visible = false;
      this._clear(); //清空表单
    },
  },
};
</script>
<style lang="less" scoped>
</style>