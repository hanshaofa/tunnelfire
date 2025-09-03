<template>
    <div class="basic-circur" ref="pie"></div>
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
        },
        titleData: {
            type: Object,
            default() {
                return {}
            }
        },
        fontSize: {
            type: Number,
            default() {
                return 16
            }
        }
    },
    data() {
        return {
            info: {
                type: 'pie',
                radius: ['66%', '75%'],
                itemStyle: {
                    borderRadius: 10,
                    borderColor: '#fff',
                    borderWidth: 0
                },
                data: [],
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
            let { series, titleData, fontSize } = this;
            series = Object.assign(
                {
                    label: {//将视觉引导图关闭
                        show: false,
                    }
                }, this.info, { data: series })
            return {
                title: [{
                    text: `${titleData.percent}%`,
                    left: 'center',
                    top: '38%',
                    textStyle: {
                        color: titleData.color,
                        fontSize: `${fontSize}`
                    }
                }, {
                    text: titleData.title,
                    left: 'center',
                    top: '50%',
                    textStyle: {
                        color: titleData.color,
                        fontSize: `${fontSize}`
                    }
                }],
                grid: {
                    left: 30,
                    top: 20,
                    right: 0,
                    bottom: 20
                },

                tooltip: {
                   show:false 
                },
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