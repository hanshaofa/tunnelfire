<template>
  <a-drawer
    :title="title"
    :width="width"
    :closable="false"
    :visible="visible"
    @close="closeHandler"
    :bodyStyle="{ overflow: 'auto', paddingBottom: '53px' }"
  >
    <!--查询区域-->
    <lk-search
      v-model="search"
      :toggleSearch="true"
      :loading="tableLoading"
      @search="searchList"
    >
      <a-form-model-item prop="s7Address" label="s7地址">
        <a-input v-model="search.s7Address" placeholder="请输入"></a-input>
      </a-form-model-item>
      <template slot="toggle">
        <a-form-model-item prop="dataName" label="数据名称">
          <a-input v-model="search.dataName" placeholder="请输入"></a-input>
        </a-form-model-item>
        <a-form-model-item prop="dataType" label="数据类型">
          <lk-choose
            v-model="search.dataType"
            :list="$ls.get('DATA_TYPE')"
            type="select"
            style="width: 183px"
            placeholder="请选择"
          >
          </lk-choose>
        </a-form-model-item>
      </template>
    </lk-search>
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
        <span slot="dataType" slot-scope="text">
          {{ text | dict($ls.get("DATA_TYPE")) }}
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
      :modelId = "search.modelId"
      :id.sync="id"
      :title="id ? '编辑' : '新增'"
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
        modelId: "",
        s7Address: "",
        dataName: "",
        dataType: "",
      },
      fetch: this.$api.modules.queryConfigList,
      columns: [
        {
          title: "序号",
          key: "rowIndex",
          width: 60,
          align: "center",
          scopedSlots: { customRender: "num" },
        },
        {
          title: "s7地址",
          align: "center",
          dataIndex: "s7Address",
        },
        {
          title: "数据名称",
          align: "center",
          dataIndex: "dataName",
        },
        {
          title: "数据类型",
          align: "center",
          dataIndex: "dataType",
          scopedSlots: { customRender: "dataType" },
        },
        {
          title: "数据长度",
          align: "center",
          dataIndex: "dataLength",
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
      this.$api.modules.deleteConfig(id).then((json) => {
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
        this.search.modelId = option.id;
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
