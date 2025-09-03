<template>
  <div class="page-container flex-layout">
    <a-card class="login-box" style="width: 380px">
      <div slot="title" class="center">智慧隧道消防系统</div>
      <a-form-model :model="fromData" :rules="rules" @submit="handleSubmit" @submit.native.prevent>
        <a-form-model-item prop="account">
          <a-input v-model="fromData.account" placeholder="请输入用户名">
            <a-icon slot="prefix" type="user" style="color: rgba(0, 0, 0, 0.25)" />
          </a-input>
        </a-form-model-item>
        <a-form-model-item prop="password">
          <a-input v-model="fromData.password" type="password" placeholder="请输入密码">
            <a-icon slot="prefix" type="lock" style="color: rgba(0, 0, 0, 0.25)" />
          </a-input>
        </a-form-model-item>
        <a-checkbox @change="onChange" :checked="checked">记住密码</a-checkbox>
        <a-form-model-item>
          <a-button type="primary" html-type="submit" :loading="loading" block
            :disabled="fromData.user === '' || fromData.password === ''">
            登录
          </a-button>
        </a-form-model-item>
      </a-form-model>
    </a-card>
  </div>
</template>
<script>
import mixins from "@/utils/mixins/form";
import { addRouter } from '../router';
export default {
  mixins: [mixins],
  data() {
    return {
      checked: false,
      base64: "",
      loading: false,
      spinning: false,
      rules: {
        account: [{ required: true, message: "请输入账号", trigger: "change" }],
        password: [
          { required: true, message: "请输入密码", trigger: "change" },
        ],
        code: [{ required: true, message: "请输入验证码", trigger: "change" }],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        account: "",
        password: "",
        code: "",
        key: "",
      },
    };
  },
  mounted() {
    let account = localStorage.getItem("account");
    if (account) {
      this.fromData.account = localStorage.getItem("account");
      this.fromData.password = localStorage.getItem("password");
      this.checked = true;
    }
  },
  methods: {
    onChange(e) {
      this.checked = e.target.checked
    },
    handleSubmit(e) {
      if (this._validate()) {
        if (this.checked) {
          localStorage.setItem("account", this.fromData.account);
          localStorage.setItem("password", this.fromData.password);
        } else {
          localStorage.removeItem("account");
          localStorage.removeItem("password");
        }
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        this.$api.common
          .login(params)
          .then((json) => {
            this.loading = false;
            let { token,sysUser } = json.data;
            sessionStorage.setItem("account", params.account);
            sessionStorage.setItem("token", token);
            sessionStorage.setItem("userId", sysUser.id);
            this.initUserInfo();
            addRouter(Vue.ls.get('MENU'));
          })
          .catch(() => {
            this.loading = false;
          });
      }
    },
    initUserInfo() {
      this.spinning = true;
      this.$api.dict.queryAllDict().then((json) => {
        this.spinning = false;
        if (json.data) {
          Object.keys(json.data).forEach((key) => {
            this.$ls.set(key, json.data[key]);
          });
        }
        this.$router.push("/monitor");
      }).catch(() => {
        this.spinning = false;
      })
    }
  }
};
</script>
<style lang="less" scoped>
.page-container {
  height: 100%;
  align-items: center;
  justify-content: center;
  background: url("../../static/images/login.jpg") no-repeat;
  background-size: cover;
  background-position: bottom;

  .login-box {
    width: 280px;
    border-radius: 6px;
    margin-left: -1100px;

    .center {
      color: #3CA1F9;
      font-size: 25px;
      font-weight: bold;
    }

    .code-item {
      align-items: center;

      .code-input {
        width: 100%;
      }

      .img-item img {
        height: 32px;
        padding-left: 10px;
      }
    }

    /deep/ .ant-card-head {
      border-bottom: none;
    }
  }
}
</style>