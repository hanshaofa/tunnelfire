<template>
  <div class="content">
    <div class="top">
      <div class="box">
        <div class="pic">
          <div>
            <div class="title">普通资产</div>
            <div class="num">100 / 500</div>
          </div>
          <img src="../../static/images/1.png" alt="" style="height: 60px" />
        </div>
        <a-progress :percent="20" strokeColor="rgb(26, 250, 41)" />
      </div>
      <div class="box">
        <div class="pic">
          <div>
            <div class="title">特殊资产</div>
            <div class="num2">100 / 500</div>
          </div>
          <img src="../../static/images/2.png" alt="" style="height: 60px" />
        </div>
        <a-progress :percent="20" strokeColor="rgb(244,234,42)" />
      </div>
      <div class="box">
        <div class="pic">
          <div>
            <div class="title">固定资产</div>
            <div class="num3">50 / 500</div>
          </div>
          <img src="../../static/images/3.png" alt="" style="height: 60px" />
        </div>
        <a-progress :percent="10" strokeColor="rgb(18,150,219)" />
      </div>
      <div class="box">
        <div class="pic">
          <div>
            <div class="title">报损资产</div>
            <div class="num4">150 / 500</div>
          </div>
          <img src="../../static/images/4.png" alt="" style="height: 60px" />
        </div>
        <a-progress :percent="30" strokeColor="rgb(248,219,233)" />
      </div>
      <div class="box">
        <div class="pic">
          <div>
            <div class="title">报废资产</div>
            <div class="num5">100 / 500</div>
          </div>
          <img src="../../static/images/5.png" alt="" style="height: 60px" />
        </div>
        <a-progress :percent="20" strokeColor="rgb(216,30,6)" />
      </div>
    </div>
    <div class="middle">
      <div
        style="
          width: 60%;
          border-radius: 10px;
          background-color: #fff;
          margin-right: 5px;
        "
      >
        <lk-info-box title="仓库资产情况"> </lk-info-box>
        <div id="main" style="width: 100%; height: 300px"></div>
      </div>
      <div
        style="
          width: 40%;
          border-radius: 10px;
          background-color: #fff;
          margin-left: 5px;
        "
      >
        <lk-info-box title="资产分类情况"> </lk-info-box>
        <div id="main2" style="width: 100%; height: 300px"></div>
      </div>
    </div>
    <div class="bottom">
      <div
        style="
          width: 60%;
          border-radius: 10px;
          background-color: #fff;
          margin-right: 5px;
        "
      >
        <lk-info-box title="仓库单据统计"> </lk-info-box>
        <lk-data-table>
          <a-table
            ref="table"
            size="middle"
            rowKey="id"
            bordered
            :columns="columns"
            :dataSource="dataSource2"
            :pagination="false"
            style="padding: 0 10px 10px 10px"
            :loading="tableLoading"
            :scroll="{x:false,y:true}"
          >
          </a-table>
        </lk-data-table>
      </div>
      <div
        style="
          width: 40%;
          border-radius: 10px;
          background-color: #fff;
          margin-left: 5px;
        "
      >
      <lk-info-box title="消息数量统计"> </lk-info-box>
      <div id="main3" style="width: 100%; height: 300px"></div></div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import mixins from "@/utils/mixins/table";
