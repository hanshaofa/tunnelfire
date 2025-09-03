<template>
  <a-card :bordered="false">
    <!--查询区域-->
    <lk-search
      v-model="search"
      :toggleSearch="true"
      :loading="tableLoading"
      @search="searchList"
    >
      <a-form-model-item prop="plcName" label="PLC名称">
        <a-input v-model="search.plcName" placeholder="请输入"></a-input>
      </a-form-model-item>
      <template slot="toggle">
        <a-form-model-item prop="plcType" label="PLC类型">
          <lk-choose
          v-model="search.plcType"
          :list="$ls.get('PLC_TYPE')"
          type="select"
          style="width: 183px"
          placeholder="请选择"
        >
        </lk-choose>
        </a-form-model-item>
        <a-form-model-item prop="status" label="状态">
          <lk-choose v-model="search.status" type="select"  style="width: 183px" enumName="PLC_STATUS"></lk-choose>
        </a-form-model-item>
      </template>
    </lk-search>
    <!--工具栏-->
    <lk-toolbar :selected="selectionRows" :status="false" @clear="clearSelect">
      <a-button type="primary" icon="plus" @click="visible = true"
        >新建PLC</a-button
      >
      <!-- <a-button type="primary" @click="downloadHandler">模板下载</a-button>
      <a-button type="primary" ghost @click="exportHandler">导出</a-button>
      <lk-upload-import
        simple
        ghost
        :action="$api.modules.importModules"
        @refresh="initDataTable"
      >
      </lk-upload-import> -->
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
        <span slot="time" slot-scope="text">
          {{text | format('yyyy-MM-dd')}}
        </span>
        <span slot="plcType" slot-scope="text">
          {{text | dict($ls.get('PLC_TYPE'))}}
        </span>
        <span slot="status" slot-scope="text">
          {{text | plc_status}}
        </span>
        <span slot="opt" slot-scope="text, record">
          <!-- <a @click="settingHandler(record)">PLC信息</a>
          <a-divider type="vertical" /> -->
          <a @click="editHandler(record)">编辑</a>
          <a-divider type="vertical" />
          <a @click="configHandler(record)">配置</a>
          <a-divider type="vertical" />
          <a-popconfirm
            placement="left"
            title="确定删除吗?"
            @confirm="() => deleteHandler(record)"
          >
            <a style="color:red">删除</a>
          </a-popconfirm>
        </span>
      </a-table>
    </lk-data-table>
    <!--新增、编辑弹窗-->
    <edit-drawer
      v-model="visible"
      :option.sync="option"
      :title="option.id ?  '编辑' : '新增'"
      width="500"
      @refresh="queryList"
    >
    </edit-drawer>

    <drawer-config-list
    v-model="visibleC"
      :option.sync="option"
      title="PLC配置"
      width="1200">
    </drawer-config-list>
  </a-card>
</template>
<script>
import mixins from "@/utils/mixins/table";
import editDrawer from "./DrawerEdit.vue";
import DrawerConfigList from "./DrawerConfigList.vue";
export default {
  mixins: [mixins],
  components: { editDrawer,DrawerConfigList },
  data() {
    return {
      id: "", //编辑id
      visible: false,
      visibleC:false,
      option: {
        id: "",
      },
      search: {
        plcType: "",
        plcName: "",
        status:""
      },
      fetch: this.$api.modules.queryModulesList,
      columns: [
        {
          title: "序号",
          key: "rowIndex",
          width: 100,
          align: "center",
          scopedSlots: { customRender: "num" },
        },
        {
          title: "PLC名称",
          align: "center",
          dataIndex: "plcName",
        },
        {
          title: "PLC类型",
          align: "center",
          dataIndex: "plcType",
          scopedSlots: { customRender: "plcType" },
        },
        {
          title: "状态",
          align: "center",
          dataIndex: "status",
          scopedSlots: { customRender: "status" },
        },
        {
          title: "备注",
          align: "center",
          dataIndex: "remark",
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
      let url = `${this.$global.fetchApi(
        this.$api.common.template("module")
      )}`;
      window.open(url, "_blank");
    },
    exportHandler() {
      let search = Object.assign({}, this.search, this.order);
      // if (this.selectedRowKeys && this.selectedRowKeys.length) {
      //   search.idStr = this.selectedRowKeys.join(",");
      // }
      let params = this.$global.exportParams(search);
      let url = `${this.$global.fetchApi(
        this.$api.modules.exportModules
      )}&${params}`;
      window.open(url, "_blank");
    },
    editHandler({ id }) {
      this.visible = true;
      Object.assign(this.option, { id });
    },
    configHandler({ id }) {
      this.visibleC = true;
      Object.assign(this.option, { id });
    },
    deleteHandler({ id }) {
      this.$api.modules.deleteModules(id).then((json) => {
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
<style lang="less" scoped></style>
