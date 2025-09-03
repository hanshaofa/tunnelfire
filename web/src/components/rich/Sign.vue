<template>
    <div class="sign-page" :class="{ 'sign-connect': !status }">
        <div class="sign-box" ref="box">
            <img class="sign-image" :src="value" v-if="value">
        </div>
        <div class="sign-toolbar center">
            <a-button type="primary" size="small" ghost v-if="status" @click.stop="beginSign">开始签名</a-button>
            <a-space v-else>
                <a-icon type="close-circle" />
                {{ msg }}
            </a-space>
        </div>
    </div>
</template>
<script>
export default {
    props: {
        loading: {
            type: Boolean,
            default() {
                return false;
            }
        },
        value: {
            type: String,
            default: () => {
                return '';
            }
        },
        action: {
            type: String,
            default: () => {
                return ''
            }
        },
    },
    data() {
        return {
            loadingS: false,
            status: false,
            msg: '设备服务未连接',
            width: 0,
            height: 0,
            time: new Date().getTime(),
        }
    },
    computed: {
        actionUrl() {
            let { time } = this;
            return this.$global.fetchApi(this.action, time);
        }
    },
    methods: {
        debugPrint(text) {
        },
        beginSign() {
            if (!!this.$plugin) {
                this.$plugin.setDisplayMapMode(1, null);
                this.$plugin.beginSign((state, args) => {
                    if (state) {
                        this.debugPrint("beginSign OK");
                    }
                    else {
                        this.debugPrint("beginSign error,description:" + args[0]);
                    }
                });
            }
        },
        endSign() {
            if (!!this.$plugin) {
                this.$plugin.endSign((state, args) => {
                    if (state) {
                        //函数调用成功。
                        this.debugPrint("endSign OK");
                    }
                    else {
                        this.debugPrint("endSign error,description:" + args[0]);
                    }
                });
            }
        },
        checkDevice() {
            if (!!this.$plugin) {
                this.$plugin.isConnected((state, args) => {
                    if (state) {
                        let ret = parseInt(args[0]);
                        if (ret === 1) {
                            this.status = true;
                            this.msg = '设备已连接。'
                        } else {
                            this.status = false;
                            this.msg = '设备未连接。'
                        }
                    } else {
                        this.debugPrint("isConnected error,description:" + args[0]);
                    }
                });
            }
        },
        initSign() {
            this.$plugin.onStateChange = (state) => {
                this.status = (state === 1)
            };
            this.$plugin.onConfirm = () => {
                this.saveSignToBase64();
                this.endSign();
            };
            this.$plugin.onCancel = () => {
                this.endSign();
            };
            this.checkDevice();
        },
        saveSignToBase64() {
            let { width, height } = this;
            if (!!this.$plugin) {
                this.$plugin.saveSignToBase64(width, height, (state, args) => {
                    if (state) {
                        let img_base64_data = args[0];
                        let img_base64 = "data:image/png;base64," + img_base64_data;
                        this.$transform.base64Tofile(img_base64, this.uploadHandle);
                    } else {
                        this.debugPrint("saveSignToBase64 error,description:" + args[0]);
                    }
                });
            }
        },
        uploadHandle(file) {
            let formData = new FormData();
            this.changeLoading(true);
            formData.append('file', file, 'sign.png');
            this.$api.common.http.post(this.actionUrl, formData, { baseURL: '' }).then(json => {
                this.changeLoading(false);
                this.$message.success(json.msg);
                this.updateHandle(json.data);
            }).catch(() => {
                this.changeLoading(false);
            })
        },
        changeLoading(status) {
            this.loadingS = status;
            this.$emit('update:loading', status);
        },
        updateHandle(val) {
            this.$emit('input', val);
            this.$emit('change', val);
        },
    },
    created() {
        this.initSign();
    },
    mounted() {
        let { width, height } = this.$refs.box.getBoundingClientRect();
        Object.assign(this, { width, height });
    }
}
</script>
<style lang="less" scoped>
.sign-page {
    position: relative;
    border: 1px solid #d9d9d9;
    border-radius: 4px;

    .sign-box {
        height: calc(~"100% - 40px");

        .sign-image {
            width: 100%;
            height: 100%;
        }
    }

    .sign-toolbar {
        height: 40px;
        background-color: #f9f9f9;
        border-top: 1px solid #d9d9d9;
    }
}

.sign-connect {
    border: 1px solid #ffa39e;

    .sign-toolbar {
        background-color: #fff1f0;
        border-top: 1px solid #fff1f0;
        color: red;
    }
}
</style>