<template>
    <a-button type="primary" @click="printHandler" :ghost="ghost" :loading="loading">{{ tip }}</a-button>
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
        id: {
            type: [String, Number],
            default() {
                return '';
            }
        },
        ghost: {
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
            let { id } = this;
            this.loading = true;
            this.fetch(id).then(json => {
                this.loading = false;
                this.downloadHandler(json.data, '货架标签');
            }).catch(() => {
                this.loading = false;
            })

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
<style lang="less" scoped></style>