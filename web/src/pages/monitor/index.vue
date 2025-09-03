<template>
  <div class="content">
    <div class="name">
      <span
        >当前泵房：
        <lk-choose
          v-model="id"
          :list="list"
          type="select"
          style="width: 280px"
          placeholder="请选择"
          @change="initList"
        >
        </lk-choose
      ></span>
      <div>
        <a-button size="small" type="primary" @click="goback(1)">返回</a-button>
        <a-button size="small" type="primary" @click="goback(2)"
          >配置系统</a-button
        >
        <span>{{ currentTime }}</span>
      </div>
    </div>
    <a-list
      :grid="{ gutter: 16, column: 2 }"
      :data-source="data"
      class="listBox"
      v-if="data && data.length"
    >
      <a-list-item slot="renderItem" slot-scope="item">
        <div class="box">
          <div class="dataBox">
            <i class="topL"></i>
            <i class="topR"></i>
            <i class="bottomR"></i>
            <i class="bottomL"></i>
            <div class="title">
              <b class="data-title-left fl">[</b>
              <span v-if="item.modelType == 'A'">主泵</span>
              <span v-if="item.modelType == 'B' && item.name == '排污泵'"
                >排污泵</span
              >
              <span v-if="item.modelType == 'B' && item.name == '稳压泵'"
                >稳压泵</span
              >
              <span v-if="item.modelType == 'C'">深井泵</span>
              <b class="data-title-right fr">]</b>
            </div>
            <!-- 主泵 -->
            <div style="padding: 20px 30px" v-if="item.modelType == 'A'">
              <div style="text-align: center">
                <img :src="img[0]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div style="width: 30%; height: 100%">
                  <p>电压：{{ item.voltage }} V</p>
                  <p>A相电流：{{ item.aPhaseCurrent }} A</p>
                  <p>B相电流：{{ item.bPhaseCurrent }} A</p>
                  <p>C相电流：{{ item.cPhaseCurrent }} A</p>
                  <p>管道压力：{{ item.pipePressure }} MP</p>
                </div>
                <div style="width: 30%; height: 100%">
                  <p>1号泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>2号泵状态：{{ item.twoPumpWorkStatus | beng_status }}</p>
                  <p>电源故障：{{ item.powerFault | gz_status }}</p>
                  <p>缺水故障：{{ item.waterShortageFault | gz_status }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => mainControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => mainControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    管道压力高限：
                    {{ item.highPressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 1)"
                      >设置</a-button
                    >
                  </p>
                  <a-modal
                    title="管道压力高限设置"
                    :visible="visible1"
                    @ok="handleOk1(3)"
                    @cancel="visible1 = false"
                  >
                    <span style="margin-left: 20px">管道压力高限：</span
                    ><a-input-number
                      :min="0"
                      v-model="tempValue"
                      style="width: 60%"
                    />
                  </a-modal>
                  <p>
                    管道压力低限：
                    {{ item.lowPressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 2)"
                      >设置</a-button
                    >
                  </p>
                  <a-modal
                    title="管道压力低限设置"
                    :visible="visible2"
                    @ok="handleOk1(4)"
                    @cancel="visible2 = false"
                  >
                    <span style="margin-left: 20px">管道压力低限：</span
                    ><a-input-number
                      :min="0"
                      v-model="tempValue"
                      style="width: 60%"
                    />
                  </a-modal>
                </div>
              </div>
            </div>
            <!-- 排污泵 -->
            <div
              style="padding: 20px 30px"
              v-if="item.modelType == 'B' && item.name == '排污泵'"
            >
              <div style="text-align: center">
                <img :src="img[2]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div class="deep" style="width: 30%; height: 100%">
                  <p>1号泵A相电流：{{ item.onePumpPhaseACurrent }} A</p>
                  <p>1号泵B相电流：{{ item.onePumpPhaseBCurrent }} A</p>
                  <p>1号泵C相电流：{{ item.onePumpPhaseCCurrent }} A</p>
                  <p>2号泵A相电流：{{ item.twoPumpPhaseACurrent }} A</p>
                  <p>2号泵B相电流：{{ item.twoPumpPhaseBCurrent }} A</p>
                  <p>2号泵C相电流：{{ item.twoPumpPhaseCCurrent }} A</p>
                </div>
                <div class="deep" style="width: 30%; height: 100%">
                  <p>污水液位：{{ item.sewageLevel }} m</p>
                  <p>1号泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>2号泵状态：{{ item.twoPumpWorkStatus | beng_status }}</p>
                  <p>1号泵故障类型：{{ item.onePumpFaultCode }}</p>
                  <p>2号泵故障类型：{{ item.twoPumpFaultCode }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => sewageControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => sewageControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    污水液位高限：

                    {{ item.highSewageLevelValue || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 5)"
                      >设置</a-button
                    >

                    <a-modal
                      title="污水液位高限设置"
                      :visible="visible3"
                      @ok="handleOk1(5)"
                      @cancel="visible3 = false"
                    >
                      <span style="margin-left: 20px">污水液位高限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                  <p>
                    污水液位低限：
                    {{ item.lowSewageLevelValue || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 6)"
                      >设置</a-button
                    >

                    <a-modal
                      title="污水液位低限设置"
                      :visible="visible4"
                      @ok="handleOk1(6)"
                      @cancel="visible4 = false"
                    >
                      <span style="margin-left: 20px">污水液位低限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                </div>
              </div>
            </div>
            <!-- 稳压泵 -->
            <div
              style="padding: 20px 30px"
              v-if="item.modelType == 'B' && item.name == '稳压泵'"
            >
              <div style="text-align: center">
                <img :src="img[3]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div class="deep" style="width: 30%; height: 100%">
                  <p>1号泵A相电流：{{ item.onePumpPhaseACurrent }} A</p>
                  <p>1号泵B相电流：{{ item.onePumpPhaseBCurrent }} A</p>
                  <p>1号泵C相电流：{{ item.onePumpPhaseCCurrent }} A</p>
                  <p>2号泵A相电流：{{ item.twoPumpPhaseACurrent }} A</p>
                  <p>2号泵B相电流：{{ item.twoPumpPhaseBCurrent }} A</p>
                  <p>2号泵C相电流：{{ item.twoPumpPhaseCCurrent }} A</p>
                </div>
                <div class="deep" style="width: 30%; height: 100%">
                  <p>管道压力：{{ item.pipePressure }} MP</p>
                  <p>1号泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>2号泵状态：{{ item.twoPumpWorkStatus | beng_status }}</p>
                  <p>1号泵故障类型：{{ item.onePumpFaultCode }}</p>
                  <p>2号泵故障类型：{{ item.twoPumpFaultCode }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => pipeControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => pipeControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    管道压力高限：

                    {{ item.highPipePressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 7)"
                      >设置</a-button
                    >

                    <a-modal
                      title="管道压力高限设置"
                      :visible="visible5"
                      @ok="handleOk1(7)"
                      @cancel="visible5 = false"
                    >
                      <span style="margin-left: 20px">管道压力高限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                  <p>
                    管道压力低限：

                    {{ item.lowPipePressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 8)"
                      >设置</a-button
                    >

                    <a-modal
                      title="管道压力低限设置"
                      :visible="visible6"
                      @ok="handleOk1(8)"
                      @cancel="visible6 = false"
                    >
                      <span style="margin-left: 20px">管道压力低限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                </div>
              </div>
            </div>
            <!-- 深井泵 -->
            <div style="padding: 20px 30px" v-if="item.modelType == 'C'">
              <div style="text-align: center">
                <img :src="img[1]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div class="deep" style="width: 30%; height: 100%">
                  <p>A相电流：{{ item.onePumpPhaseACurrent }} A</p>
                  <p>B相电流：{{ item.onePumpPhaseBCurrent }} A</p>
                  <p>C相电流：{{ item.onePumpPhaseCCurrent }} A</p>
                  <p>AB相电压：{{ item.uABVoltage }} V</p>
                  <p>BC相电压：{{ item.uCBVoltage }} V</p>
                  <p>AC相电压：{{ item.uCAVoltage }} V</p>
                </div>
                <div style="width: 30%; height: 100%">
                  <p>水箱液位：{{ item.waterLevel }} m</p>
                  <p>深井泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>故障类型：{{ item.onePumpFaultCode }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => deepControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => deepControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    水箱液位高限：

                    {{ item.highWaterLevel || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 3)"
                      >设置</a-button
                    >

                    <a-modal
                      title="水箱液位高限设置"
                      :visible="visible7"
                      @ok="handleOk1(9)"
                      @cancel="visible7 = false"
                    >
                      <span style="margin-left: 20px">水箱液位高限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                  <p>
                    水箱液位低限：

                    {{ item.lowWaterLevel || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 4)"
                      >设置</a-button
                    >

                    <a-modal
                      title="水箱液位低限设置"
                      :visible="visible8"
                      @ok="handleOk1(10)"
                      @cancel="visible8 = false"
                    >
                      <span style="margin-left: 20px">水箱液位低限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </a-list-item>
    </a-list>
    <!-- <a-empty v-else description="设备连接错误" style="margin-top: 100px">
      </a-empty> -->

    <a-list
      :grid="{ gutter: 16, column: 2 }"
      :data-source="data2"
      class="listBox"
      v-else
    >
      <a-list-item slot="renderItem" slot-scope="item">
        <div class="box">
          <div class="dataBox">
            <i class="topL"></i>
            <i class="topR"></i>
            <i class="bottomR"></i>
            <i class="bottomL"></i>
            <div class="title">
              <b class="data-title-left fl">[</b>
              <span v-if="item.modelType == 'A'">主泵</span>
              <span v-if="item.modelType == 'B' && item.name == '排污泵'"
                >排污泵</span
              >
              <span v-if="item.modelType == 'B' && item.name == '稳压泵'"
                >稳压泵</span
              >
              <span v-if="item.modelType == 'C'">深井泵</span>
              <b class="data-title-right fr">]</b>
            </div>
            <!-- 主泵 -->
            <div style="padding: 20px 30px" v-if="item.modelType == 'A'">
              <div style="text-align: center">
                <img :src="img[0]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div style="width: 30%; height: 100%">
                  <p>电压：{{ item.voltage }} V</p>
                  <p>A相电流：{{ item.aPhaseCurrent }} A</p>
                  <p>B相电流：{{ item.bPhaseCurrent }} A</p>
                  <p>C相电流：{{ item.cPhaseCurrent }} A</p>
                  <p>管道压力：{{ item.pipePressure }} MP</p>
                </div>
                <div style="width: 30%; height: 100%">
                  <p>1号泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>2号泵状态：{{ item.twoPumpWorkStatus | beng_status }}</p>
                  <p>电源故障：{{ item.powerFault | gz_status }}</p>
                  <p>缺水故障：{{ item.waterShortageFault | gz_status }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => mainControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => mainControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    管道压力高限：
                    {{ item.highPressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 1)"
                      >设置</a-button
                    >
                  </p>
                  <a-modal
                    title="管道压力高限设置"
                    :visible="visible1"
                    @ok="handleOk1(3)"
                    @cancel="visible1 = false"
                  >
                    <span style="margin-left: 20px">管道压力高限：</span
                    ><a-input-number
                      :min="0"
                      v-model="tempValue"
                      style="width: 60%"
                    />
                  </a-modal>
                  <p>
                    管道压力低限：
                    {{ item.lowPressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 2)"
                      >设置</a-button
                    >
                  </p>
                  <a-modal
                    title="管道压力低限设置"
                    :visible="visible2"
                    @ok="handleOk1(4)"
                    @cancel="visible2 = false"
                  >
                    <span style="margin-left: 20px">管道压力低限：</span
                    ><a-input-number
                      :min="0"
                      v-model="tempValue"
                      style="width: 60%"
                    />
                  </a-modal>
                </div>
              </div>
            </div>
            <!-- 排污泵 -->
            <div
              style="padding: 20px 30px"
              v-if="item.modelType == 'B' && item.name == '排污泵'"
            >
              <div style="text-align: center">
                <img :src="img[2]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div class="deep" style="width: 30%; height: 100%">
                  <p>1号泵A相电流：{{ item.onePumpPhaseACurrent }} A</p>
                  <p>1号泵B相电流：{{ item.onePumpPhaseBCurrent }} A</p>
                  <p>1号泵C相电流：{{ item.onePumpPhaseCCurrent }} A</p>
                  <p>2号泵A相电流：{{ item.twoPumpPhaseACurrent }} A</p>
                  <p>2号泵B相电流：{{ item.twoPumpPhaseBCurrent }} A</p>
                  <p>2号泵C相电流：{{ item.twoPumpPhaseCCurrent }} A</p>
                </div>
                <div class="deep" style="width: 30%; height: 100%">
                  <p>污水液位：{{ item.sewageLevel }} m</p>
                  <p>1号泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>2号泵状态：{{ item.twoPumpWorkStatus | beng_status }}</p>
                  <p>1号泵故障类型：{{ item.onePumpFaultCode }}</p>
                  <p>2号泵故障类型：{{ item.twoPumpFaultCode }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => sewageControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => sewageControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    污水液位高限：

                    {{ item.highSewageLevelValue || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 5)"
                      >设置</a-button
                    >

                    <a-modal
                      title="污水液位高限设置"
                      :visible="visible3"
                      @ok="handleOk1(5)"
                      @cancel="visible3 = false"
                    >
                      <span style="margin-left: 20px">污水液位高限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                  <p>
                    污水液位低限：
                    {{ item.lowSewageLevelValue || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 6)"
                      >设置</a-button
                    >

                    <a-modal
                      title="污水液位低限设置"
                      :visible="visible4"
                      @ok="handleOk1(6)"
                      @cancel="visible4 = false"
                    >
                      <span style="margin-left: 20px">污水液位低限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                </div>
              </div>
            </div>
            <!-- 稳压泵 -->
            <div
              style="padding: 20px 30px"
              v-if="item.modelType == 'B' && item.name == '稳压泵'"
            >
              <div style="text-align: center">
                <img :src="img[3]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div class="deep" style="width: 30%; height: 100%">
                  <p>1号泵A相电流：{{ item.onePumpPhaseACurrent }} A</p>
                  <p>1号泵B相电流：{{ item.onePumpPhaseBCurrent }} A</p>
                  <p>1号泵C相电流：{{ item.onePumpPhaseCCurrent }} A</p>
                  <p>2号泵A相电流：{{ item.twoPumpPhaseACurrent }} A</p>
                  <p>2号泵B相电流：{{ item.twoPumpPhaseBCurrent }} A</p>
                  <p>2号泵C相电流：{{ item.twoPumpPhaseCCurrent }} A</p>
                </div>
                <div class="deep" style="width: 30%; height: 100%">
                  <p>管道压力：{{ item.pipePressure }} MP</p>
                  <p>1号泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>2号泵状态：{{ item.twoPumpWorkStatus | beng_status }}</p>
                  <p>1号泵故障类型：{{ item.onePumpFaultCode }}</p>
                  <p>2号泵故障类型：{{ item.twoPumpFaultCode }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => pipeControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => pipeControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    管道压力高限：

                    {{ item.highPipePressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 7)"
                      >设置</a-button
                    >

                    <a-modal
                      title="管道压力高限设置"
                      :visible="visible5"
                      @ok="handleOk1(7)"
                      @cancel="visible5 = false"
                    >
                      <span style="margin-left: 20px">管道压力高限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                  <p>
                    管道压力低限：

                    {{ item.lowPipePressureValue || 0 }} MP
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 8)"
                      >设置</a-button
                    >

                    <a-modal
                      title="管道压力低限设置"
                      :visible="visible6"
                      @ok="handleOk1(8)"
                      @cancel="visible6 = false"
                    >
                      <span style="margin-left: 20px">管道压力低限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                </div>
              </div>
            </div>
            <!-- 深井泵 -->
            <div style="padding: 20px 30px" v-if="item.modelType == 'C'">
              <div style="text-align: center">
                <img :src="img[1]" alt="" style="height: 150px" />
              </div>
              <div
                style="
                  display: flex;
                  margin: 20px 10px 0 10px;
                  align-items: center;
                  height: 120px;
                "
              >
                <div class="deep" style="width: 30%; height: 100%">
                  <p>A相电流：{{ item.onePumpPhaseACurrent }} A</p>
                  <p>B相电流：{{ item.onePumpPhaseBCurrent }} A</p>
                  <p>C相电流：{{ item.onePumpPhaseCCurrent }} A</p>
                  <p>AB相电压：{{ item.uABVoltage }} V</p>
                  <p>BC相电压：{{ item.uCBVoltage }} V</p>
                  <p>AC相电压：{{ item.uCAVoltage }} V</p>
                </div>
                <div style="width: 30%; height: 100%">
                  <p>水箱液位：{{ item.waterLevel }} m</p>
                  <p>深井泵状态：{{ item.onePumpWorkStatus | beng_status }}</p>
                  <p>故障类型：{{ item.onePumpFaultCode }}</p>
                  <p>
                    主备选择状态：{{
                      item.masterSlaveSelectionStatus | zb_status
                    }}
                  </p>
                </div>
                <div style="width: 40%; height: 100%">
                  <p>
                    启停状态：
                    <span
                      v-if="
                        item.onePumpWorkStatus == 1 ||
                        item.twoPumpWorkStatus == 1
                      "
                      >运行</span
                    >
                    <span v-else>停止</span>
                    <a-popconfirm
                      placement="left"
                      title="确定切换启停状态吗?"
                      style="margin-left: 16px"
                      @confirm="() => deepControl(item, 1)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    手/自模式：
                    {{ item.workMode | work_mode | showData("暂无") }}
                    <a-popconfirm
                      placement="left"
                      title="确定切换手/自模式吗?"
                      style="margin-left: 10px"
                      @confirm="() => deepControl(item, 2)"
                    >
                      <a-button type="primary" size="small">切换</a-button>
                    </a-popconfirm>
                  </p>
                  <p>
                    水箱液位高限：

                    {{ item.highWaterLevel || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 3)"
                      >设置</a-button
                    >

                    <a-modal
                      title="水箱液位高限设置"
                      :visible="visible7"
                      @ok="handleOk1(9)"
                      @cancel="visible7 = false"
                    >
                      <span style="margin-left: 20px">水箱液位高限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                  <p>
                    水箱液位低限：

                    {{ item.lowWaterLevel || 0 }} M
                    <a-button
                      type="primary"
                      size="small"
                      style="margin-left: 10px"
                      @click="setTempValue(item, 4)"
                      >设置</a-button
                    >

                    <a-modal
                      title="水箱液位低限设置"
                      :visible="visible8"
                      @ok="handleOk1(10)"
                      @cancel="visible8 = false"
                    >
                      <span style="margin-left: 20px">水箱液位低限：</span
                      ><a-input-number
                        :min="0"
                        v-model="tempValue"
                        style="width: 60%"
                      />
                    </a-modal>
                  </p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </a-list-item>
    </a-list>
  </div>
</template>

<script>
export default {
  data() {
    return {
      ip: "",
      visible1: false,
      visible2: false,
      visible3: false,
      visible4: false,
      visible5: false,
      visible6: false,
      visible7: false,
      visible8: false,

      tempValue: "",
      id: "",
      list: [],
      currentTime: "",
      intervalId: null,
      intervalData: null,
      img: [
        "/static/images/beng2.png",
        "/static/images/深井泵系统_水厂.png",
        "/static/images/稳压泵.png",
        "/static/images/jockey-pump.png",
      ],

      data: [],
      data2: [
        {
          modelType: "A",
          name: "主泵",
        },
        {
          modelType: "B",
          name: "排污泵",
        },
        {
          modelType: "B",
          name: "稳压泵",
        },
        {
          modelType: "C",
          name: "深井泵",
        },
      ],
    };
  },
  methods: {
    handleOk1(e) {
      let params = {
        ip: this.ip,
      };
      if (e == 3) {
        params.high = this.tempValue;
        this.$api.control.plcControl1(params).then((json) => {
          this.visible1 = false;
        });
      }
      if (e == 4) {
        params.low = this.tempValue;
        this.$api.control.plcControl1(params).then((json) => {
          this.visible2 = false;
        });
      }
      if (e == 5) {
        params.high = this.tempValue;
        this.$api.control.plcControl3(params).then((json) => {
          this.visible3 = false;
        });
      }
      if (e == 6) {
        params.low = this.tempValue;
        this.$api.control.plcControl3(params).then((json) => {
          this.visible4 = false;
        });
      }
      if (e == 7) {
        params.high = this.tempValue;
        this.$api.control.plcControl4(params).then((json) => {
          this.visible5 = false;
        });
      }
      if (e == 8) {
        params.low = this.tempValue;
        this.$api.control.plcControl4(params).then((json) => {
          this.visible6 = false;
        });
      }
      if (e == 9) {
        params.high = this.tempValue;
        this.$api.control.plcControl2(params).then((json) => {
          this.visible7 = false;
        });
      }
      if (e == 10) {
        params.low = this.tempValue;
        this.$api.control.plcControl2(params).then((json) => {
          this.visible8 = false;
        });
      }
    },

    goback(e) {
      if (e == 1) {
        this.$router.go(-1);
      } else {
        this.$router.push("/monitor");
      }
    },
    setTempValue(item, e) {
      this.ip = item.ip;
      if (e == 1) {
        this.tempValue = item.highPressureValue;
        this.visible1 = true;
      }
      if (e == 2) {
        this.tempValue = item.lowPressureValue;
        this.visible2 = true;
      }
      if (e == 3) {
        this.tempValue = item.highWaterLevel;
        this.visible7 = true;
      }
      if (e == 4) {
        this.tempValue = item.lowWaterLevel;
        this.visible8 = true;
      }
      if (e == 5) {
        this.tempValue = item.highSewageLevelValue;
        this.visible3 = true;
      }
      if (e == 6) {
        this.tempValue = item.lowSewageLevelValue;
        this.visible4 = true;
      }
      if (e == 7) {
        this.tempValue = item.highPipePressureValue;
        this.visible5 = true;
      }
      if (e == 8) {
        this.tempValue = item.lowPipePressureValue;
        this.visible6 = true;
      }
    },

    mainControl(item, e) {
      let params = {
        ip: item.ip,
      };
      if (e == 1) {
        params.power =  item.power == 1 ? 0 : 1;
        this.$api.control
          .plcControl1(params)
          .then()
          .catch((err) => (item.power = !item.power));
      }
      if (e == 2) {
        params.workMode = item.workMode == 1 ? 0 : 1;
        this.$api.control
          .plcControl1(params)
          .then()
          .catch((err) => (item.workMode = !item.workMode));
      }
    },
    deepControl(item, e) {
      let params = {
        ip: item.ip,
      };
      if (e == 1) {
        params.power = item.power == 1 ? 0 : 1;
        this.$api.control
          .plcControl2(params)
          .then()
          .catch((err) => (item.power = !item.power));
      }
      if (e == 2) {
        params.workMode = item.workMode == 1 ? 0 : 1;
        this.$api.control
          .plcControl2(params)
          .then()
          .catch((err) => (item.workMode = !item.workMode));
      }
    },
    sewageControl(item, e) {
      let params = {
        ip: item.ip,
      };
      if (e == 1) {
        params.power =  item.power == 1 ? 0 : 1;
        this.$api.control
          .plcControl3(params)
          .then()
          .catch((err) => (item.power = !item.power));
      }
      if (e == 2) {
        params.workMode = item.workMode == 1 ? 0 : 1;
        this.$api.control
          .plcControl3(params)
          .then()
          .catch((err) => (item.workMode = !item.workMode));
      }
      if (e == 3) {
        params.high = item.highSewageLevelValue;
        this.$api.control
          .plcControl3(params)
          .then()
          .catch((err) => (item.highSewageLevelValue = this.tempValue));
      }
      if (e == 4) {
        params.high = item.lowSewageLevelValue;
        this.$api.control
          .plcControl3(params)
          .then()
          .catch((err) => (item.lowSewageLevelValue = this.tempValue));
      }
    },
    pipeControl(item, e) {
      let params = {
        ip: item.ip,
      };
      if (e == 1) {
        params.power =  item.power == 1 ? 0 : 1;
        this.$api.control
          .plcControl4(params)
          .then()
          .catch((err) => (item.power = !item.power));
      }
      if (e == 2) {
        params.workMode = item.workMode == 1 ? 0 : 1;
        this.$api.control
          .plcControl4(params)
          .then()
          .catch((err) => (item.workMode = !item.workMode));
      }
      if (e == 3) {
        params.high = item.highPipePressureValue;
        this.$api.control
          .plcControl4(params)
          .then()
          .catch((err) => (item.highPipePressureValue = this.tempValue));
      }
      if (e == 4) {
        params.high = item.lowPipePressureValue;
        this.$api.control
          .plcControl4(params)
          .then()
          .catch((err) => (item.lowPipePressureValue = this.tempValue));
      }
    },

    updateTime() {
      this.currentTime = this.formatTime(new Date());
    },
    formatTime(date) {
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, "0");
      const day = String(date.getDate()).padStart(2, "0");
      const hours = String(date.getHours()).padStart(2, "0");
      const minutes = String(date.getMinutes()).padStart(2, "0");
      const seconds = String(date.getSeconds()).padStart(2, "0");

      return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
    },
    initList(id) {
      this.data = [];
      this.initData(id);
      clearInterval(this.intervalData);
      this.intervalData = null;
      this.intervalData = setInterval(() => {
        this.$api.scene
          .queryTunnelConfigList({
            current: 1,
            pageSize: 999,
            tunnelId: id,
          })
          .then((json) => {
            this.data = [];
            json.data.list.forEach((item) => {
              if (item.plcType == "A") {
                let params = JSON.parse(
                  localStorage.getItem(item.plcIp + "主泵")
                );
                //   params.workMode = params.workMode == "0" ? false : true;
                this.data.push(params);
              }

              if (item.plcType == "C") {
                let params = JSON.parse(
                  localStorage.getItem(item.plcIp + "深井泵")
                );
                //   params.workMode = params.workMode == "0" ? false : true;
                this.data.push(params);
              }
              if (item.plcType == "B") {
                let params1 = JSON.parse(
                  localStorage.getItem(item.plcIp + "稳压泵")
                );
                //   params1.workMode = params1.workMode == "0" ? false : true;
                let params2 = JSON.parse(
                  localStorage.getItem(item.plcIp + "排污泵")
                );
                //   params2.workMode = params2.workMode == "0" ? false : true;
                this.data.push(params1);
                this.data.push(params2);
              }
            });
          });
      }, 1000);
    },
    initData(id) {
      this.$api.scene.pumpDataInit(id).then((json) => {
        console.log("json", json);
      });
    },
  },
  created() {
    this.$bus.$emit("changeHeight", true);
    this.updateTime(); // 初始化时间
    this.intervalId = setInterval(this.updateTime, 1000); // 每秒更新

    this.$api.scene.queryTunnelAll().then((json) => {
      if (json.data && json.data.length) {
        this.id = json.data[0].id;
        this.initList(this.id);
        this.initData(this.id);
        this.list = json.data.map((item) => ({
          value: item.id,
          label: item.name,
        }));
      }
    });
  },
  beforeDestroy() {
    clearInterval(this.intervalId); // 销毁时清除定时器
    clearInterval(this.intervalData); // 销毁时清除定时器
    this.$bus.$emit("changeHeight", false);
  },
};
</script>

<style lang="less" scoped>
.content {
  -webkit-user-select: none; /* Safari */
  -moz-user-select: none; /* Firefox */
  -ms-user-select: none; /* Internet Explorer/Edge */

  .name {
    color: #fff;
    display: flex;
    justify-content: space-between;
    padding: 30px 20px 10px 20px;
  }

  height: 100%;
  width: 100%;
  background-color: #002140;
  .listBox {
    height: calc(~"100% - 80px");
    overflow-y: auto;
    overflow-x: hidden;
  }

  /** 滚动条样式 */
  .listBox::-webkit-scrollbar {
    /*滚动条整体样式*/
    width: 10px;
    /*高宽分别对应横竖滚动条的尺寸*/
    height: 5px;
  }

  .listBox::-webkit-scrollbar {
    /*滚动条整体样式*/
    // width: 5px !important;
    min-width: 0px;
    border: 1px solid #1b2535 !important;
    border-left: none !important;
    background: #0b879c;
    /*高宽分别对应横竖滚动条的尺寸*/
    // height: 5px;
  }

  .listBox::-webkit-scrollbar-thumb {
    /*滚动条里面小方块*/
    border-radius: 5px;
    -webkit-box-shadow: inset 0 0 5px #0b879c;
    background: #0b879c;
  }

  .listBox::-webkit-scrollbar-track {
    /*滚动条里面轨道*/
    -webkit-box-shadow: inset 0 0 5px #1d2d3c;
    background: #1d2d3c;
  }

  .box {
    color: #fff;
    height: calc(~"100% - 40px");
    width: 100%;
    padding: 20px 20px 0 20px;
    .dataBox {
      width: 100%;
      height: 400px;
      border: 2px solid #032d60;
      box-shadow: inset 0 0 30px #07417a;
      position: relative;
      .title {
        text-align: center;
        background-color: rgb(5, 33, 57);
        margin: 0 10px;
        width: 250px;
        margin: -18px auto 0 auto;
        color: #26c6f0;
        font-size: 20px;
        letter-spacing: 4px;
        .fl {
          float: left;
          font-size: 20px;
          color: #26c6f0;
        }
        .fr {
          float: right;
          font-size: 20px;
          color: #26c6f0;
        }
      }
      .topL {
        width: 20px;
        height: 20px;
        border-top-width: 2px;
        border-top-color: #26c6f0;
        border-top-style: solid;
        border-left-width: 2px;
        border-left-color: #26c6f0;
        border-left-style: solid;
        position: absolute;
        top: -2px;
        left: -2px;
      }
      .topR {
        width: 20px;
        height: 20px;
        border-top-width: 2px;
        border-top-color: #26c6f0;
        border-top-style: solid;
        border-right-width: 2px;
        border-right-color: #26c6f0;
        border-right-style: solid;
        position: absolute;
        top: -2px;
        right: -2px;
      }
      .bottomL {
        width: 20px;
        height: 20px;
        border-bottom-width: 2px;
        border-bottom-color: #26c6f0;
        border-bottom-style: solid;
        border-left-width: 2px;
        border-left-color: #26c6f0;
        border-left-style: solid;
        position: absolute;
        bottom: -2px;
        left: -2px;
      }
      .bottomR {
        width: 20px;
        height: 20px;
        border-bottom-width: 2px;
        border-bottom-color: #26c6f0;
        border-bottom-style: solid;
        border-right-width: 2px;
        border-right-color: #26c6f0;
        border-right-style: solid;
        position: absolute;
        bottom: -2px;
        right: -2px;
      }
    }
  }
}

:deep(.ant-select-selection) {
  background-color: #07417a;
  border: none;
  color: #fff;
}

.deep {
  width: 33%;
  height: 100%;
  p {
    margin-bottom: 10px;
  }
}

:deep(.ant-empty-description) {
  color: #fff;
}
</style>
