<template>
    <div class="info-row-col-container flex-layout"
        :class="{ 'info-row-col-border': row.bordered, 'info-row-col-stripe': isStripe || stripe }"
        :style="{ width: span, paddingLeft: row.gutter, paddingRight: row.gutter }">
        <div class="col-label" :style="{ width: (row.labelWidth) ? row.labelWidth : labelWidth }">
            <slot name="label">{{ label }}</slot>
        </div>
        <div class="flex-item left col-item" :class="{ 'ellipsis':ellipsis }" :title="content">
            <slot></slot>
        </div>
    </div>
</template>
<script>
export default {
    props: {
        label: {
            type: String,
            default() {
                return ''
            }
        },
        content: {
            type: String,
            default() {
                return ''
            }
        },
        labelWidth: {
            type: [String, Number],
            default() {
                return '';
            }
        },
        span: {
            type: [String, Number],
            default() {
                return '50%';
            }
        },
        stripe: {
            type: Boolean,
            default() {
                return false;
            }
        },
        ellipsis: {
            type: Boolean,
            default() {
                return true;
            }
        },
        rows: {
            type: Number,
            default() {
                return 1;
            }
        },
    },
    inject: ['row'],
    data() {
        return {
            isStripe: false,
        }
    },
    computed: {
        index() {
            let list = this.row.$slots.default.filter(item => item.tag && item.tag == this.$vnode.tag).map(item => item.componentInstance._uid);
            return list.indexOf(this._uid);
        }
    },
    mounted() {
        this.isStripe = this.row.stripe && (this.index % 4 == 0);
    }
}
</script>
<style lang="less" scoped>
.info-row-col-container {
    width: 50%;
    padding: 10px 0;

    .col-label {
        color: #939292;
        width: 100px;
    }
}

.info-row-col-border {
    border-bottom: 1px solid #efefef;
}

.info-row-col-stripe {
    background-color: #f9f9f9;
}
</style>