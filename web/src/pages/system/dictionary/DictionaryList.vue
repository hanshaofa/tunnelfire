<template>
  <a-card :bordered="false">
    <!--查询区域-->
    <lk-search v-model="search" :toggleSearch="false" :loading="tableLoading" @search="searchList">
      <a-form-model-item prop="name" label="字典名称">
        <a-input v-model="search.name" placeholder="请输入字典名称"></a-input>
      </a-form-model-item>
      <a-form-model-item prop="code" label="字典编号">
        <a-input v-model="search.code" placeholder="请输入字典编号"></a-input>
      </a-form-model-item>
    </lk-search>
    <!--工具栏-->
    <lk-toolbar :selected="selectionRows" :status="false" @clear="clearSelect">
      <a-button type="primary" icon="plus" @click="visible = true" v-auth="`dict:add`">添加</a-button>
    </lk-toolbar>
    <!--table-->
    <lk-data-table>
      <a-table ref="table" size="middle" rowKey="id" :columns="columns" :dataSource="dataSource"
        :pagination="pagination" :loading="tableLoading" @change="handleTableChange">
        <span slot="opt" slot-scope="text, record" v-auth="[`dict:edit`, `dict:item`, `dict:del`]">
          <a @click="editHandler(record)" v-auth="`dict:edit`">
            <a-icon type="edit" />
            编辑
          </a>
          <a-divider type="vertical" />
          <a @click="settingHandler(record)" v-auth="`dict:item`">
            <a-icon type="setting" /> 字典配置
          </a>
          <a-divider type="vertical" />
          <a-popconfirm placement="left" title="确定删除吗?" @confirm="() => deleteHandler(record.id)" v-auth="`dict:del`">
            <a>删除</a>
          </a-popconfirm>
        </span>
      </a-table>
    </lk-data-table>
    <!--自定义分页区域-->
    <lk-footer v-model="pagination" @change="queryList" v-if="false"></lk-footer>
    <!--新增、编辑弹窗-->
    <edit-dictionary v-model="visible" :id.sync="editId" @refresh="queryList"></edit-dictionary>
    <!--字典列表-->
    <drawer-list v-model="visibleL" :option.sync="pid" width="600px" title="字典列表"></drawer-list>
  </a-card>
</template>
<script>
import mixins from "@/utils/mixins/table";
import editDictionary from "./DictionaryEdit.vue";
import drawerList from "./drawer/DrawerList.vue";
export default {
  mixins: [mixins],
  components: { editDictionary, drawerList },
  data() {
    return {
      editId: "", //编辑id
      pid: "", //设置id
      visible: false,
      visibleL: false,
      search: {
        keyword: "",
        code: "",
        name: "",
      },
      fetch: this.$api.dict.queryDictList,
      columns: [
        {
          title: "序号",
          dataIndex: "",
          key: "rowIndex",
          width: 120,
          align: "center",
          customRender: function (t, r, index) {
            return parseInt(index) + 1;
          },
        },
        {
          title: "字典名称",
          dataIndex: "name",
          sorter: true,
        },
        {
          title: "字典编号",
          dataIndex: "code",
        },
        {
          title: "描述",
          dataIndex: "des",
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
    editHandler(row) {
      this.visible = true;
      this.editId = row.id;
    },
    settingHandler(row) {
      this.visibleL = true;
      this.pid = row.id;
    },
    deleteHandler(id) {
      this.$api.dict.deleteDict({ id }).then((json) => {
        this.$bus.$emit('initDictData');
        this.searchList();
        this.$message.success(json.msg);
      });
    },
  },
  created() {
    this.initDataTable();//初始化表格
  }
};
</script>
<style lang="less" scoped>
</style>