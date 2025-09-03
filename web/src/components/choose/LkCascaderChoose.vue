<template>
    <a-cascader v-model="node" :options="options" :placeholder="placeholder" :disabled="disabled"
        :fieldNames="fieldNames" />
</template>
<script>
import mixins from "@/utils/mixins/model";
export default {
    mixins: [mixins],
    props: {
        enumName: {
            type: String,
            default() {
                return "";
            },
        },
        disabled: {
            type: Boolean,
            default() {
                return false;
            },
        },
        placeholder: {
            type: String,
            default() {
                return '请选择';
            }
        },
        treeData: {
            type: Array,
            default() {
                return [];
            }
        },
        fieldNames: {
            type: Object,
            default() {
                return { children: 'children', label: 'label', value: 'value' };
            }
        }
    },
    computed: {
        options() {
            let { enumName, treeData } = this;
            if (!enumName) return treeData;
            try {
                return this.$ls.get(`TREE_${enumName}`)
            } catch (error) {
                return [];
            }
        }
    }
};
</script>
<style lang="less" scoped>
</style>