<template>
    <a-popover :visible="visible" overlayClassName="lk-color" trigger="click" autoAdjustOverflow
        @visibleChange="showControl">
        <div slot="content" class="color-picker-body">
            <chrome-picker v-model="color" disableFields :disableAlpha="!showAlpha" />
            <div class="preset-box" v-if="presetColors && presetColors.length > 0">
                <a-tag v-for="item in presetColors" :key="item" :color="item" @click="changeColor(item)">
                </a-tag>
            </div>
            <div class="color-picker-toolbar flex-layout">
                <div class="flex-item input-item left">
                    <a-input size="small" class="12" :value="showColor"></a-input>
                </div>
                <div class="right">
                    <a @click.stop="clear">清空</a>
                    <a-button size="small" @click.stop="sure">确定</a-button>
                </div>
            </div>
        </div>
        <span class="custom-color flex-layout" :class="{ 'disabled-picker': disabled }">
            <slot>
                <a-tag :color="$config.primaryColor"></a-tag>
            </slot>
        </span>
    </a-popover>
</template>

<script>
import { Chrome } from 'vue-color'
import tinycolor from 'tinycolor2'

function _colorChange(data, oldHue) {
    var alpha = data && data.a
    var color

    // hsl is better than hex between conversions
    if (data && data.hsl) {
        color = tinycolor(data.hsl)
    } else if (data && data.hex && data.hex.length > 0) {
        color = tinycolor(data.hex)
    } else if (data && data.hsv) {
        color = tinycolor(data.hsv)
    } else if (data && data.rgba) {
        color = tinycolor(data.rgba)
    } else if (data && data.rgb) {
        color = tinycolor(data.rgb)
    } else {
        color = tinycolor(data)
    }

    if (color && (color._a === undefined || color._a === null)) {
        color.setAlpha(alpha || 1)
    }

    var hsl = color.toHsl()
    var hsv = color.toHsv()

    if (hsl.s === 0) {
        hsv.h = hsl.h = data.h || (data.hsl && data.hsl.h) || oldHue || 0
    }
    return {
        hsl: hsl,
        hex: color.toHexString().toUpperCase(),
        hex8: color.toHex8String().toUpperCase(),
        rgba: color.toRgb(),
        hsv: hsv,
        oldHue: data.h || oldHue || hsl.h,
        source: data.source,
        a: data.a || color.getAlpha()
    }
}
export default {
    components: { 'chrome-picker': Chrome },
    props: {
        value: {
            type: String,
            default() {
                return '';
            }
        },
        colorFormat: {
            type: String,
            default() {
                return 'hex';
            },
            validator(value) {
                return ["hex", "rgb"].indexOf(value) !== -1;
            },
        },
        presetColors: {
            type: Array,
            defualt() {
                return [];
            }
        },
        showAlpha: {
            type: Boolean,
            default() {
                return false;
            }
        },
        disabled: {
            type: Boolean,
            default() {
                return false;
            }
        },
    },
    data() {
        return {
            visible: false,
            color: '',
        }
    },
    computed: {
        showColor() {
            if (!this.color) return '';
            return this.calcColor(this.color);
        }
    },
    methods: {
        calcColor(color) {
            let { showAlpha, colorFormat } = this;
            let { hex, hex8, rgba } = color;
            let calc = '';
            switch (colorFormat) {
                case 'hex':
                    calc = (showAlpha) ? hex8 : hex;
                    break;
                case 'rgb':
                    let { r, g, b, a } = rgba;
                    calc = (showAlpha) ? `rgba(${r},${g},${b},${a})` : `rgb(${r},${g},${b})`;
                    break;
            }
            return calc;
        },
        changeColor(val) {
            this.color = _colorChange(val);
        },
        clear() {
            this.color = '';
        },
        sure() {
            this.updateHandler();
            this.showControl(false);
        },
        updateHandler() {
            this.$emit('input', this.showColor);
            this.$emit('change', this.showColor);
        },
        showControl(visible) {
            if (this.disabled) return;
            this.visible = visible;
            if (visible) {
                this.color = _colorChange(this.value);
            }
        }
    }
}
</script>

<style lang="less" scoped>
.color-picker-body {
    .preset-box {
        padding-top: 10px;
        margin: 0 -10px;

        .ant-tag {
            width: 20px;
            height: 20px;
            border-radius: 2px;
            cursor: pointer;
        }
    }

    .color-picker-toolbar {
        align-items: center;
        margin: 0 -10px;
        padding-top: 10px;

        .input-item {
            padding-right: 48px;
        }
    }
}

.disabled-picker * {
    cursor: not-allowed;
}

.custom-color {
    border: 1px solid #e8e8e8;
    border-radius: 2px;
    padding: 3px;
    width: 28px;
    box-sizing: border-box;
    align-items: center;


    .ant-tag {
        width: 20px;
        height: 20px;
        border-radius: 2px;
        margin-right: 0;
    }
}

.vc-chrome {
    background: transparent;
    background-color: transparent;
    box-shadow: none;
    margin: -5px -10px;
    width: inherit;
}
</style>