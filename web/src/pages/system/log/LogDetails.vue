<template>
  <a-drawer :title="title" :width="width" :closable="false" :visible="visible" @close="closeHandler"
    :bodyStyle="{ overflow: 'auto', padding: '20px 0 53px' }">
    <lk-info-box title="基本信息">
      <lk-info-row labelWidth="100px" gutter="20px" bordered>
        <lk-info-row-col label="模块名称" span="50%" stripe>{{ info.module | dict($ls.get('LOG_TYPE')) | showData('暂无') }}
        </lk-info-row-col>
        <lk-info-row-col label="操作类型" span="50%" stripe>{{ info.operateType | showData('暂无') }}</lk-info-row-col>
        <lk-info-row-col label="操作时间" span="50%">{{ info.createTime | format('yyyy-MM-dd') | showData('暂无') }}
        </lk-info-row-col>
        <lk-info-row-col label="操作人" span="50%">{{ info.userName | showData('暂无') }}</lk-info-row-col>
        <lk-info-row-col label="登录IP" span="50%" stripe>{{ info.ip | showData('暂无') }}</lk-info-row-col>
        <lk-info-row-col label="操作结果" span="50%" stripe>{{ (info.isSuccess) ? '成功' : '失败' }}</lk-info-row-col>
        <lk-info-row-col label="操作耗时" span="100%">{{ info.times | showData('0') }} 毫秒</lk-info-row-col>
      </lk-info-row>
    </lk-info-box>

    <lk-info-box title="操作参数">
      <lk-data-table>
        <a-table ref="table" size="small" rowKey="label" bordered :columns="columns" :dataSource="dataSource"
          :pagination="false" :scroll="{ y: 390 }" @change="handleTableChange"></a-table>
      </lk-data-table>

    </lk-info-box>

    <div class="drawer-footer">
      <a-button :style="{ marginRight: '8px' }" @click="closeHandler">
        取消
      </a-button>
    </div>
  </a-drawer>
</template>
<script>
import mixinsDrawer from "@/utils/mixins/drawer";
import tableMixins from "@/utils/mixins/table";
export default {
  mixins: [mixinsDrawer, tableMixins],
  data() {
    return {
      loading: false,
      ids: [1],
      info: {},
      columns: [
        {
          title: "参数名称",
          dataIndex: "label",
        },
        {
          title: "参数值",
          dataIndex: "value",
        },
      ]
    };
  },
  methods: {
    closeHandler() {
      this._handleClose();
    },
    _openHandler() {
      let { option } = this;
      if (option.id) {
        this.info = option;
        option = this.$transform.toParse(option, 'param');
        this.dataSource = Object.keys(option.param).map(key => {
          return { label: key, value: option.param[key] };
        });
      }
    }
  }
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

.special-item {
  /deep/ .ant-form-item-label {
    width: 105px;
  }

  /deep/ .ant-form-item-control-wrapper {
    flex: 1;
  }
}
</style>