<template>
  <a-card :bordered="false">
    <!--查询区域-->
    <lk-search
      v-model="search"
      :toggleSearch="false"
      :loading="tableLoading"
      @search="searchList"
    >
      <a-form-model-item prop="name" label="泵房名称">
        <a-input v-model="search.name" placeholder="请输入"></a-input>
      </a-form-model-item>
    </lk-search>
    <!--工具栏-->
    <lk-toolbar :selected="selectionRows" :status="false" @clear="clearSelect">
      <a-button type="primary" icon="plus" @click="addHandler"
        >新建泵房</a-button
      >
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
        <span slot="plcType" slot-scope="text">
          {{ text | dict($ls.get("PLC_TYPE")) }}
        </span>
        <span slot="status" slot-scope="text">
          {{ text | plc_status }}
        </span>
        <span slot="opt" slot-scope="text, record">
          <a @click="editHandler(record)">编辑</a>
          <a-divider type="vertical" />
          <!-- <a @click="monitorHandler(record)">监控</a>
          <a-divider type="vertical" /> -->
          <a @click="configHandler(record)">配置</a>
          <a-divider type="vertical" />
          <a-popconfirm
            placement="left"
            title="确定删除吗?"
            @confirm="() => deleteHandler(record)"
          >
            <a style="color: red">删除</a>
          </a-popconfirm>
        </span>
      </a-table>
    </lk-data-table>
    <modal-edit
      v-model="visible"
      :option.sync="option"
      :title="option.id ? '编辑' : '新增'"
      @refresh="queryList"
    ></modal-edit>

    <drawer-config-list
      v-model="visibleC"
      :option.sync="option"
      title="泵房配置"
      width="1200">
    </drawer-config-list>
    <drawer-monitor-list
      v-model="visibleM"
      :option.sync="option"
      title="泵房监控"
      width="1500">
    </drawer-monitor-list>
  </a-card>
</template>
<script>
import mixins from "@/utils/mixins/table";
import ModalEdit from "./ModalEdit.vue";
import DrawerConfigList from "./DrawerConfigList.vue";
import DrawerMonitorList from "./DrawerMonitorList.vue";
export default {
  mixins: [mixins],
  components: { ModalEdit,DrawerConfigList,DrawerMonitorList },
  data() {
    return {
      id: "", //编辑id
      visible: false,
      visibleC: false,
      visibleM:false,
      option: {
        id: "",
        name:""
      },
      search: {
        name: "",
      },
      fetch: this.$api.scene.queryTunnelList,
      columns: [
        {
          title: "序号",
          key: "rowIndex",
          width: 100,
          align: "center",
          scopedSlots: { customRender: "num" },
        },
        {
          title: "泵房名称",
          align: "center",
          dataIndex: "name",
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
          width: 300,
        },
      ],
    };
  },
  methods: {
    editHandler({ id }) {
      this.visible = true;
      Object.assign(this.option, { id });
    },
    addHandler() {
      this.visible = true;
      Object.assign(this.option, { id:"" });
    },
    monitorHandler({id,name}){
      this.visibleM = true;
      Object.assign(this.option, { id,name });
    },
    configHandler({ id }) {
      this.visibleC = true;
      Object.assign(this.option, { id });
    },
    deleteHandler({ id }) {
      this.$api.scene.deleteTunnel(id).then((json) => {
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
