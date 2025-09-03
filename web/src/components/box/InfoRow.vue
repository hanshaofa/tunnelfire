<template>
    <div class="info-row-container flex-layout">
        <slot></slot>
    </div>
</template>
<script>
export default {
    props: {
        labelWidth: {
            type: [String, Number],
            default() {
                return '100px';
            }
        },
        gutter: {
            type: [String, Number],
            default() {
                return '20px';
            }
        },
        bordered: {
            type: Boolean,
            default() {
                return false;
            }
        },
        stripe: {
            type: Boolean,
            default() {
                return false;
            }
        }
    },
    provide() {
        return {
            row: this
        };
    }
}
</script>
<style lang="less" scoped>
.info-row-container {
    flex-wrap: wrap
}
</style>