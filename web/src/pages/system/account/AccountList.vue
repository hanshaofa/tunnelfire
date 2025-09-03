<template>
  <a-card :bordered="false">
    <!--查询区域-->
    <lk-search
      v-model="search"
      :toggleSearch="false"
      :loading="tableLoading"
      @search="searchList"
    >
    <a-form-model-item prop="name" label="用户姓名">
          <a-input v-model="search.name" placeholder="请输入用户姓名"></a-input>
        </a-form-model-item>
        <a-form-model-item prop="account" label="用户账号">
          <a-input
            v-model="search.account"
            placeholder="请输入用户账号查询"
          ></a-input>
        </a-form-model-item>
    </lk-search>
    <!--工具栏-->
    <lk-toolbar :selected="selectionRows" :status="false" @clear="clearSelect">
      <a-button
        type="primary"
        icon="plus"
        @click="visible = true"
        
        >新建用户</a-button
      >

      <a-button type="primary" @click="downloadHandler" v-auth="`account:add`"
              >模板下载</a-button
            >
            <lk-upload-import
            v-auth="`account:add`"
              simple
              ghost
              :action="$api.user.importUser"
              @refresh="initDataTable"
            >
            </lk-upload-import>
    </lk-toolbar>
    <!--table-->
    <lk-data-table>
      <a-table
        ref="table"
        size="middle"
        rowKey="id"
        bordered
        :columns="columns"
        :dataSource="dataSource"
        :pagination="pagination"
        :loading="tableLoading"
        @change="handleTableChange"
      >
        <span slot="num" slot-scope="text, record, index">
          {{
            (pagination.current - 1) * pagination.pageSize + parseInt(index) + 1
          }}
        </span>
        <span slot="post" slot-scope="text">
          {{ getPostname(text) }}
        </span>
        <span
          slot="opt"
          slot-scope="text, record"
          v-auth="[
            `account:edit`,
            `account:details`,
            `account:reset`,
            `account:del`,
            `account:frozen`,
            `account:thaw`,
          ]"
        >
          <a @click="editHandler(record)" v-auth="`account:edit`">编辑</a>
          <a-divider type="vertical" />
          <a @click="settingHandler(record)" v-auth="`account:reset`"
            >重置密码</a
          >
          <a-divider type="vertical" />
          <a-popconfirm
            placement="left"
            title="确定删除吗?"
            @confirm="() => deleteHandler(record)"
          >
            <a v-auth="`account:del`">删除</a>
          </a-popconfirm>
        </span>
      </a-table>
    </lk-data-table>
    <!--新增、编辑弹窗-->
    <edit-account-drawer
      v-model="visible"
      :option.sync="option"
      :roleList="roleList"
      :title="option.id ? (option.isLook ? '查看' : '编辑') : '新增'"
      width="500"
      @refresh="queryList"
    >
    </edit-account-drawer>
    <!--设置登录密码弹窗-->
    <setting-passwrod
      v-model="visibleS"
      :id="row.id"
      :row.sync="row"
      @refresh="queryList"
    ></setting-passwrod>
  </a-card>
</template>
<script>
import mixins from "@/utils/mixins/table";
import editAccountDrawer from "./DrawerAccountEdit.vue";
import settingPasswrod from "./SettingPassword.vue";
export default {
  mixins: [mixins],
  components: { editAccountDrawer, settingPasswrod },
  data() {
    return {
      id: "", //编辑id
      visible: false,
      visibleS: false,
      row: {},
      postList: [],
      option: {
        id: "",
        isLook: false,
      },
      search: {
        account: "",
        gender: "",
        keyword: "",
        name: "",
        org: "",
      },
      roleList: [],
      fetch: this.$api.user.queryUserList,
      columns: [
        {
          title: "序号",
          key: "rowIndex",
          width: 100,
          align: "center",
          scopedSlots: { customRender: "num" },
        },
        {
          title: "用户姓名",
          align: "center",
          dataIndex: "name",
          sorter: true,
        },
        {
          title: "用户账号",
          align: "center",
          dataIndex: "account",
          sorter: true,
        },
        // {
        //   title: '登录密码',
        //   align: "center",
        //   dataIndex: 'password',
        //   width: 120
        // },
        {
          title: "角色",
          align: "center",
          dataIndex: "roles",
        },
        {
          title: "部门",
          align: "center",
          dataIndex: "orgName",
        },
        {
          title: "职位",
          align: "center",
          dataIndex: "post",
          scopedSlots: { customRender: "post" },
          // sorter: true,
        },
        // {
        //   title: "关联仓库",
        //   align: "center",
        //   dataIndex: "stockName",
        // },
        {
          title: "联系方式",
          align: "center",
          dataIndex: "phone",
          // sorter: true,
        },
        {
          title: "操作",
          dataIndex: "opt",
          scopedSlots: { customRender: "opt" },
          align: "center",
          width: 200,
        },
      ],
    };
  },
  methods: {
    downloadHandler() {
      let url = this.$global.fetchApi(this.$api.user.downloadTemplate);
      window.open(url, "_blank");
    },

    getPostname(e) {
      for (let item of this.postList) {
        if (item.value == e) {
          return item.label;
        }
      }
    },
    lookHandler({ id }) {
      this.visible = true;
      Object.assign(this.option, { id, isLook: true });
    },
    editHandler({ id }) {
      this.visible = true;
      Object.assign(this.option, { id });
    },
    deleteHandler({ id }) {
      this.$api.user.deleteUser(id).then((json) => {
        this.searchList();
        this.$message.success(json.msg);
      });
    },
    settingHandler(row) {
      this.visibleS = true;
      this.row = row;
    },
    intiDict() {
      this.$api.role
        .queryRoleList({ current: 1, pageSize: 9999 })
        .then((json) => {
          this.roleList = json.data.list;
        });
      this.$api.user.getAllPostList("POST").then((json) => {
        this.postList = json.data;
      });
    },
  },
  created() {
    this.initDataTable(); //初始化表格
    this.intiDict(); //初始化字典
  },
};
</script>
<style lang="less" scoped>
</style>