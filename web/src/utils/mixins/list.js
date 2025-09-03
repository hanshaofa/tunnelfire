export default {
  data() {
    return {
      search: {},
      params: {},//请求额外参数
      dataSource: [],//数据源
      //分页对象
      pagination: {
        current: 1,
        pageSize: 10,
        pageSizeOptions: ['10', '20', '30'],
        showTotal: (total, range) => {
          return range[0] + "-" + range[1] + " 共" + total + "条"
        },
        showQuickJumper: true,
        showSizeChanger: true,
        total: 0,
        onChange: this.handleTableChange
      },
      itemLayout: 'vertical',
      rowKey: 'id',
      listLoading: false,//表格加载进度
      fetch: null,//请求
    }
  },
  methods: {
    /**
     * 列表查询
    */
    queryList() {
      let { current, pageSize } = this.pagination;
      let params = Object.assign({ current, pageSize }, this.search, this.params);
      params = this.$transform.toAllString(params);
      if (this.fetch) {
        this.listLoading = true;
        this.fetch(params).then(json => {
          let { total, list } = json.data;
          this.listLoading = false;
          if (list) {
            this.dataSource = this.dataCallback(list);
          }
          if (total) this.pagination.total = total;
        }).catch(() => {
          this.listLoading = false;
        })
      }
    },
    /**
     * 搜索查询
    */
    searchList() {
      this.pagination.current = 1;
      this.queryList();
    },
    handleTableChange(current, pageSize) {
      //分页、排序、筛选变化时触发
      Object.assign(this.pagination, { current, pageSize });
      //todo筛选
      this.queryList();
    },
    //数据成功回调
    dataCallback(data) {
      return data;
    },
    //初始化表格
    initDataTable() {
      this.queryList();
    }
  }
}
