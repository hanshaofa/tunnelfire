<template>
  <div class="org-container">
    <a-row :gutter="10">
      <a-col :span="12">
        <a-card :bordered="false" :bodyStyle="{ padding: 0 }">
          <!--工具栏-->
          <lk-toolbar class="org-toolbar" :status="false">
            <!-- <a-button type="primary" @click="addTree(1)" v-auth="`org:addSub`">新增部门</a-button> -->
            <a-button type="primary" @click="addTree(3)" v-auth="`org:addSub`"
              >新增下级部门</a-button
            >
            <a-button type="primary" @click="downloadHandler"
              >模板下载</a-button
            >
            <lk-upload-import
              simple
              ghost
              :action="$api.org.importOrg"
              :param="{ parentId: this.parentId || 1}"
              @refresh="initTreeAll"
            >
            </lk-upload-import>

            <span slot="status">
              <span>当前选择：</span>
              <template v-if="selectedKeys.length > 0">
                <span>{{ selectionNode.name }}</span>
                <a class="btn-clear" @click="clearHandler">取消选择</a>
              </template>
            </span>
          </lk-toolbar>
          <!--搜索-->
          <div class="org-search-box">
            <a-input-search
              v-model="search"
              @search="onSearch"
              placeholder="请输入部门名称"
            ></a-input-search>
          </div>
          <div class="org-tree-box">
            <a-dropdown
              :trigger="[this.dropTrigger]"
              @visibleChange="dropStatus"
            >
              <span style="user-select: none">
                <a-spin tip="Loading..." :spinning="treeLoading">
                  <a-tree
                    defaultExpandAll
                    multiple
                    @select="onSelect"
                    @check="onCheck"
                    @rightClick="rightHandle"
                    :selectedKeys="selectedKeys"
                    :checkedKeys="checkedKeys"
                    :treeData="treeData"
                    :checkStrictly="checkStrictly"
                    :expandedKeys="expandedKeys"
                    :autoExpandParent="autoExpandParent"
                    @expand="onExpand"
                  />
                </a-spin>
              </span>
              <a-menu slot="overlay">
                <!-- <a-menu-item @click="addTree(3)" key="1" v-auth="`org:addSub`">添加</a-menu-item> -->
                <a-menu-item
                  @click="deleteTree"
                  key="2"
                  v-if="orgFlag && pFlag"
                  v-auth="`org:del`"
                  >删除</a-menu-item
                >
                <a-menu-item @click="closeDrop" key="3">取消</a-menu-item>
              </a-menu>
            </a-dropdown>
          </div>
          <!-- <div class="org-tree-toolbar">
            <lk-tree-choose-toolbar :checkStrictly.sync="checkStrictly" :expandedKeys.sync="expandedKeys"
              :allTreeKeys.sync="allTreeKeys" :checkedKeys.sync="checkedKeys"></lk-tree-choose-toolbar>
          </div> -->
        </a-card>
      </a-col>
      <a-col :span="12">
        <org-info
          ref="info"
          :treeData="treeData"
          :orgFlag="orgFlag"
          :parentId="parentId"
          :id.sync="selectionNode.id"
          @refresh="initTreeAll"
        >
        </org-info>
      </a-col>
    </a-row>
    <!--新增部门-->
    <org-add
      v-model="visible"
      :id.sync="orgId"
      :parentId.sync="parentId"
      :treeData="treeData"
      @refresh="initTreeAll"
    >
    </org-add>
  </div>
