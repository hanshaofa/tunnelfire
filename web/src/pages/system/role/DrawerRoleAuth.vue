<template>
  <div>
    <a-drawer :title="title" :width="width" :closable="false" :visible="visible" @close="closeHandler">
      <div class="tree-box">
        <div class="tree-box-header">所拥有的权限:</div>
        <a-tree checkable @check="onCheck" :checkedKeys="checkedKeys" :treeData="treeData" @expand="onExpand"
          @select="onTreeNodeSelect" :selectedKeys="selectedKeys" :expandedKeys="expandedKeys"
          :checkStrictly="checkStrictly">
          <span slot="hasDatarule" slot-scope="{ slotTitle, ruleFlag }">
            {{ slotTitle
            }}<a-icon v-if="ruleFlag" type="align-left" style="margin-left: 5px; color: red"></a-icon>
          </span>
        </a-tree>
      </div>
      <div class="drawer-footer flex-layout" v-if="!option.isPre">
        <div class="left">
          <lk-tree-choose-toolbar :checkStrictly.sync="checkStrictly" :expandedKeys.sync="expandedKeys"
            :allTreeKeys.sync="allTreeKeys" :checkedKeys.sync="checkedKeys" v-if="false"></lk-tree-choose-toolbar>
          <a-button @click="allCheckHandler">{{ (isAllCheck) ? '取消全选' : '全选' }}</a-button>
        </div>
        <div class="flex-item right">
          <a-popconfirm placement="left" title="确定放弃编辑？" @confirm="closeHandler" okText="确定" cancelText="取消">
            <a-button>取消</a-button>
          </a-popconfirm>
          <a-button @click="sureHandler(false)" type="primary" :loading="loading" ghost>仅保存
          </a-button>
          <a-button @click="sureHandler(true)" type="primary" :loading="loading">保存并关闭</a-button>
        </div>
      </div>
    </a-drawer>
  </div>
</template>
<script>
import mixinsDrawer from "@/utils/mixins/drawer";
import LkTreeChoose from "../../../components/choose/LkTreeChooseToolbar.vue";
import LkTreeChooseToolbar from "../../../components/choose/LkTreeChooseToolbar.vue";
export default {
  components: { LkTreeChoose, LkTreeChooseToolbar },
  mixins: [mixinsDrawer],
  data() {
    return {
      treeLoading: false,
      checkedKeys: [],
      expandedKeys: [],
      allTreeKeys: [],
      autoExpandParent: true,
      checkStrictly: false,
      loading: false,
      selectedKeys: [],
      treeData: [],
      isAllCheck: false,
      halfCheckedKeys: []
    };
  },
  methods: {
    allCheckHandler() {
      this.isAllCheck = !this.isAllCheck;
      this.checkedKeys = (this.isAllCheck) ? this.allTreeKeys : [];
    },
    sureHandler(status) {
      let { option, checkedKeys, halfCheckedKeys } = this;
      let permissionIds = [...new Set(checkedKeys.concat(halfCheckedKeys))];
      let params = { roleId: option.id, permissionIds };
      this.loading = true;
      this.$api.role.saveRoleAndPermission(params)
        .then((json) => {
          this.loading = false;
          this.$message.success(json.msg);
          this._refreshHandler();
          if (status) this.closeHandler();
        })
        .catch(() => {
          this.loading = false;
        });
    },
    closeHandler() {
      this.isAllCheck = false;
      this.halfCheckedKeys=[];
      this._handleClose();
    },
    _openHandler() {
      let { option } = this;
      if (!option.id) return;
      this.initTree().then(() => {
        this.$api.role.queryPermissionByRoleId(option.id).then((json) => {
          this.checkedKeys = this.echoHalfCheckedKeys([...new Set(json.data)], this.treeData);
          this.expandedKeys = this.allTreeKeys
        });
      });
    },
    echoHalfCheckedKeys(checked, list) {
      let { arrHasOtherArr, queryChildrenAll } = this;
      list.filter(item => !!item.children).forEach(item => {
        if (item.children) {
          let allChildren = queryChildrenAll(item.children, []);
          let isExist = checked.includes(item.id);
          let isContain = arrHasOtherArr(checked, allChildren);
          if (isExist && !isContain) {
            this.halfCheckedKeys.push(item.id);
            checked = checked.filter(key => key !== item.id);
          }
          checked = this.echoHalfCheckedKeys(checked, item.children);
        }
      });
      return checked;
    },
    queryChildrenAll(children, all) {
      children.forEach(item => {
        all.push(item.id);
        if (item.children) {
          this.queryChildrenAll(item.children, all);
        }
      });
      return all;
    },
    arrHasOtherArr(arr, arr1) {
      return arr1.every(item => arr.includes(item))
    },
    onTreeNodeSelect(id) {
      if (id && id.length > 0) {
        this.selectedKeys = id;
      }
    },
    onCheck(o, ev) {
      this.halfCheckedKeys = ev.halfCheckedKeys;
      if (this.checkStrictly) {
        this.checkedKeys = o.checked;
      } else {
        this.checkedKeys = o;
      }
    },
    onExpand(expandedKeys) {
      this.expandedKeys = expandedKeys;
      this.autoExpandParent = false;
    },
    initTree() {
      this.treeLoading = true;
      return this.$api.menu.queryMenuInfoByUser().then(json => {
        let { menuTree, ids } = json.data;
        this.treeLoading = false;
        this.treeData = menuTree;
        this.allTreeKeys = [...new Set(ids)];
      }).catch(() => {
        this.treeLoading = false;
      });
    }
  }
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

.tree-box {
  padding-bottom: 50px;
}
</style>