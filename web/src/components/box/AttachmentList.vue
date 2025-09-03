<template>
    <div class="attachment-list-container">
        <div class="attachment-box flex-layout cursor" v-for="item in value" :key="item.url">
            <div class="flex-item left ellipsis">
                <a-icon type="link" />
                <a :href="item.url" target="_blank">{{ item.name }}</a>
            </div>
        </div>
    </div>
</template>
<script>
export default {
    props: {
        value: {
            type: Array,
            default() {
                return [];
            }
        }
    }
}
</script>
<style lang="less" scoped>
.attachment-list-container {
    .attachment-box {
        padding: 5px 0;
        align-items: center;
    }
}
</style>