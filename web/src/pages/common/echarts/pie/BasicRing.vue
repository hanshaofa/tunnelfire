<template>
    <div class="basic-bar" ref="pie"></div>
</template>
<script>
import * as echarts from 'echarts/core';
import { TitleComponent, TooltipComponent, GridComponent, LegendComponent } from 'echarts/components';
import { PieChart } from 'echarts/charts';
import { LabelLayout } from 'echarts/features';
import { CanvasRenderer } from 'echarts/renderers';

echarts.use([TitleComponent, TooltipComponent, LegendComponent, GridComponent, PieChart, CanvasRenderer, LabelLayout]);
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
                radius: ['40%', '70%'],
                data: [],
                emphasis: {
                    itemStyle: {
                        shadowBlur: 10,
                        shadowOffsetX: 0,
                        shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                },
                label:{
                    formatter: '{b} : {d}%'
                }
            },
            myChart: null
        }
    },
    computed: {
        option() {
            let { series } = this;
            series = Object.assign({}, this.info, { data: series, center: ['60%', '50%'] })
            return {
                grid: {
                    left: 30,
                    top: 20,
                    right: 0,
                    bottom: 20
                },
                legend: {
                    orient: 'horizontal',
                    top: 'top',
                    type: 'scroll',
                    itemWidth: 10,
                    itemHeight: 10
                },
                color: ['#3F77FF', '#FC9A28', '#36B9F1', '#4CE795', '#8479FF'],
                tooltip: {
                    // formatter: (params) => {
                    //     const itemData = params.data;
                    //     const itemName = `<span style="margin-left: 4px;">${itemData.name}</span>`;
                    //     const percent = (params.percent).toFixed(2);
                    //     const itemValue = `<span style="margin-left: 20px; font-weight: bold;">${percent}%, ${itemData.value}</span>`;
                    //     return `${params.marker}${itemName}${itemValue}`;
                    // }
                },
                series
            };
        }
    },
    methods: {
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
<style lang="less" scoped></style>