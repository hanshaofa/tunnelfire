<template>
  <a-modal
    v-model="visible"
    width="580px"
    :maskClosable="false"
    :title="title"
    @cancel="closeHandler"
  >
    <a-form-model
      :model="fromData"
      :rules="rules"
      ref="form"
      layout="horizontal"
      @submit="okHandler"
      @submit.native.prevent
      v-bind="horizontalLayout"
    >
      <a-form-model-item label="PLC" prop="modelId">
        <lk-choose
          v-model="fromData.modelId"
          :list="plcList"
          type="select"
          style="width: 100%"
          placeholder="请选择"
        >
        </lk-choose>
      </a-form-model-item>
      <a-form-model-item label="ip" prop="plcIp">
        <a-input v-model="fromData.plcIp" placeholder="请输入"></a-input>
      </a-form-model-item>
      <!-- <a-form-model-item label="端口" prop="plcPort">
        <a-input v-model="fromData.plcPort" placeholder="请输入"></a-input>
      </a-form-model-item> -->
      <a-form-model-item label="备注" prop="remark">
        <a-textarea v-model="fromData.remark" placeholder="请输入"   :auto-size="{ minRows: 3, maxRows: 6 }"></a-textarea>
      </a-form-model-item>
    </a-form-model>
    <div slot="footer" class="right">
      <a-button @click="closeHandler">取消</a-button>
      <a-button type="primary" @click="okHandler" :loading="loading"
        >确定</a-button
      >
    </div>
  </a-modal>
</template>
<script>
import dialog from "@/utils/mixins/dialog";
import fromMixins from "@/utils/mixins/form";
export default {
  mixins: [dialog, fromMixins],
  props: {
    id: {
      type: [String, Number],
      default() {
        return "";
      },
    },
    tunnelId: {
      type: [String, Number],
      default() {
        return "";
      },
    },
  },
  data() {
    return {
      loading: false,
      plcList:[],
      rules: {
        modelId: {
          required: true,
          message: "请选择PLC",
          trigger: "change",
        },
        plcIp: {
          required: true,
          message: "请输入ip",
          trigger: "change",
        },
        plcPort: {
          required: true,
          message: "请输入端口",
          trigger: "change",
        },
      },
    };
  },
  beforeCreate() {
    this.initData = {
      fromData: {
        id:"",
        tunnelId: "",
        modelId:"",
        plcIp:"",
        // plcPort:"",
        remark: "",
      },
    };
  },
  computed: {
    isEdit() {
      return !!this.id;
    },
  },
  methods: {
    okHandler() {
      if (this._validate()) {
        let params = this.$global.deepCopy(this.fromData);
        this.loading = true;
        let method = this.isEdit ? "updateTunnelConfig" : "addTunnelConfig";
        params.tunnelId = this.tunnelId;
        this.$api.scene[method](params)
          .then((json) => {
            this.loading = false;
            this._refreshHandler();
            this.closeHandler();
          })
          .catch(() => {
            this.loading = false;
          });
      }
    },
    closeHandler() {
      this._clear(); //清空表单
      this.visible = false;
    },
    _openHandler() {
      this.$api.modules.queryModulesList({
        current:1,
        pageSize:999
      }).then(json => {
        if(json.data.list && json.data.list.length){
          this.plcList = json.data.list.map((item) => ({
          value: item.id,
          label: item.plcName,
        }));
        }
      })

      let { id } = this;
      if (id) {
        this.$api.scene.queryTunnelConfigInfo(id).then((json) => {
          this.$global.loadData(this.fromData, json.data);
        });
      }
    },
  },
};
</script>
<style lang="less" scoped></style>
