<template>
    <div class="message-box">
        <div class="box-body" ref="body">
            <a-list class="notice-content" :item-layout="itemLayout" size="small" :data-source="dataSource"
                :loading="listLoading">
                <a-list-item slot="renderItem" slot-scope="item">
                    <div class="cursor" @click.stop="lookHandler(item)">
                        <div class="flex-layout notice-item f14">
                            <div class="flex-item title-item left ellipsis">{{ item.title }}</div>
                            <div class="time-item f12 right">{{ item.createTime | format('yyyy-MM-dd') }}</div>
                        </div>
                        <div class="flex-layout notice-item">
                            <div class="flex-item f12 left ellipsis">{{ item.content }}</div>
                        </div>
                    </div>

                </a-list-item>
            </a-list>
        </div>
        <div class="box-footer center" v-if="dataSource.length">
            <a-button type="link" @click="moreHandler">更多</a-button>
        </div>
    </div>
</template>
<script>
import mixinList from '@/utils/mixins/list'
export default {
    mixins: [mixinList],
    props: {
        type: {
            type: String,
            default() {
                return '';
            }
        }
    },
    methods: {
        moreHandler() {
            this.$emit('close');
            this.$router.push(`/message/${this.type}`);
        },
        lookHandler(item) {
            this.$emit('read', item);
            this.$emit('look', item);
        }
    },
    created() {
        this.pagination.pageSize = 3;
        this.fetch = this.$api.message[(this.type == 'notice') ? 'queryNoticeList' : 'queryMessageList'];
        this.initDataTable();
    }
}
</script>
<style lang="less" scoped>
.message-box {
    .notice-item {
        padding: 0 10px;

        .time-item {
            color: #a5a5a5;
        }
    }

    .box-footer {
        border-top: 1px solid #e8e8e8;
    }
}
</style>