export default {
  mixins: [mixins],
  data() {
    return {
      columns: [
        {
          title: "仓库名称",
          align: "center",
          dataIndex: "name",
        },
        {
          title: "入库单",
          align: "center",
          dataIndex: "outAmount",
        },
        {
          title: "出库单",
          align: "center",
          dataIndex: "inAmount",
        },
        {
          title: "借用单",
          align: "center",
          dataIndex: "allOut",
        },
        {
          title: "领用单",
          align: "center",
          dataIndex: "allIn",
        },
      ],
      dataSource2: [
        {
          name: "仓库一",
          outAmount: 10,
          inAmount: 10,
          allOut: 10,
          allIn: 10,
        },
        {
          name: "仓库二",
          outAmount: 20,
          inAmount: 20,
          allOut: 20,
          allIn: 20,
        },
        {
          name: "仓库三",
          outAmount: 30,
          inAmount: 30,
          allOut: 30,
          allIn: 30,
        },
        {
          name: "仓库四",
          outAmount: 40,
          inAmount: 40,
          allOut: 40,
          allIn: 40,
        }, {
          name: "仓库五",
          outAmount: 50,
          inAmount: 50,
          allOut: 50,
          allIn: 50,
        },
      ],
    };
  },
  methods: {
    initBar() {
      let chartDom = document.getElementById("main");
      let myChart = echarts.init(chartDom);
      let option;

      option = {
        xAxis: {
          type: "category",
          data: [
            "仓库一",
            "仓库二",
            "仓库三",
            "仓库四",
            "仓库五",
            "仓库六",
            "仓库七",
          ],
        },
        tooltip: {
          trigger: "axis",
          formatter: function (param) {
            return `<div> ${param[0].axisValue} </div> <div> 资产总数：${param[0].data} </div>`; // 自定义的 DOM 结构
          },
        },
        yAxis: {
          type: "value",
        },
        series: [
          {
            data: [120, 200, 150, 80, 70, 110, 130],
            type: "bar",
          },
        ],
      };

      option && myChart.setOption(option);
    },
    initPie() {
      let chartDom = document.getElementById("main2");
      let myChart = echarts.init(chartDom);
      let option;

      option = {
        tooltip: {
          trigger: "item",
        },
        legend: {
          top: "0%",
          left: "center",
        },
        series: [
          {
            name: "Access From",
            type: "pie",
            radius: ["40%", "70%"],
            avoidLabelOverlap: false,
            itemStyle: {
              borderRadius: 10,
              borderColor: "#fff",
              borderWidth: 2,
            },
            label: {
              show: false,
              position: "center",
            },
            emphasis: {
              label: {
                show: true,
                fontSize: 40,
                fontWeight: "bold",
              },
            },
            labelLine: {
              show: false,
            },
            data: [
              { value: 1048, name: "分类一" },
              { value: 735, name: "分类二" },
              { value: 580, name: "分类三" },
              { value: 484, name: "分类四" },
              { value: 300, name: "分类五" },
            ],
          },
        ],
      };

      option && myChart.setOption(option);
    },

    initLine() {
      let chartDom = document.getElementById("main3");
      let myChart = echarts.init(chartDom);
      let option;

      option = {
        tooltip: {
          trigger: "axis",
        },
        legend: {
          data: ["通知消息", "审批消息", "预警消息"],
        },
        grid: {
          left: "3%",
          right: "4%",
          bottom: "5%",
          top:"15%",
          containLabel: true,
        },
        xAxis: {
          type: "category",
          boundaryGap: false,
          data: ["1月", "2月", "3月", "4月", "5月", "6月", "7月"],
        },
        yAxis: {
          type: "value",
        },
        series: [
          {
            name: "通知消息",
            type: "line",
            stack: "Total",
            data: [120, 132, 101, 134, 90, 230, 210],
          },
          {
            name: "审批消息",
            type: "line",
            stack: "Total",
            data: [220, 182, 191, 234, 290, 330, 310],
          },
          {
            name: "预警消息",
            type: "line",
            stack: "Total",
            data: [150, 232, 201, 154, 190, 330, 410],
          },

        ],
      };

      option && myChart.setOption(option);
    },
    init() {
      this.initBar();
      this.initPie();
      this.initLine();
    },
  },
  created() {
    setTimeout(() => {
      this.init();
    }, 0);
  },
};
</script>

<style lang="less" scoped>
.content {
  height: 100%;
  width: 100%;
  margin-top: -10px;
  .top {
    display: flex;
    justify-content: space-between;
    .box {
      width: 20%;
      border-radius: 10px;
      padding: 10px;
      background-color: #fff;
      height: 100px;
      margin: 0 5px;
      .pic {
        display: flex;
        justify-content: space-between;
        .title {
          font-weight: bold;
        }
        .num {
          color: rgb(26, 250, 41);
          font-size: 18px;
          font-weight: bold;
          margin-top: 5px;
        }
        .num5 {
          color: rgb(216, 30, 6);
          font-size: 18px;
          font-weight: bold;
          margin-top: 5px;
        }
        .num2 {
          color: rgb(244, 234, 42);
          font-size: 18px;
          font-weight: bold;
          margin-top: 5px;
        }
        .num3 {
          color: rgb(18, 150, 219);
          font-size: 18px;
          font-weight: bold;
          margin-top: 5px;
        }
        .num4 {
          color: rgb(248, 219, 233);
          font-size: 18px;
          font-weight: bold;
          margin-top: 5px;
        }
      }
    }
  }
  .middle {
    margin: 10px;
    display: flex;
    justify-content: space-between;
  }
  .bottom {
    margin: 10px;
    display: flex;
    justify-content: space-between;
  }
}
</style>
