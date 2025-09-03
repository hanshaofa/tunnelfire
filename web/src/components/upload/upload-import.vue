<template>
    <a-upload name="file" :data="param" :showUploadList="false" :multiple="false" :headers="tokenHeader"
        :action="actionUrl" @change="handleImportExcel" :accept="accept">
        <slot name="tip">
            <a-button type="primary" :disabled="disabled" :ghost="ghost" :icon="(simple) ? '' : 'cloud-upload'"
                :size="size" :loading="loading">{{ tip }}
            </a-button>
        </slot>
    </a-upload>
</template>
<script>
export default {
    props: {
        action: {
            type: String,
            default() {
                return '';
            }
        },
        tip: {
            type: String,
            default() {
                return '导入';
            }
        },
        size: {
            type: String,
            default() {
                return 'default';
            }
        },
        simple: {
            type: Boolean,
            default() {
                return false;
            }
        },
        accept: {
            type: String,
            default: () => {
                return 'xls,xlsx'
            }
        },
        disabled: {
            type: Boolean,
            default() {
                return false;
            }
        },
        ghost: {
            type: Boolean,
            default() {
                return false;
            }
        },
        param: {
            type: Object,
            default() {
                return {};
            }
        }
    },
    data() {
        return {
            loading: false,
            time: new Date().getTime(),
        }
    },
    computed: {
        actionUrl() {
            let { time } = this;
            return this.$global.fetchApi(this.action, time)
        },
        tokenHeader() {
            let head = { 'X-Access-Token': sessionStorage.getItem('token') }
            return head;
        },
    },
    methods: {
        handleImportExcel(info) {
            this.loading = true;
            if (info.file.status !== 'uploading') {
            }
            if (info.file.status === 'done') {
                this.loading = false;
                if (info.file.response.code == 0) {
                    this.$message.success(`${info.file.name} 文件上传成功`);
                    this.$emit('refresh', info.file.response);
                } else {
                    this.$message.error(`${info.file.name} ${info.file.response.msg}.`);
                }
            } else if (info.file.status === 'error') {
                this.loading = false;
                console.log('json',info.file.response);
                // let { code, msg } = info.file.response;
                // this.errorHandler(code, msg);
            }
        },
        errorHandler(code, msg) {
            switch (code) {
                case 401://token失效
                    if (!sessionStorage.getItem("account")) {
                        this.$bus.$emit("fetch:message", msg);
                        this.$bus.$emit('logout');
                    } else {
                        this.$bus.$emit('delay', msg);
                    }
                    break;
                case 402://踢下线
                    this.$bus.$emit('logout');
                    break;
                default:
                    this.$bus.$emit("fetch:message", msg);
                    break;
            }
        }
    },
    created() {
        this.$bus.$on('updateToken', () => {
            this.time = new Date().getTime();
        });
    }
}
</script>
<style lang="less" scoped>
</style>