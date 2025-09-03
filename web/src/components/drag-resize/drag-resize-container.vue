<template>
    <div class="drag-resize-container">
        <slot></slot>
        <span class="vLine-line" v-for="item in vLine"
            :style="{ left: `${item.left}px`, top: `${item.top}px`, width: `${item.length}px` }"></span>
        <span class="hLine-line" v-for="item in hLine"
            :style="{ left: `${item.left}px`, top: `${item.top}px`, height: `${item.length}px` }"></span>
    </div>
</template>
<script>
export default {
    props: {
        line: {
            type: Boolean,
            required: false,
            default() {
                return true;
            }
        },
        snap: {
            type: Boolean,
            required: false,
            default() {
                return false;
            }
        },
        snapTolerance: {
            type: Number,
            required: false,
            default() {
                return 5;
            }
        },
    },
    provide() {
        return {
            container: this
        }
    },
    data() {
        return {
            vLine: [],
            hLine: [],
            map: new Map()
        }
    },
    methods: {
        calculateSite(id) {
            let vList = [];
            let hList = [];
            let list = this.$slots.default.filter(item => item.componentInstance._uid != id).map(item => this.calculatePosition(item.componentInstance.rect));
            if (list.length > 0) {
                vList = list.map(item => item.v).reduce((a, b) => a.concat(b));
                hList = list.map(item => item.h).reduce((a, b) => a.concat(b));
            }
            return { vList, hList };
        },
        calculateLine(id, rect) {
            if (!this.line) return;
            this.map.clear();
            let current = this.calculatePosition(rect);
            let { vList, hList } = this.calculateSite(id);
            this.map.set('v', vList);
            this.map.set('h', hList);
            this.checkPosition(current);
        },
        calculatePosition(rect) {
            let { left, top, width, height } = rect;
            let current = { left, top };
            let halfLeft = left + Math.round(width / 2);
            let halfTop = top + Math.round(height / 2);
            return {
                h: [current, { left: halfLeft, top }, { left: left + width, top }, { left, top: halfTop }, { left: halfLeft, top: halfTop }, { left: left + width, top: halfTop }, { left, top: top + height }, { left: halfLeft, top: top + height }, { left: left + width, top: top + height }],
                v: [current, { left, top: halfTop }, { left, top: top + height }, { left: left, top: halfTop }, { left: halfLeft, top: halfTop }, { left: left + width, top: halfTop }, { left: left, top: top + height }, { left: halfLeft, top: top + height }, { left: left + width, top: top + height }]
            }
        },
        checkPosition(current) {
            let { v, h } = current
            Object.assign(this, { vLine: [], hLine: [] });
            this.map.get('v').forEach(item => {
                let exist = v.filter(obj => obj.top == item.top).map(obj => this.transformCoord(obj, item, 'left'));
                this.vLine = this.vLine.concat([...exist]);
            });
            this.map.get('h').forEach(item => {
                let exist = h.filter(obj => obj.left == item.left).map(obj => this.transformCoord(obj, item, 'top'));
                this.hLine = this.hLine.concat([...exist]);
            });
        },
        transformCoord(target, source, name) {
            let size = target[name] - source[name] > 0;
            return Object.assign((size) ? source : target, { length: Math.abs(target[name] - source[name]) })
        },
        clearLine() {
            if (!this.line) return;
            Object.assign(this, { vLine: [], hLine: [] });
        },
        calcAlign(id, rect) {
            let { newLeft, newRight, newTop, newBottom, width, height } = rect;
            if (this.snap) {
                return this.checkNear(id, { left: newLeft, right: newRight, top: newTop, bottom: newBottom, width, height });
            } else return rect;
        },
        checkNear(id, rect) {
            let { vList, hList } = this.calculateSite(id);
            rect = this.transformPosition(hList, rect, 'left');
            rect = this.transformPosition(vList, rect, 'top');
            return { newLeft: rect.left, newRight: rect.right, newTop: rect.top, newBottom: rect.bottom };
        },
        transformPosition(list, rect, key) {
            let { width, height } = rect;
            let { snapTolerance } = this;
            let to = (key == 'left') ? 'right' : 'bottom';
            list.some(item => {
                let step = (key == 'left') ? width : height;
                let diff = item[key] - rect[key];
                let diff1 = item[key] - rect[key] - step;
                if (Math.abs(diff) <= snapTolerance) {
                    rect[key] = item[key];
                    rect[to] = rect[to] - diff;
                    return true;
                }
                if (Math.abs(diff1) <= snapTolerance) {
                    rect[key] = item[key] - step;
                    if (diff1) {
                        rect[to] = rect[to] - diff1;
                    }
                    return true;
                }
            });
            return rect;
        }
    }
}
</script>
<style lang="less" scoped>
.drag-resize-container {
    width: 100%;
    height: 100%;
    overflow: hidden;

    .vLine-line,
    .hLine-line {
        position: absolute;
        display: inline-block;
        background-color: red;
    }

    .vLine-line {
        height: 1px;
    }

    .hLine-line {
        width: 1px;
    }
}
</style>