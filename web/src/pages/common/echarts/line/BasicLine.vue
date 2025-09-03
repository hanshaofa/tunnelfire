<template>
    <div class="basic-bar" ref="line"></div>
</template>
<script>
import * as echarts from 'echarts/core';
import { TooltipComponent, GridComponent, LegendComponent } from 'echarts/components';
import { LineChart } from 'echarts/charts';
import { CanvasRenderer } from 'echarts/renderers';

echarts.use([TooltipComponent, GridComponent, LineChart, CanvasRenderer, LegendComponent]);
export default {
    props: {
        series: {
            type: Array,
            default() {
                return [];
            }
        },
        legendList: {
            type: Array,
            default() {
                return [];
            }
        },
        xList: {
            type: Array,
            default() {
                return [];
            }
        },
        showLegend: {
            type: Boolean,
            default() {
                return true;
            }
        }
    },
    data() {
        return {
            myChart: null
        }
    },
    computed: {
        option() {
            let { series, legendList, xList, showLegend } = this;
            return {
                grid: {
                    left: '5%',
                    top: 30,
                    right: 0,
                    bottom: '15%'
                },
                legend: {
                    show: showLegend,
                    data: legendList,
                },
                tooltip: {
                    trigger: 'axis'
                },
                xAxis: {
                    type: 'category',
                    axisLabel: {
                        interval: 0,
                        rotate: 40
                    },
                    data: xList
                },
                yAxis: {
                    minInterval: 1
                },
                series
            };
        }
    },
    methods: {
        itemInfo() {
            return {
                type: 'line',
                data: []
            };
        },
        render() {
            this.option && this.myChart.setOption(this.option, {
                notMerge: true
            });
        },
        init() {
            this.$bus.$on("resize", (ev) => {
                this.myChart.resize();
            });
        }
    },
    mounted() {
        this.myChart = echarts.init(this.$refs.line);
        this.init();
        this.render();
        setTimeout(() => {
            this.myChart.resize();
        });
    },
    watch: {
        option: {
            handler() {
                this.render();
            },
            deep: true
        }
    },
    beforeDestroy() {
        this.myChart.dispose();
    }
}
</script>
<style lang="less" scoped></style>