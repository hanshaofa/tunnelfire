<template>
  <a-modal v-model="visible" width="620px" :maskClosable="false" title="新增" @cancel="closeHandler">
    <a-form-model :model="fromData" :rules="rules" ref="form" layout="horizontal" @submit="okHandler"
      @submit.native.prevent v-bind="horizontalLayout">
      <a-form-model-item prop="codeType" label="编码方式">
        <a-radio-group v-model="fromData.codeType" button-style="solid">
          <a-radio-button v-for="item in $enum.MATERIAL_CODE_TYPE" :key="item.value" :value="item.value">
            {{ item.label }}
          </a-radio-button>
        </a-radio-group>
      </a-form-model-item>

      <a-form-model-item prop="code" label="部门编码" v-if="fromData.codeType == 1">
        <a-input v-model="fromData.code" placeholder="请输入部门编码">
        </a-input>
      </a-form-model-item>

      <a-form-model-item prop="name" label="部门名称">
        <a-input v-model="fromData.name" placeholder="请输入部门名称"></a-input>
      </a-form-model-item>
      <a-form-model-item prop="parentId" label="上级部门" v-if="parentId">
        <a-tree-select style="width: 100%" :dropdownStyle="{ maxHeight: '200px', overflow: 'auto' }"
          :treeData="treeData" disabled v-model="fromData.parentId" placeholder="请选择上级部门">
        </a-tree-select>
      </a-form-model-item>
      <a-form-model-item prop="remark" label="备注">
        <a-textarea v-model="fromData.remark" placeholder="请输入备注" />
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
  props: {
    treeData: {
      type: Array,
      default() {
        return [];
      },
    },
    id: {
      type: [String, Number],
      default() {
        return "";
      },
    },
    parentId: {
      type: [String, Number],
      default() {
        return "";
      },
    }
  },
  data() {
    return {
      loading: false,
      horizontalLayout: {
        labelCol: { span: 4 },
        wrapperCol: { span: 20 },
      },
      rules: {
        name: [
          { required: true, message: "请输入部门名称", trigger: "change" },
        ],
        code: [
          { required: true, message: "请输入部门编码", trigger: "change" },
        ],
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id: "",
        codeType: 1,
        code: '',
        remark: "",
        parentId: "",
        name: ""
      }
    };
  },
  methods: {
    okHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        this.$api.org.addOrg(params)
          .then((json) => {
            this.loading = false;
            this.$message.success(json.msg);
            this.$bus.$emit('initCurOrgList');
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
      this.$emit("update:id", "");
      this.$emit('update:parentId', '');
      this.visible = false;
    },
    _openHandler() {
      let { id, parentId } = this;
      if (id) {
        this.$api.org.queryOrgInfo({ id }).then((json) => {
          this.$global.loadData(this.fromData, json.data);
        });
      }
      if (parentId) {
        this.$global.loadData(this.fromData, { parentId });
      }
    },
  },
};
</script>
<style lang="less" scoped>
</style>