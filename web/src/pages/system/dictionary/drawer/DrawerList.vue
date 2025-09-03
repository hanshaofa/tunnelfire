<template>
  <div>
    <a-drawer :title="title" :width="width" :closable="false" :visible="visible" @close="_handleClose">
      <a-card :bodyStyle="bodyStyle">
        <!--查询区域-->
        <lk-search v-model="search" :toggleSearch="false" :loading="tableLoading" simple @search="searchList">
          <a-form-model-item label="名称" prop="text">
            <a-input v-model="search.text" placeholder="请输入名称" style="width: 100px"></a-input>
          </a-form-model-item>
          <!-- <a-form-model-item label="状态" prop="status">
            <a-select v-model="search.status" placeholder="请选择" allowClear style="width: 100px">
              <a-select-option :value="item.value" v-for="item in $enum.STATUS_TYPE" :key="item.value">
                {{ item.label }}
              </a-select-option>
            </a-select>
          </a-form-model-item> -->
        </lk-search>
        <!--工具栏-->
        <lk-toolbar :selected="selectionRows" :status="false" @clear="clearSelect">
          <a-button type="primary" @click="visibleE = true">新增</a-button>
        </lk-toolbar>
        <!--table-->
        <lk-data-table>
          <a-table ref="table" size="middle" rowKey="id" :columns="columns" :dataSource="dataSource"
            :pagination="pagination" :loading="tableLoading" @change="handleTableChange">
            <template slot="opt" slot-scope="text, record">
              <a @click="editHandler(record)">编辑</a>
              <a-divider type="vertical" />
              <a-popconfirm placement="left" title="确定删除吗?" @confirm="() => deleteHandler(record.id)">
                <a>删除</a>
              </a-popconfirm>
            </template>
          </a-table>
        </lk-data-table>
        <!--自定义分页区域-->
        <lk-footer v-model="pagination" @change="queryList" v-if="false"></lk-footer>
      </a-card>
      <!--新增、编辑弹窗-->
      <edit-drawer v-model="visibleE" :pid="option" :option.sync="editId" width="350px" @refresh="queryList">
      </edit-drawer>
    </a-drawer>
  </div>
</template>
<script>
import mixins from "@/utils/mixins/table";
import mixinsDrawer from "@/utils/mixins/drawer";
import editDrawer from "./DrawerEdit.vue";
export default {
  mixins: [mixins, mixinsDrawer],
  components: { editDrawer },
  data() {
    return {
      editId: "", //编辑id
      visibleE: false,
      bodyStyle: {
        padding: "6px",
      },
      params: {}, //请求额外参数
      search: {
        text: "",
        status: '',
      },
      fetch: this.$api.dict.queryItemListByDictId,
      columns: [
        {
          title: "名称",
          align: "center",
          dataIndex: "text",
          sorter: true,
        },
        {
          title: "数据值",
          align: "center",
          dataIndex: "value",
        },
        {
          title: "操作",
          align: "center",
          width: 180,
          dataIndex: "id",
          scopedSlots: { customRender: "opt" },
        },
      ],
    };
  },
  methods: {
    editHandler(row) {
      this.visibleE = true;
      this.editId = row.id;
    },
    deleteHandler(id) {
      this.$api.dict.deleteDictItem({ id }).then((json) => {
        this.queryList();
        this.$bus.$emit('initDictData');
        this.$message.success(json.msg);
      });
    },
    _openHandler() {
      this.params["dictId"] = this.option;
      this.initDataTable(); //初始化表格
    },
    _closeHandler() {
      this.dataSource = [];
    },
    //重写查询方法
    queryList() {
      let { current, pageSize } = this.pagination;
      let params = Object.assign(
        { current, pageSize },
        this.search,
        this.order,
        this.params
      );
      if (params.status != '') {
        params.status = params.status ? true : false;
      }
      if (this.fetch) {
        this.tableLoading = true;
        this.fetch(params).then((json) => {
          let { total, list } = json.data;
          this.tableLoading = false;
          this.dataSource = list;
          this.pagination.total = total;
        }).catch(() => {
          this.tableLoading = false;
        });
      }
    },
  },
};
</script>
<style lang="less" scoped>
</style>