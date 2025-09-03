<template>
    <a-button :type="(simple)?'link':'primary'" @click="printHandler" :ghost="ghost" :loading="loading">{{ tip }}
    </a-button>
</template>
<script>
export default {
    props: {
        fetch: {
            type: Function,
            default() {
                return () => { };
            }
        },
        tip: {
            type: String,
            default() {
                return '打印';
            }
        },
        ids: {
            type: Array,
            default() {
                return [];
            }
        },
        ghost: {
            type: Boolean,
            default() {
                return false;
            }
        },
        simple: {
            type: Boolean,
            default() {
                return false;
            }
        }
    },
    data() {
        return {
            loading: false,
        }
    },
    methods: {
        printHandler() {
            let { ids } = this;
            if (ids.length > 0) {
                this.loading = true;
                this.fetch(ids).then(json => {
                    this.loading = false;
                    let { url, name } = json.data;
                    this.downloadHandler(url, name);
                }).catch(() => {
                    this.loading = false;
                })
            } else {
                this.$message.warning('请选择需要操作的项');
            }
        },
        downloadHandler(href, name) {
            let eleLink = document.createElement('a')
            eleLink.download = name;
            eleLink.href = href;
            eleLink.target = '_blank';
            eleLink.click()
            eleLink.remove()
        }
    }
}
</script>
<style lang="less" scoped>

</style>