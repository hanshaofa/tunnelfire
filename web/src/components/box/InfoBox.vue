<template>
    <div class="info-box-container">
        <div class="flex-layout box-header-common" :class="{'box-header':line}">
            <div class="flex-item title-item left">
                <slot name="title">{{ title }}</slot>
            </div>
            <div class="header-toolbar">
                <slot name="toolbar"></slot>
            </div>
        </div>
        <div class="box-body">
            <slot></slot>
        </div>
    </div>
</template>
<script>
export default {
    props: {
         line: {
            type: Boolean,
            default() {
                return true;
            }
        },
        title: {
            type: String,
            default() {
                return '';
            }
        }
    }
}
</script>
<style lang="less" scoped>
.info-box-container {
    .box-header,
    .box-header-common {
        padding: 5px 20px;
        align-items: center;

        .title-item {
            font-size: 14px;
            font-weight: bold;
        }
    }

    .box-header::before {
        content: ' ';
        display: inline-block;
        vertical-align: middle;
        width: 4px;
        height: 16px;
        margin-right: 8px;
        border-radius: 3px;
        background-color: @primary-color;
    }

    .box-body {
        padding: 10px 20px;
    }
}
</style>