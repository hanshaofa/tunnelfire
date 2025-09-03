export default {
  data() {
    return {
      columns: [],//表格列数组
      search: {},//查询对象
      dataSource: [],//数据源
      isScan: false,//是否是扫码枪扫入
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
        total: 0
      },
      rowKey: 'id',
      tableSize: 'middle',//表格大小
      stripe: false,//是否为斑马纹 table
      tableLoading: false,//表格加载进度
      selectedRowKeys: [],
      /* table选中records*/
      selectionRows: [],
      disabledRowKeys: [],//禁用表格行key
      /* 排序参数 */
      order: {
        column: 'createTime',
        order: 'desc',
      },
      fetch: null,//请求
      params: {},//请求额外参数
      scroll: {
        x: true,
        y:600
      },
      editingKey: '',//行编辑key
      cacheData: [],//数据源缓存
      preRatio:'', // 修改前的值
    }
  },
  computed: {
    /**
     * 复选框配置
     * @returns 
     */
    rowSelection() {
      let { selectedRowKeys, onChange } = this;
      return {
        selectedRowKeys,
        onChange,
      }
    },
    /**
    * 单选框配置
    * @returns 
    */
    rowSelectionRadio() {
      return Object.assign(this.rowSelection, { type: 'radio' });
    },
    /**
     * 禁用复选框配置
     * @returns 
     */
    rowSelectionDisabled() {
      const getCheckboxProps = record => ({
        props: {
          disabled: this.disabledRowKeys.indexOf(record[this.rowKey]) >= 0,
          name: record.name,
        },
      })
      return Object.assign(this.rowSelection, { getCheckboxProps });
    }
  },
  methods: {
    handleDrag(column) {
      return {
          header: {
              cell: (h, props, children) => {
                  const { key, ...restProps } = props
                  const col = column.find((col) => {
                      const k = col.dataIndex || col.key
                      return k === key
                  })

                  if (!col || !col.width) {
                      return h('th', { ...restProps }, [...children])
                  }

                  const dragProps = {
                      key: col.id,
                      class: 'table-draggable-handle',
                      attrs: {
                          w: 10,
                          x: col.width,
                          z: 1,
                          axis: 'x',
                          draggable: true,
                          resizable: false,
                      },
                      on: {
                          dragging: (x, y) => {
                              col.width = Math.max(x, 1)
                          },
                      },
                  }
                  const drag = h('vue-draggable-resizable', { ...dragProps })  //此为局部注册
                  //全局引入使用'vue-draggable-resizable'替换VueDraggableResizable
                  return h('th', { ...restProps, class: 'resize-table-th' }, [...children, drag])
              },
          }
      }
  },
    /**
     * 列表查询
    */
    queryList() {
      this.editingKey = '';
      let { current, pageSize } = this.pagination;
      let params = Object.assign({ current, pageSize }, this.search, this.order, this.params);
      params = this.$transform.toAllString(params);
      this.isScan = false;
      if (this.fetch) {
        this.tableLoading = true;
        this.fetch(params).then(json => {
          let { total, list } = json.data;
          this.tableLoading = false;
          if (list) {
            list = this.preSuccessCallback(list);
            this.dataSource = list;
            this.updateCache(list);
          }
          this.pagination.total = total;
          this.querySuccessCallback(list);
          this.updateSelectionRows();
        }).catch(() => {
          this.tableLoading = false;
        })
      }
    },
    updateSelectionRows() {
      this.selectionRows = this.selectionRows.map(item => {
        let [one] = this.dataSource.filter(obj => obj[this.rowKey] == item[this.rowKey]);
        if (one) item = this.$global.deepCopy(one);
        return item;
      })
    },
    /**
     * 搜索查询
    */
    searchList() {
      this.pagination.current = 1;
      this.queryList();
    },
    /**
     * 清空选择
    */
    clearSelect() {
      this.selectedRowKeys = [];
      this.selectionRows = [];
    },
    onChange(selectedRowKeys, selectionRows) {
      this.selectedRowKeys = selectedRowKeys;
      this.selectionRows = selectionRows;
    },
    handleTableChange(pagination, filters, sorter) {
      if (this.pagination.current != pagination.current) this.onChange([], [])
      //分页、排序、筛选变化时触发
      this.pagination = pagination;
      //排序
      if (Object.keys(sorter).length > 0) {
        this.order.column = sorter.field;
        this.order.order = "ascend" == sorter.order ? "asc" : "desc"
      }
      //todo筛选
      this.queryList();
    },
    filterColumn() {

    },
    //开始行编辑
    edit(key) {
      const newData = [...this.dataSource];
      const target = newData.find(item => key === item[this.rowKey]);
      this.preRatio = target.ratio;
      this.editingKey = key;
      if (target) {
        target.editable = true;
        this.dataSource = newData;
      }
    },
    //保存行编辑
    save(key) {
      const newData = [...this.dataSource];
      const newCacheData = [...this.cacheData];
      const target = newData.find(item => key === item[this.rowKey]);
      const targetCache = newCacheData.find(item => key === item[this.rowKey]);
      if (target && targetCache) {
        delete target.editable;
        this.dataSource = newData;
        Object.assign(targetCache, target);
        this.cacheData = newCacheData;
        this.editSaveCallback(target);
      }
      this.editingKey = '';
    },
    //取消行编辑
    cancel(key) {
      const newData = [...this.dataSource];
      const target = newData.find(item => key === item[this.rowKey]);
      this.editingKey = '';
      if (target) {
        Object.assign(target, this.cacheData.find(item => key === item[this.rowKey]));
        target.ratio = this.preRatio;
        delete target.editable;
        this.dataSource = newData;
      }
    },
    //行编辑数据变更
    editHandleChange(value, key, column) {
      const newData = [...this.dataSource];
      const target = newData.find(item => key === item[this.rowKey]);
      if (target) {
        target[column] = value;
        this.dataSource = newData;
      }
    },
    //行编辑保存回调
    editSaveCallback(data) {
      //console.log('行编辑数据：', data);
    },
    //查询成功回调
    querySuccessCallback(data) {
      //console.log('查询数据：', data);
    },
    //查询成功数据预处理回调
    preSuccessCallback(data) {
      return data;
    },
    //更新缓存列表数据
    updateCache(list) {
      this.cacheData = list.map(item => item);//初始化行编辑缓存数据
    },
    //控制表单斑马线显示
    _rowClassName(record, index) {
      let { stripe } = this;
      if (!stripe) return '';
      return (index % 2 === 1) ? 'lkt-even-row' : '';
    },
    //初始化表格
    initDataTable() {
      this.queryList();
    }
  }
}
