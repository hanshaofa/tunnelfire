<template>
  <a-drawer
    :title="title"
    :width="width"
    :closable="false"
    :visible="visible"
    @close="closeHandler"
    :bodyStyle="{ overflow: 'auto', paddingBottom: '53px' }"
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
      <a-form-model-item prop="name" label="用户姓名">
        <a-input v-model="fromData.name" placeholder="请输入用户姓名"></a-input>
      </a-form-model-item>
      <a-form-model-item prop="account" label="用户账号">
        <a-input
          v-model="fromData.account"
          placeholder="请输入用户账号"
        ></a-input>
      </a-form-model-item>
      <template v-if="!isEdit">
        <a-form-model-item prop="password" label="登录密码">
          <a-input
            v-model="fromData.password"
            placeholder="请输入登录密码"
          ></a-input>
        </a-form-model-item>
      </template>
    
      <a-form-model-item prop="roleIds" label="角色">
        <a-select
          v-model="fromData.roleIds"
          :disabled="option.isLook"
          placeholder="请选择角色"
        >
          <a-select-option v-for="d in roleList" :key="d.id">
            {{ d.name }}
          </a-select-option>
        </a-select>
      </a-form-model-item>
      <a-form-model-item prop="orgId" label="部门">
        <lk-choose
          v-model="fromData.orgId"
          :list="$ls.get(`orgListA`)"
          type="select"
          placeholder="请选择部门"
          style="width: 100%"
        >
        </lk-choose>
      </a-form-model-item>
      <a-form-model-item prop="post" label="职位">
        <lk-choose
          v-model="fromData.post"
          :list="postList"
          type="select"
          placeholder="请选择职位"
          style="width: 100%"
        >
        </lk-choose>

      </a-form-model-item>
      <a-form-model-item prop="phone" label="联系方式">
        <a-input
          v-model="fromData.phone"
          placeholder="请输入联系方式"
        ></a-input>
      </a-form-model-item>
    </a-form-model>

    <div class="drawer-footer" v-if="!option.isLook">
      <a-button :style="{ marginRight: '8px' }" @click="closeHandler">
        取消
      </a-button>
      <a-button
        type="primary"
        html-type="submit"
        @click="sureHandler"
        :disabled="option.isLook"
      >
        确定
      </a-button>
    </div>
  </a-drawer>
</template>
<script>
import mixinsDrawer from "@/utils/mixins/drawer";
import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [mixinsDrawer, fromMixins],
  props: {
    roleList: {
      type: Array,
      default() {
        return [];
      },
    },
  },
  data() {
    return {
      stockList: [],
      postList:[],

      loading: false,
      horizontalLayout: {
        labelCol: { span: 5 },
        wrapperCol: { span: 19 },
      },
      cropperOptions: {
        autoCropWidth: 298,
        autoCropHeight: 298,
      },
      rules: {
        account: {
          required: true,
          message: "请输入用户账号",
          trigger: "change",
        },
        name: { required: true, message: "请输入用户姓名", trigger: "change" },
        roleIds: { required: true, message: "请选择角色", trigger: "change" },
        orgId: { required: true, message: "请选择单位", trigger: "change" },
        password: [
          { required: true, message: "请输入登录密码", trigger: "change" },
          {
            pattern: this.$rules.passwordOne,
            message: "密码应不含有中文和空格,密码长度为6-16位!",
            trigger: "change",
          },
        ],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: "",
        account: "",
        password: "",
        name: "",
        roleIds: [],
        orgId: "",
        post: "",
        phone: "",
      },
    };
  },
  computed: {
    isEdit() {
      return !!this.option.id;
    },
    isManger() {
      return this.option.manager;
    },
  },
  methods: {
    validatePass(rule, value, callback) {
      if (value === "") {
        callback(new Error("请输入密码"));
      } else {
        if (this.fromData.password !== value) {
          callback(new Error("密码不一致"));
        }
        callback();
      }
    },
    sureHandler() {
      if (this._validate()) {
        let method = this.isEdit ? "updateUser" : "addUser";
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        params.stockIds = params.stockIds.join(",");
        if(params.roleIds){
          params.roleIds = [String(params.roleIds)];
        }
        this.$api.user[method](params)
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
      this.$api.storage
        .queryStorageList({
          current: 1,
          pageSize: 999,
        })
        .then((json) => {
          this.stockList = json.data.list;
        });

        this.$api.user.getAllPostList('POST').then(json => {
          this.postList = json.data;
        })
      let { option } = this;
      if (option.id) {
        this.$global.loadData(this.fromData, option);
        this.$api.user.queryUserInfo(option.id).then((json) => {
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