<template>
    <div class="basic-bar" ref="bar"></div>
</template>
<script>
import * as echarts from 'echarts/core';
import { TooltipComponent, GridComponent, LegendComponent, DatasetComponent } from 'echarts/components';
import { BarChart } from 'echarts/charts';
import { CanvasRenderer } from 'echarts/renderers';

echarts.use([TooltipComponent, GridComponent, BarChart, CanvasRenderer, LegendComponent, DatasetComponent]);
export default {
    props: {
        dataset: {
            type: Object,
            default() {
                return {
                    dimensions: [],
                    source: []
                }
            }
        },
        seriesNumber: {
            type: Number,
            default() {
                return 1;
            }
        },
        showLegend: {
            type: Boolean,
            default() {
                return true;
            }
        },
        barColor: {
            type: String,
            default() {
                return '#5470C6';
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
            let { dataset, showLegend } = this;
            // series = Object.assign({}, this.info, { data: series })
            return {
                grid: {
                    left: '8%',
                    top: 20,
                    right: 0,
                    bottom: '25%'
                },
                legend: {
                    show: showLegend
                },
                tooltip: {},
                xAxis: {
                    type: 'category',
                    axisLabel: {
                        interval: 0,
                        rotate: 40
                    }
                },
                yAxis: {
                    minInterval: 1
                },
                series: {
                    type: 'bar',
                    // data: [],
                    itemStyle: {
                        normal: {
                            color: this.barColor,
                            label: {
                                show: true,
                                position: 'top',
                                textStyle: {
                                    color: 'black',
                                    fontSize: 12
                                }
                            }
                        }
                    }
                },
                dataset
            };
        }
    },
    methods: {
        render() {
            this.option && this.myChart.setOption(this.option);
        },
        init() {
            this.$bus.$on("resize", (ev) => {
                this.myChart.resize();
            });
        }
    },
    mounted() {
        this.myChart = echarts.init(this.$refs.bar);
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
<style lang="less" scoped>

</style>