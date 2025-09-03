<template>
  <a-form-model ref="form" class="basic-info-container" :model="fromData" :rules="rules" @submit="sureHandler"
    @submit.native.prevent v-bind="horizontalLayout">
    <a-form-model-item prop="code" label="部门编码">
      <a-input v-model="fromData.code" placeholder="请输入部门编码"></a-input>
    </a-form-model-item>
    <a-form-model-item prop="name" label="部门名称">
      <a-input v-model="fromData.name" placeholder="请输入部门名称"></a-input>
    </a-form-model-item>
    <a-form-model-item prop="remark" label="备注">
      <a-textarea v-model="fromData.remark" placeholder="请输入备注" :auto-size="{ minRows: 2, maxRows: 6 }"></a-textarea>
    </a-form-model-item>
    <!-- <div class="center" v-if="id && (id == parentId)"> -->
    <div class="center" v-if="orgFlag">
      <!-- <a-button @click="_clear" icon="sync">重置</a-button> -->
      <a-button type="primary" html-type="submit" icon="form" :loading="loading" v-auth="`org:edit`">
        保存
      </a-button>
    </div>
  </a-form-model>
</template>
<script>
import mixins from "@/utils/mixins/form";
export default {
  mixins: [mixins],
  props: {
    treeData: {
      type: Array,
      default() {
        return [];
      },
    },
    orgFlag: {
      type: Boolean,
      default() {
        return false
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
        code: '',
        remark: "",
        parentId: "",
        name: ""
      }
    };
  },
  methods: {
    sureHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        this.$api.org.updateOrg(params)
          .then((json) => {
            this.loading = false;
            this.$message.success(json.msg);
            this._clear(); //清空表单
            this.$bus.$emit('initCurOrgList');
            this.$emit("refresh")
          })
          .catch(() => {
            this.loading = false;
          });
      }
    },
  },
  watch: {
    id(id) {
      if (!id) return;
      this.$api.org.queryOrgInfo({ id }).then((json) => {
        this.$global.loadData(this.fromData, json.data);
      });
    }
  }
};
</script>
<style lang="less" scoped>
.basic-info-container {
  padding: 0 10%;
}
</style>