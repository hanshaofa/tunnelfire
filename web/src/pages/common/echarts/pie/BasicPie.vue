<template>
    <div class="basic-bar" ref="pie"></div>
</template>
<script>
import * as echarts from 'echarts/core';
import { TitleComponent, TooltipComponent, LegendComponent } from 'echarts/components';
import { PieChart } from 'echarts/charts';
import { LabelLayout } from 'echarts/features';
import { CanvasRenderer } from 'echarts/renderers';

echarts.use([TitleComponent, TooltipComponent, LegendComponent, PieChart, CanvasRenderer, LabelLayout]);
export default {
    props: {
        series: {
            type: Array,
            default() {
                return [];
            }
        }
    },
    data() {
        return {
            info: {
                type: 'pie',
                radius: '80%',
                data: [],
                label: {
                    normal: {
                        formatter: function(e) {
                            let data = e.data;
                            if(data.value == 0) {
                                data.labelLine.show = false
                                data.label.show = false
                                return `${data.name} 数量: ${data.value}`
                            } else {
                                return `${data.name} 数量: ${data.value}`
                            }
                        }
                    },
                },
                emphasis: {
                    itemStyle: {
                        shadowBlur: 10,
                        shadowOffsetX: 0,
                        shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                }
            },
            myChart: null
        }
    },
    computed: {
        option() {
            let { series } = this;
            series = Object.assign({}, this.info, { data: series })
            return {
                grid: {
                    left: 30,
                    top: 20,
                    right: 0,
                    bottom: 20
                },
                legend: {
                    orient: '',
                    x: 'right',
                    y: 'center',
                },
                tooltip: {},
                series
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
        this.myChart = echarts.init(this.$refs.pie);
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