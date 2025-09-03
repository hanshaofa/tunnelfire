<template>
  <div>
    <a-drawer :title="title" :width="width" :closable="false" :visible="visible" @close="closeHandler">
      <a-form-model :model="fromData" :rules="rules" ref="form" layout="horizontal" @submit="sureHandler"
        @submit.native.prevent v-bind="horizontalLayout">
        <a-form-model-item prop="type" label="菜单类型">
          <lk-choose v-model="fromData.type" enumName="MENU_TYPE" @change="typeChange"></lk-choose>
        </a-form-model-item>
        <template v-if="fromData.type < 3">
          <a-form-model-item prop="name" label="菜单名称">
            <a-input v-model="fromData.name" placeholder="请输入菜单名称"></a-input>
          </a-form-model-item>
          <a-form-model-item prop="parentId" v-if="fromData.type != 1" label="上级菜单">
            <a-tree-select style="width: 100%" :dropdownStyle="{ maxHeight: '200px', overflow: 'auto' }"
              :treeData="treeData" :disabled="option.isLook" v-model="fromData.parentId" placeholder="请选择父级菜单">
            </a-tree-select>
          </a-form-model-item>
          <a-form-model-item prop="path" label="菜单路径">
            <a-input v-model="fromData.path" placeholder="请输入菜单路径"></a-input>
          </a-form-model-item>
          <a-form-model-item prop="component" label="前端组件">
            <a-input v-model="fromData.component" placeholder="请输入前端组件"></a-input>
          </a-form-model-item>
          <a-form-model-item prop="redirect" label="默认跳转地址">
            <a-input v-model="fromData.redirect" placeholder="请输入默认跳转地址"></a-input>
          </a-form-model-item>
          <a-form-model-item prop="icon" label="菜单图标">
            <a-input placeholder="点击选择图标" v-model="fromData.icon">
              <a-icon slot="addonAfter" type="setting" @click="visibleI = true" />
            </a-input>
          </a-form-model-item>
          <a-form-model-item label="排序值" prop="sortNo">
            <a-input-number v-model="fromData.sortNo" :min="1" :max="9999" />
          </a-form-model-item>
          <a-form-model-item label="隐藏路由" prop="hidden">
            <a-switch v-model="fromData.hidden" checked-children="是" un-checked-children="否" />
          </a-form-model-item>
          <a-form-model-item label="是否路由菜单" prop="route">
            <a-switch v-model="fromData.route" checked-children="是" un-checked-children="否" />
          </a-form-model-item>
          <a-form-model-item label="是否缓存路由" prop="keepAlive">
            <a-switch v-model="fromData.keepAlive" checked-children="是" un-checked-children="否" />
          </a-form-model-item>
        </template>
        <template v-else>
          <a-form-model-item prop="name" label="按钮/权限">
            <a-input v-model="fromData.name" placeholder="请输入按钮/权限名称"></a-input>
          </a-form-model-item>
          <a-form-model-item prop="parentId" label="上级菜单">
            <a-tree-select style="width: 100%" :dropdownStyle="{ maxHeight: '200px', overflow: 'auto' }"
              :treeData="treeData" :disabled="option.isLook" v-model="fromData.parentId" placeholder="请选择父级菜单">
            </a-tree-select>
          </a-form-model-item>
          <a-form-model-item prop="grand" label="授权标识">
            <a-input placeholder="请输入授权标识, 如: menu:add" v-model="fromData.grand" />
          </a-form-model-item>
          <a-form-model-item prop="status" label="状态">
            <lk-choose v-model="fromData.status" enumName="PERMS_STATUS"></lk-choose>
          </a-form-model-item>
        </template>
      </a-form-model>

      <div class="drawer-footer" v-if="!option.isLook">
        <a-button :style="{ marginRight: '8px' }" @click="closeHandler">
          取消
        </a-button>
        <a-button type="primary" html-type="submit" @click="sureHandler">
          确定
        </a-button>
      </div>
    </a-drawer>
    <!--图标选择-->
    <lk-icon v-model="visibleI" :icon.sync="fromData.icon"></lk-icon>
  </div>
</template>
<script>
import mixinsDrawer from "@/utils/mixins/drawer";
import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [mixinsDrawer, fromMixins],
  props: {
    treeData: {
      type: Array,
      default() {
        return [];
      },
    },
  },
  data() {
    return {
      visibleI: false,
      loading: false,
      horizontalLayout: {
        labelCol: { span: 5 },
        wrapperCol: { span: 19 },
      },
      rules: {
        name: { required: true, message: "请输入菜单名称", trigger: "change" },
        parentId: { required: true, message: "请选择上级菜单", trigger: "change" },
        path: { required: true, message: "请输入菜单路径", trigger: "change" },
        component: { required: true, message: "请输入前端组件", trigger: "change" },
        grand: { required: true, message: "请输入授权标识", trigger: "change" },
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: "",
        type: '1', //1.一级菜单 2.子菜单 3.按钮/权限
        name: "", //菜单名称
        parentId: '', //上级菜单
        path: "", //路径
        component: "", //前端组件
        redirect: "", //默认跳转地址
        icon: "", //菜单图标
        sortNo: "",
        hidden: false, //隐藏路由 1.是 0.否
        keepAlive: false, //是否缓存路由 1.是 0.否
        route: false,//是否路由菜单  1.是 0.否
        grand: "", //授权标识
        status: '1', //授权状态 1有效 0无效
      }
    };
  },
  methods: {
    isEdit() {
      return !!this.option.id;
    },
    typeChange(type) {
      let msg = type == 3 ? "按钮/权限名称" : "菜单名称";
      this.rules.name.message = `请输入${msg}`;
      this._clearValidate();
    },
    sureHandler() {
      if (this._validate()) {
        let method = this.isEdit() ? "updateMenu" : "addMenu";
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        this.$api.menu[method](params)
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
        this.$global.loadData(this.fromData, option);
        this.$api.menu.queryMenuInfo({ id: option.id }).then((json) => {
          this.$global.loadData(this.fromData, json.data);
        });
      }
      if (option.parentId) {
        this.$global.loadData(this.fromData, option);
        this.fromData.type = '2';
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