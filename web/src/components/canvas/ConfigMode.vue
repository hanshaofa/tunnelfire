<template>
    <canvas class="config-mode" :width="width" :height="height" ref="mode"></canvas>
</template>
<script>
export default {
    props: {
        width: {
            type: Number,
            default() {
                return 0
            }
        },
        height: {
            type: Number,
            default() {
                return 0
            }
        },
        mode: {
            type: String,
            default() {
                return 'light';
            },
            validator(value) {
                return ["light", "dark", 'SideLayout', 'BasicLayout', 'MixLayout', 'DualMenuLayout', 'notice', 'message'].indexOf(value) !== -1;
            },
        }
    },
    data() {
        let { width, height } = this;
        return {
            options: {
                light: [
                    { x: 0, y: 0, w: width, h: 10, color: '#fff' },
                    { x: 0, y: 0, w: 13, h: height, color: '#fff' }
                ],
                dark: [
                    { x: 13, y: 0, w: width, h: 10, color: '#001529' },
                    { x: 0, y: 0, w: 13, h: height, color: '#001529' }
                ],
                SideLayout: [
                    { x: 13, y: 0, w: width, h: 10, color: '#fff' },
                    { x: 0, y: 0, w: 13, h: height, color: '#001529' }
                ],
                BasicLayout: [
                    { x: 0, y: 0, w: width, h: 10, color: '#001529' },
                ],
                MixLayout: [
                    { x: 0, y: 0, w: width, h: 10, color: '#001529' },
                    { x: 0, y: 10, w: 13, h: height, color: '#fff' }
                ],
                DualMenuLayout: [
                    { x: 0, y: 0, w: 8, h: height, color: '#001529' },
                    { x: 8, y: 0, w: width, h: 10, color: '#fff' },
                    { x: 8, y: 0, w: 6, h: height, color: '#fff' }
                ],
                notice: [
                    { x: 20, y: 5, w: 22, h: 6, color: '#fff' }
                ],
                message: [
                    { x: 12, y: 5, w: 18, h: 5, color: '#fff' }
                ]
            }
        }
    },
    methods: {
        render() {
            let { mode, options } = this;
            let ctx = this.$refs.mode.getContext("2d");
            options[mode].forEach(item => {
                this.draw(ctx, item);
            });
        },
        draw(ctx, { x, y, w, h, color }) {
            ctx.fillStyle = color;
            ctx.fillRect(x, y, w, h);
        }
    },
    mounted() {
        this.render();
    }
}
</script>
<style lang="less" scoped>
.config-mode {
    border-radius: 3px;
    background-color: #f0f2f5;
}
</style>