</template>
<script>
import orgInfo from "./info/OrgInfo.vue";
import orgAdd from "./OrgAdd.vue";
import LkTreeChooseToolbar from "../../../components/choose/LkTreeChooseToolbar.vue";
export default {
  components: { orgInfo, orgAdd, LkTreeChooseToolbar },
  data() {
    return {
      treeLoading: false,
      visible: false,
      orgId: "",
      parentId: "",
      search: "",
      treeData: [],
      dropTrigger: "",
      checkedKeys: [],
      selectedKeys: [],
      selectionNode: {},
      checkStrictly: true,
      expandedKeys: [],
      autoExpandParent: true,
      allTreeKeys: [],
      rightClickSelectedKey: "",
      orgData: [],
      orgFlag: false,
      pFlag: false,
    };
  },
  methods: {
    downloadHandler() {
      let url = this.$global.fetchApi(this.$api.org.downloadTemplate);
      window.open(url, "_blank");
    },

    clearHandler() {
      this.selectionNode = {};
      this.selectedKeys = [];
    },
    dropStatus(visible) {
      if (visible == false) {
        this.dropTrigger = "";
      }
    },
    onSelect(selectedKeys, e) {
      let record = e.node.dataRef;
      this.selectedKeys = [record.key];
      this.selectionNode = record;
      let [one] = this.orgData.filter((item) => item == this.selectionNode.id);
      this.pFlag = record.parentId ? true : false;
      this.orgFlag = one ? true : false;
      this.parentId  = this.selectionNode.id;
    },
    onCheck(checkedKeys, info) {
      if (this.checkStrictly) {
        this.checkedKeys = checkedKeys.checked;
      } else {
        this.checkedKeys = checkedKeys;
      }
    },
    rightHandle(node) {
      this.dropTrigger = "contextmenu";
      this.rightClickSelectedKey = node.node.eventKey;
    },
    onExpand(expandedKeys) {
      this.expandedKeys = expandedKeys;
      this.autoExpandParent = false;
    },
    addTree(type) {
      if (this.orgFlag) {
        if (type == 2) {
          let { id } = this.treeData[0];
          this.parentId = id;
        } else if (type == 3) {
          // this.parentId = this.rightClickSelectedKey;
          this.parentId = parseInt(this.selectedKeys);
        }
        this.visible = true;
      } else {
                
      }
    },
    deleteTree() {
      this.$confirm({
        title: "确认删除",
        content: "确定要删除此部门以及子节点数据吗?",
        onOk: () => {
          this.$api.org.deleteOrg(this.rightClickSelectedKey).then((json) => {
            this.initTreeAll();
            this.$bus.$emit("initCurOrgList");
            this.$message.success(json.msg);
          });
        },
      });
    },
    closeDrop() {
      this.clearHandler();
      this.dropTrigger = "";
    },
    initTreeAll() {
      this.treeLoading = true;
      this.$api.org
        .queryOrgAllList()
        .then((json) => {
          let { orgTree, ids } = json.data;
          this.$ls.set(`TREE_ORGTREE`, orgTree);
          let { id } = orgTree[0];
          this.treeLoading = false;
          this.treeData = orgTree;
          this.allTreeKeys = ids;
          this.parentId = id;
          this.expandedKeys = ids;
          this.initTree();
        })
        .catch(() => {
          this.treeLoading = false;
        });
    },
    initTree() {
      this.$api.org
        .queryOrgList()
        .then((json) => {
          let { orgTree, ids } = json.data;
          let temp = [];
          this.orgData = this.recursion(orgTree, temp);
          temp = null;
        })
        .catch(() => {
          this.treeLoading = false;
        });
    },
    recursion(arr, temp) {
      arr.forEach((item) => {
        temp.push(item.id);
        if (item.children) {
          this.recursion(item.children, temp);
        }
      });
      return temp;
    },
    searchTree(name) {
      this.treeLoading = true;
      this.$api.org
        .queryOrgListByName({ name })
        .then((json) => {
          this.treeLoading = false;
          this.treeData = json.data;
        })
        .catch(() => {
          this.treeLoading = false;
        });
    },
    onSearch(val) {
      if (val) {
        this.searchTree(val);
      } else this.initTreeAll();
    },
  },
  created() {
    this.initTreeAll();
  },
};
</script>
<style lang="less" scoped>
.org-container {
  .org-toolbar {
    padding: 20px 20px 0;

    /deep/ .status-box {
      margin-top: 8px;
    }
  }

  .org-search-box {
    padding: 10px 20px;
  }

  .org-tree-box {
    padding: 0 20px;
  }

  .org-tree-toolbar {
    padding: 10px 20px;
    border-top: 1px solid #e8e8e8;
  }
}
</style>