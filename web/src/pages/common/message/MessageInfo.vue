<template>
    <span>
        <a-popover v-model="visibleP" trigger="click" class="message-info" overlayClassName="message-info"
            placement="bottomRight">
            <template slot="content">
                <a-tabs v-model="tab" style="width:350px;">
                    <a-tab-pane v-for="item in tabs" :key="item.type" :tab="item.title">
                        <message-box :type="item.type" v-if="tab == item.type" @close="closeHandler" @look="lookHandler"
                            @read="readHandler"></message-box>
                    </a-tab-pane>
                </a-tabs>
            </template>
            <a-badge :count="count" :offset="offset">
                <a-icon type="bell" class="bell-box cursor" ref="icon" />
            </a-badge>
        </a-popover>
    </span>
</template>
<script>
import MessageBox from './MessageBox.vue'
export default {
    components: { MessageBox },
    data() {
        return {
            timer: '',
            count: 0,
            tab: 'notice',
            offset: ['-8px', '-5px'],
            visible: false,
            visibleD: false,
            visibleP: false,
            tabs: [
                { type: 'notice', title: '预警' },
                { type: 'tip', title: '消息' }
            ],
            option: {
                id: ""
            },
        }
    },
    methods: {
        initNumber() {
            this.$api.message.queryMessageTotalAll().then(json => {
                this.count = json.data.unreadCount;
            });
        },

        initEventHandler() {
            //刷新数量
            this.$bus.$on("message:number", () => {
                this.initNumber();
            });
            this.$bus.$on('message:look', this.lookHandler);
            this.$bus.$on('message:read', this.readHandler);
        },
        loopHandler() {
            this.initNumber();
            clearTimeout(this.timer);
            this.timer = setTimeout(() => {
                this.loopHandler();
            }, 30000);
        },
        closeHandler() {
            this.visibleP = false;
        },
        allocation(activeKey) {
            let { id } = this.option;
            this.$router.push({ path: `/spare/allocation` });
            setTimeout(() => {
                this.$bus.$emit('message:look:allocation', { activeKey, id });
            }, 500);
        },
        readHandler({ id }) {
            this.$api.message.updateNotice({ id, status: 1 }).then(json => {
                this.initNumber();
                this.$bus.$emit('message:read:complete');
            });
        },
        lookHandler({ param, type }) {
            if (!param) return;
            Object.assign(this.option, { id: param });
            switch (type) {
                case 1:
                    this.visibleD = true;
                    break;
                case 3:
                    this.visible = true;
                    break;
                case 11://借出
                    this.allocation(4);
                    break;
                case 12://借入
                    this.allocation(5);
                    break;
                case 13://借入
                    this.allocation(5);
                    break;
                case 14://借出
                    this.allocation(4);
                    break;
                case 15://借入
                    this.allocation(5);
                    break;
                case 16://借入
                    this.allocation(5);
                    break;
                case 21://调入
                    this.allocation(3);
                    break;
            }
            this.closeHandler();
        },
    },
    created() {
        this.initEventHandler();
        setTimeout(() => {
            this.loopHandler();
        }, 100)
    },
    beforeDestroy() {
        clearTimeout(this.timer);
    }
}
</script>
<style lang="less" scoped>
.bell-box {
    display: inline-block;
    font-size: 16px;
    color: #fff;
    margin-right: 10px;
}
</style>