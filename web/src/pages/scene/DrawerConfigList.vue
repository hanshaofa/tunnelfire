<template>
  <a-drawer
    :title="title"
    :width="width"
    :closable="false"
    :visible="visible"
    @close="closeHandler"
    :bodyStyle="{ overflow: 'auto', paddingBottom: '53px' }"
  >
    <!--工具栏-->
    <lk-toolbar :selected="selectionRows" :status="false" @clear="clearSelect">
      <a-button type="primary" icon="plus" @click="addHandler"
        >新增配置</a-button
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
        <span slot="opt" slot-scope="text, record">
          <a @click="editHandler(record)">编辑</a>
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
    <div class="drawer-footer">
      <a-button
        type="primary"
        html-type="submit"
        @click="closeHandler"
      >
        确定
      </a-button>
    </div>

    <setting-config
      v-model="visibleA"
      :id.sync="id"
      :title="id ? '编辑' : '新增'"
      :tunnelId="option.id"
      @refresh="queryList"
    ></setting-config>
  </a-drawer>
</template>
<script>
import mixinsDrawer from "@/utils/mixins/drawer";
import mixins from "@/utils/mixins/table";
import SettingConfig from "./SettingConfig.vue";
export default {
  mixins: [mixinsDrawer, mixins],
  components: { SettingConfig },
  data() {
    return {
      visibleA: false,
      id: "",
      loading: false,
      search: {
        tunnelId: "",
        s7Address: "",
        dataName: "",
        dataType: "",
      },
      fetch: this.$api.scene.queryTunnelConfigList,
      columns: [
        {
          title: "序号",
          key: "rowIndex",
          width: 60,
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
          title: "IP",
          align: "center",
          dataIndex: "plcIp"
        },
        // {
        //   title: "端口",
        //   align: "center",
        //   dataIndex: "plcPort",
        // },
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
          width: 160,
        },
      ],
    };
  },
  methods: {
    addHandler() {
      this.visibleA = true;
      this.id = "";
    },
    editHandler({ id }) {
      this.visibleA = true;
      this.id = id;
    },
    deleteHandler({ id }) {
      this.$api.scene.deleteTunnelConfig(id).then((json) => {
        this.searchList();
        this.$message.success(json.msg);
      });
    },
    closeHandler() {
      this._handleClose();
    },
    _openHandler() {
      let { option } = this;
      if (option.id) {
        this.search.tunnelId = option.id;
        this.initDataTable(); //初始化表格
      }
    },
  },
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
</style>
