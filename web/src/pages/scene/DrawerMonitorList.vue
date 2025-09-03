<template>
  <a-drawer
    :width="width"
    :closable="false"
    :visible="visible"
    @close="closeHandler"
    :bodyStyle="{ overflow: 'auto', paddingBottom: '53px' }"
  >
  <template #title>
    <div style="display:flex;justify-content:space-between;">
      <span>当前泵房：{{option.name}}</span>
      <span>{{currentTime }}</span>
    </div>
  </template>
    <a-list :grid="{ gutter: 16, column: 2 }" :data-source="data">
      <a-list-item slot="renderItem" slot-scope="item">
        <a-card :title="item.title" v-if="item.type == 1">
          <div style="text-align: center">
            <img :src="item.img" alt="" style="height: 180px" />
          </div>
          <div
            style="
              display: flex;
              margin: 20px 10px 0 10px;
              align-items: center;
              height: 120px;
            "
          >
            <div style="width: 30%; margin-top: 5px; height: 100%">
              <p>电压：{{ item.v }} V</p>
              <p>A相电流：{{ item.A }} A</p>
              <p>B相电流：{{ item.B }} A</p>
              <p>C相电流：{{ item.C }} A</p>
            </div>
            <div style="width: 30%; height: 100%">
              <p>
                1号泵状态：<a-switch
                  checked-children="启动"
                  un-checked-children="停止"
                  v-model="item.status1"
                  size="small"
                />
              </p>
              <p>
                2号泵状态：<a-switch
                  checked-children="启动"
                  un-checked-children="停止"
                  v-model="item.status2"
                  size="small"
                />
              </p>
              <p>
                控制模式：<a-switch
                  checked-children="自动"
                  un-checked-children="手动"
                  v-model="item.mode"
                  size="small"
                />
              </p>
            </div>
            <div style="width: 40%; height: 100%">
              <p>
                管道压力高限：<a-input-number
                  size="small"
                  :min="0"
                  v-model="item.max"
                  style="width: 100px"
                />
                MP
              </p>
              <p>
                管道压力低限：<a-input-number
                  size="small"
                  :min="0"
                  v-model="item.min"
                  style="width: 100px"
                />
                MP
              </p>
            </div>
          </div>
        </a-card>
        <a-card :title="item.title" v-if="item.type == 2">
          <div style="text-align: center">
            <img :src="item.img" alt="" style="height: 180px" />
          </div>
          <div
            style="
              display: flex;
              margin: 20px 10px 0 10px;
              align-items: center;
              height: 120px;
            "
          >
            <div style="width: 33%; height: 100%">
              <p>AB相电压：{{ item.AB }} V</p>
              <p>BC相电压：{{ item.BC }} V</p>
              <p>AC相电压：{{ item.AC }} V</p>
            </div>
            <div style="width: 33%; height: 100%">
              <p>A相电流：{{ item.A }} A</p>
              <p>B相电流：{{ item.B }} A</p>
              <p>C相电流：{{ item.C }} A</p>
            </div>
            <div style="width: 33%; height: 100%">
              <p>
                深井泵状态：<a-switch
                  checked-children="启动"
                  un-checked-children="停止"
                  v-model="item.status1"
                  size="small"
                />
              </p>
              <p>
                控制模式：<a-switch
                  checked-children="手动"
                  un-checked-children="自动"
                  v-model="item.mode"
                  size="small"
                />
              </p>
              <p><a-button type="primary" size="small">液位设置</a-button></p>
            </div>
          </div>
        </a-card>
        <a-card :title="item.title" v-if="item.type == 3">
          <div style="text-align: center">
            <img :src="item.img" alt="" style="height: 180px" />
          </div>
          <div
            style="
              display: flex;
              margin: 20px 10px 0 10px;
              align-items: center;
              height: 120px;
            "
          >
            <div style="width: 33%; height: 100%">
              <p>
                1号泵状态：<a-switch
                  checked-children="启动"
                  un-checked-children="停止"
                  v-model="item.status1"
                  size="small"
                />
              </p>
              <p>A相电流：{{ item.A1 }} A</p>
              <p>B相电流：{{ item.B1 }} A</p>
              <p>C相电流：{{ item.C1 }} A</p>
            </div>
            <div style="width: 33%; height: 100%">
              <p>
                2号泵状态：<a-switch
                  checked-children="启动"
                  un-checked-children="停止"
                  v-model="item.status2"
                  size="small"
                />
              </p>
              <p>A相电流：{{ item.A2 }} A</p>
              <p>B相电流：{{ item.B2 }} A</p>
              <p>C相电流：{{ item.C2 }} A</p>
            </div>
            <div style="width: 33%; height: 100%">
              <p>
                控制模式：<a-switch
                  checked-children="自动"
                  un-checked-children="手动"
                  v-model="item.mode"
                  size="small"
                />
              </p>
              <p><a-button type="primary" size="small">报警设置</a-button></p>
            </div>
          </div>
        </a-card>
      </a-list-item>
    </a-list>

    <div class="drawer-footer">
      <a-button type="primary" html-type="submit" @click="closeHandler">
        确定
      </a-button>
    </div>
  </a-drawer>
</template>
<script>
import mixinsDrawer from "@/utils/mixins/drawer";
import mixins from "@/utils/mixins/table";
export default {
  mixins: [mixinsDrawer, mixins],
  components: {},
  data() {
    return {
      currentTime: '',
      intervalId:null,
      data: [
        {
          title: "主泵",
          type: 1,
          img: "../../../static/images/beng.png",
          status1: false,
          status2: true,
          max: 0,
          min: 0,
          v: 0,
          A: 0,
          B: 0,
          C: 0,
          mode: true,
        },
        {
          title: "深井泵",
          type: 2,
          img: "../../../static/images/beng.png",
          status1: false,
          A: 0,
          B: 0,
          C: 0,
          AB: 0,
          BC: 0,
          AC: 0,
          mode: true,
        },
        {
          title: "排污柜",
          type: 3,
          img: "../../../static/images/beng.png",
          status1: false,
          status2: true,
          A1: 0,
          B1: 0,
          C1: 0,
          A2: 0,
          B2: 0,
          C2: 0,
          mode: true,
        },
        {
          title: "稳压柜",
          type: 3,
          img: "../../../static/images/beng.png",
          status1: true,
          status2: false,
          A1: 0,
          B1: 0,
          C1: 0,
          A2: 0,
          B2: 0,
          C2: 0,
          mode: true,
        }
      ],
    };
  },
  methods: {
    updateTime() {
      this.currentTime = this.formatTime(new Date());
    },
    formatTime(date) {
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      const hours = String(date.getHours()).padStart(2, '0');
      const minutes = String(date.getMinutes()).padStart(2, '0');
      const seconds = String(date.getSeconds()).padStart(2, '0');

      return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
    },
    closeHandler() {
      this._handleClose();
      clearInterval(this.intervalId); // 销毁时清除定时器
    },
    _openHandler() {
      this.updateTime(); // 初始化时间
    this.intervalId = setInterval(this.updateTime, 1000); // 每秒更新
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

:deep(.ant-card-head-title) {
  text-align: center;
}
</style>
