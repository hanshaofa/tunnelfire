<template>
  <div>
    <a-drawer :title="title" :width="width" :closable="false" :visible="visible" @close="closeHandler">
      <a-form-model :model="fromData" :rules="rules" ref="form" layout="horizontal" @submit="sureHandler"
        @submit.native.prevent v-bind="horizontalLayout">
        <a-form-model-item prop="text" label="名称">
          <a-input v-model="fromData.text" placeholder="请输入名称"></a-input>
        </a-form-model-item>
        <a-form-model-item prop="value" label="数据值">
          <a-input v-model="fromData.value" placeholder="请输入数据值"></a-input>
        </a-form-model-item>
        <a-form-model-item label="描述" prop="des">
          <a-input v-model="fromData.des"></a-input>
        </a-form-model-item>
        <a-form-model-item label="排序值" prop="sort">
          <a-input-number v-model="fromData.sort" :min="1" :max="9999" class="number-item" />值越小越靠前
        </a-form-model-item>
        <a-form-model-item label="是否启用" prop="status">
          <a-switch v-model="fromData.status" checked-children="启用" un-checked-children="禁用" />
        </a-form-model-item>
      </a-form-model>
      <div class="drawer-footer">
        <a-button :style="{ marginRight: '8px' }" @click="closeHandler">
          取消
        </a-button>
        <a-button type="primary" html-type="submit" @click="sureHandler">
          确定
        </a-button>
      </div>
    </a-drawer>
  </div>
</template>
<script>
import mixinsDrawer from "@/utils/mixins/drawer";
import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [mixinsDrawer, fromMixins],
  props: {
    pid: {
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
        text: [
          { required: true, message: "请输入字典名称", trigger: "change" },
        ],
        value: [
          { required: true, message: "请输入字典编码", trigger: "change" },
        ],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: "",
        text: "",
        value: "",
        des: "",
        sort: "",
        status: true,
        dictId: "",
      }
    };
  },
  methods: {
    isEdit() {
      return !!this.option;
    },
    sureHandler() {
      if (this._validate()) {
        let method = this.isEdit() ? "updateDictItem" : "addDictItem";
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        this.$api.dict[method](params)
          .then((json) => {
            this.loading = false;
            this.$message.success(json.msg);
            this.$bus.$emit('initDictData');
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
      this.$emit("update:option", "");
      this._handleClose();
    },
    _openHandler() {
      let { option, pid } = this;
      if (pid) this.fromData["dictId"] = pid;
      if (option) {
        this.fromData["id"] = option;
        this.$api.dict.queryDictItemInfo({ id: option }).then((json) => {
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