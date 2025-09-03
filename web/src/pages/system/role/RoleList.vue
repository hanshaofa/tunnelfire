<template>
  <a-card :bordered="false">
    <!--工具栏-->
    <lk-toolbar :selected="selectionRows" :status="false" @clear="clearSelect">
      <a-button type="primary" icon="plus" @click="visible = true" v-auth="`role:add`">新建角色</a-button>
      <!-- <a-button type="primary" icon="plus">导出</a-button>
      <a-button type="primary" icon="plus">导入</a-button> -->
    </lk-toolbar>
    <!--table-->
    <lk-data-table>
      <a-table ref="table" size="middle" rowKey="id" :columns="columns" :dataSource="dataSource"
        :pagination="pagination" :loading="tableLoading" @change="handleTableChange" bordered>
        <span slot="num" slot-scope="text, record, index">
          {{(pagination.current - 1)*pagination.pageSize + parseInt(index) + 1}}
        </span>
        <template slot="time" slot-scope="text,record">
          {{ text | format }}
        </template>
        <span slot="opt" slot-scope="text, record" v-if="!record.isPre" v-auth="[`role:edit`, `role:auth`, `role:del`]">
          <a @click="editHandler(record)" v-auth="`role:edit`">
            <a-icon type="edit" />
            编辑
          </a>
          <a-divider type="vertical" />
          <a @click="authHandler(record)" v-auth="`role:auth`">
            <a-icon type="setting" /> 授权
          </a>
          <a-divider type="vertical" />
          <a-popconfirm placement="left" title="确定删除吗?" @confirm="() => deleteHandler(record.id)" v-auth="`role:del`"
            v-if="!record.isPre">
            <a>删除</a>
          </a-popconfirm>
        </span>
      </a-table>
    </lk-data-table>
    <!--新增、编辑弹窗-->
    <edit-role v-model="visible" :id.sync="id" @refresh="queryList" @auth="authHandler"></edit-role>
    <!--角色授权-->
    <auth-role v-model="visibleA" :option.sync="option" title="角色权限配置" width="500" @refresh="queryList"></auth-role>
  </a-card>
</template>
<script>
import mixins from "@/utils/mixins/table";
import editRole from "./RoleEdit.vue";
import authRole from "./DrawerRoleAuth.vue";
export default {
  mixins: [mixins],
  components: { editRole, authRole },
  data() {
    return {
      id: "", //编辑id
      visible: false,
      visibleA: false,
      search: {
        name: "",
        org: ''
      },
      option: {
        id: '',
        isPre: false
      },
      fetch: this.$api.role.queryRoleList,
      columns: [
        {
          title: "序号",
          key: "rowIndex",
          width: 100,
          align: "center",
          scopedSlots: { customRender: 'num' }
        },
        // {
        //   title: "角色编码",
        //   dataIndex: "code",
        // },
        {
          title: "角色类别",
          dataIndex: "name",
          align: "center",
          sorter: true
        },
        {
          title: "创建时间",
          dataIndex: "createTime",
          scopedSlots: { customRender: "time" },
          align: "center",
          sorter: true
        },
        {
          title: "操作",
          align: "center",
          width: 230,
          dataIndex: "id",
          scopedSlots: { customRender: "opt" },
        },
      ],
    };
  },
  methods: {
    authHandler({ id, isPre }) {
      this.visibleA = true;
      Object.assign(this.option, { id, isPre })
    },
    editHandler({ id }) {
      this.visible = true;
      this.id = id;
    },
    deleteHandler(id) {
      this.$api.role.deleteRole(id).then((json) => {
        this.searchList();
        this.$message.success(json.msg);
      });
    },
  },
  created() {
    this.initDataTable(); //初始化表格
  },
};
</script>
<style lang="less" scoped>

</style>