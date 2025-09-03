<template>
  <div class="lkt-table-toolbar">
    <div class="toolbar-box flex-layout">
      <div class="left">
        <slot></slot>
      </div>
      <div class="flex-item toolbar-right right flex-layout">
        <div class="flex-item right">
          <slot name="toolbar"></slot>
        </div>
        <div class="table-toolbar flex-layout" v-if="defaultToolbar">
          <a-tooltip title="表格斑马纹">
            <a-switch size="small" :checked="stripe" @change="stripeChange" />
          </a-tooltip>
          <a-divider type="vertical" />
          <div class="table-toolbar-setting-item">
            <a-tooltip title="刷新">
              <a-icon type="sync" class="f14" @click.stop="refreshHandler" />
            </a-tooltip>
          </div>
          <div class="table-toolbar-setting-item">
            <a-dropdown :trigger="['click']">
              <a-tooltip title="密度">
                <a-icon type="column-height" class="f14" @click="e => e.preventDefault()" />
              </a-tooltip>
              <a-menu slot="overlay">
                <a-menu-item>
                  <a href="javascript:;" @click.stop="sizeChange('default')">默认</a>
                </a-menu-item>
                <a-menu-item>
                  <a href="javascript:;" @click.stop="sizeChange('middle')">中等</a>
                </a-menu-item>
                <a-menu-item>
                  <a href="javascript:;" @click.stop="sizeChange('small')">紧凑</a>
                </a-menu-item>
              </a-menu>
            </a-dropdown>
          </div>
          <div class="table-toolbar-setting-item">
            <a-popover placement="bottomRight" :trigger="['click']" arrowPointAtCenter>
              <template slot="content">
                <div class="setting-header flex-layout">
                  <div class="icon-item"></div>
                  <div class="setting-content flex-item">
                    <a-checkbox :indeterminate="indeterminate" :checked="checkAll" @change="onCheckAllChange">
                    </a-checkbox>
                    <span>列展示/排序</span>
                  </div>
                  <div class="setting-right">
                    <a @click.stop="resetHandler">重置</a>
                  </div>
                </div>
                <div class="setting-body">
                  <a-checkbox-group v-model="checkedList" @change="onChange">
                    <draggable v-model="list" animation="300" handle=".drag-icon">
                      <transition-group>
                        <div class="setting-item flex-layout" v-for="item in list" :key="item.dataIndex">
                          <div class="icon-item">
                            <a-icon type="menu" class="drag-icon" />
                          </div>
                          <div class="setting-content flex-item">
                            <a-checkbox :value="item.dataIndex"></a-checkbox>
                            {{ item.title }}
                          </div>
                        </div>
                      </transition-group>
                    </draggable>
                  </a-checkbox-group>
                </div>
              </template>
              <a-tooltip title="列设置">
                <a-icon type="setting" class="f14" />
              </a-tooltip>
            </a-popover>
          </div>
        </div>
      </div>
    </div>
    <div class="status-box ant-alert ant-alert-info" v-if="status">
      <i class="anticon anticon-info-circle ant-alert-icon"></i>
      <slot name="status">
        <span>已选择<a class="box-number">{{ selected.length }}</a>项</span>
        <a class="btn-clear" @click="clearHandler">清空</a>
      </slot>
    </div>
  </div>
</template>
<script>
import draggable from 'vuedraggable'
export default {
  components: { draggable },
  props: {
    selected: {
      type: Array,
      default() {
        return [];
      },
    },
    columns: {
      type: Array,
      default() {
        return [];
      },
    },
    status: {
      type: Boolean,
      default() {
        return true;
      },
    },
    defaultToolbar: {
      type: Boolean,
      default() {
        return false;
      },
    },
    stripe: {
      type: Boolean,
      default() {
        return false;
      },
    },
    size: {
      type: String,
      default() {
        return 'default'
      },
      validator(value) {
        return ["default", "middle", "small"].indexOf(value) !== -1;
      },
    }
  },
  data() {
    return {
      indeterminate: true,
      checkAll: false,
      checkedList: [],
      initColumns: this.$global.deepCopy(this.columns),
      list: this.$global.deepCopy(this.columns),
    }
  },
  methods: {
    refreshHandler() {
      this.$emit('refresh');
    },
    stripeChange(checked) {
      this.updateHandler('stripe', checked);
    },
    sizeChange(size) {
      this.updateHandler('size', size);
    },
    columnsChange(list = []) {
      let { checkedList } = this;
      if (!list.length) {
        this.list.forEach(item => {
          if (checkedList.indexOf(item.dataIndex) >= 0) list.push(item);
        })
      }
      this.updateHandler('columns', list);
    },
    resetHandler() {
      this.list = this.$global.deepCopy(this.initColumns);
      this.columnsChange(this.initColumns);
    },
    onCheckAllChange(e) {
      let all = this.list.map(item => item.dataIndex);
      Object.assign(this, {
        checkedList: e.target.checked ? all : [],
        indeterminate: false,
        checkAll: e.target.checked,
      });
      this.onChange(this.checkedList);
    },
    onChange(checkedList) {
      let all = this.list.length == checkedList.length;
      this.checkAll = all;
      if (checkedList.length > 0 && !all) {
        this.indeterminate = true;
      } else {
        this.indeterminate = false;
      }
      this.columnsChange();
    },
    clearHandler() {
      this.$emit("clear");
    },
    updateHandler(key, val) {
      this.$emit(`update:${key}`, val);
    },
    dealColumn(columns) {
      let all = this.initColumns.length == columns.length;
      this.checkedList = columns.map(item => item.dataIndex);
      this.checkAll = all;
      if (this.checkedList.length > 0 && !all) {
        this.indeterminate = true;
      } else {
        this.indeterminate = false;
      }
    }
  },
  created() {
    document.body.ondrop = function (ev) {
      ev.preventDefault();
      ev.stopPropagation();
    }
  },
  watch: {
    columns: {
      handler(columns) {
        this.dealColumn(columns);
      },
      deep: true,
      immediate: true
    },
    list: {
      handler() {
        this.columnsChange();
      },
      deep: true
    }
  }
};
</script>
<style lang="less" scoped>
.lkt-table-toolbar {
  padding: 10px 0;

  .toolbar-box {
    align-items: center;

    .toolbar-right {
      align-items: center;
    }
  }

  .table-toolbar {
    align-items: center;
    padding-left: 10px;

    .table-toolbar-setting-item {
      margin-left: 16px;
      font-size: 16px;
      cursor: pointer;
    }
  }

  .status-box {
    margin-top: 15px;

    .box-number {
      font-weight: 600;
      padding: 0 3px;
    }

    .btn-clear {
      margin-left: 20px;
    }
  }
}

.icon-item {
  width: 20px;
  padding-right: 10px;

  .drag-icon {
    cursor: move;
  }
}

.setting-header {
  align-items: center;
  min-width: 177px;
  min-height: 32px;
  padding: 5px 5px 4px;
  margin: -12px -16px 0;
  border-bottom: 1px solid #f0f0f0;
}

.setting-body {
  margin: 0 -16px;
  padding: 5px 5px 0;

  .setting-item {
    align-items: center;
    padding: 3px 0;
    width: 177px;
  }
}
</style>