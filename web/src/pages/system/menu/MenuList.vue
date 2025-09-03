<template>
  <a-card :bordered="false">
    <!--工具栏-->
    <lk-toolbar :selected="selectionRows" @clear="clearSelect" class="menu-toolbar">
      <a-button type="primary" icon="plus" @click="visible = true" v-auth="`menu:add`">新增</a-button>
    </lk-toolbar>
    <!--table-->
    <lk-data-table>
      <a-table ref="table" size="middle" rowKey="id" :pagination="false" :columns="columns" :dataSource="dataSource"
        :loading="tableLoading" @change="handleTableChange">
        <template slot="type" slot-scope="text">
          {{ text | menu_type }}
        </template>

        <span slot="opt" slot-scope="text, record" v-auth="[`menu:edit`, `menu:details`, `menu:addSub`, `menu:del`]">
          <a @click="editHandler(record)" v-auth="`menu:edit`">编辑</a>
          <a-divider type="vertical" />
          <a-dropdown>
            <a class="ant-dropdown-link"> 更多
              <a-icon type="down" />
            </a>
            <a-menu slot="overlay">
              <a-menu-item v-auth="`menu:details`">
                <a href="javascript:;" @click="lookHandler(record)">详情</a>
              </a-menu-item>
              <a-menu-item v-if="record.type != 3" v-auth="`menu:addSub`">
                <a href="javascript:;" @click="addSubHandler(record)">添加下级</a>
              </a-menu-item>
              <a-menu-item v-auth="`menu:del`">
                <a-popconfirm placement="left" title="确定删除吗?" @confirm="() => deleteHandler(record.id)">
                  <a>删除</a>
                </a-popconfirm>
              </a-menu-item>
            </a-menu>
          </a-dropdown>
        </span>
      </a-table>
    </lk-data-table>
    <!--新增、编辑弹窗-->
    <edit-menu-drawer v-model="visible" :option.sync="option" :treeData="dataSource"
      :title="option.editId ? (option.isLook ? '查看' : '编辑') : '新增'" width="500" @refresh="queryList"></edit-menu-drawer>
  </a-card>
</template>
<script>
import mixins from "@/utils/mixins/table";
import editMenuDrawer from "./DrawerMenuEdit.vue";
export default {
  mixins: [mixins],
  components: { editMenuDrawer },
  data() {
    return {
      option: {
        parentId: "",
        id: "",
        isLook: false,
        type: '',
      },
      visible: false,
      columns: [
        {
          title: "菜单名称",
          dataIndex: "name",
        },
        {
          title: "菜单类型",
          dataIndex: "type",
          scopedSlots: { customRender: "type" },
        },
        {
          title: "icon",
          dataIndex: "icon",
        },
        {
          title: "组件",
          dataIndex: "component",
        },
        {
          title: "路径",
          dataIndex: "path",
        },
        {
          title: "排序",
          dataIndex: "sortNo",
        },
        {
          title: "操作",
          align: "center",
          width: 200,
          dataIndex: "id",
          scopedSlots: { customRender: "opt" },
        },
      ],
    };
  },
  methods: {
    editHandler({ id }) {
      this.visible = true;
      this.option.id = id;
    },
    addSubHandler({ id }) {
      this.visible = true;
      Object.assign(this.option, { parentId: id });
    },
    lookHandler({ id, type }) {
      this.visible = true;
      Object.assign(this.option, { id, type, isLook: true });
    },
    deleteHandler(id) {
      this.$api.menu.deleteMenu(id).then((json) => {
        this.queryList();
        this.$message.success(json.msg);
      });
    },
    queryList() {
      this.tableLoading = true;
      this.$api.menu.queryMenuList().then(json => {
        this.tableLoading = false;
        this.dataSource = json.data;
      }).catch(() => {
        this.tableLoading = false;
      });
    }
  },
  created() {
    this.queryList();//初始化列表
  }
};
</script>
<style lang="less" scoped>
.menu-toolbar {
  padding-top: 0;
}
</style>