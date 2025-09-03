<template>
    <a-modal v-model="visible" width="520px" :maskClosable="false" :title="isEdit ? '编辑' : '新增'" @cancel="closeHandler">
        <a-form-model :model="fromData" :rules="rules" ref="form" layout="horizontal">
            <a-form-model-item prop="name" label="文档名称" v-bind="horizontalLayout">
                <a-input v-model="fromData.name" placeholder="请输入文档名称"></a-input>
            </a-form-model-item>
            <a-form-model-item prop="address" label="存放地址" v-bind="horizontalLayout">
                <a-input v-model="fromData.address" placeholder="请输入存放地址"></a-input>
            </a-form-model-item>
            <a-form-model-item prop="stockId" label="库房位置" v-bind="horizontalLayout">
                <lk-choose v-model="fromData.stockId" @change="querySite" placeholder="请选择库房位置"
                    :list="$ls.get(`storageList`)" type="select">
                </lk-choose>
            </a-form-model-item>
            <a-form-model-item prop="site" label="货架货位" v-bind="horizontalLayout">
                <lk-cascader-choose v-model="fromData.site" :treeData="treeData" placeholder="请选择货架货位">
                </lk-cascader-choose>
            </a-form-model-item>
        </a-form-model>
        <div slot="footer" class="right">
            <a-button @click="closeHandler">关闭</a-button>
            <a-button type="primary" @click="okHandler">确定</a-button>
        </div>
    </a-modal>
</template>
<script>
import dialog from "@/utils/mixins/dialog";
import fromMixins from "@/utils/mixins/form";
import { debug } from 'util';
export default {
    mixins: [dialog, fromMixins],
    props: {
        deleNode: {
            type: Array,
            default() {
                return [];
            }
        },
        haveNode: {
            type: Array,
            default() {
                return [];
            } 
        }
    },
    data() {
        return {
            horizontalLayout: {
                labelCol: {
                    sm: { span: 4 }
                },
                wrapperCol: {
                    sm: { span: 20 }
                },
            },
            rules: {
                name: [
                    { required: true, message: "请输入文档名称", trigger: "change" },
                ],
                address: [
                    { required: true, message: "请输入存放地址", trigger: "change" },
                ],
            },
            treeData: []
        };
    },
    beforeCreate() {
        this.initData = {
            fromData: {
                key: "",
                name: "",
                address: "",
                stockId: '',
                stockName: "",
                site: [],
                siteName: ""
            }
        };
    },
    computed: {
        isEdit() {
            return !!this.option.key;
        }
    },
    methods: {
        okHandler() {
            if (this._validate()) {
                let [temp] = this.$ls.get(`storageList`).filter(item => item.value === this.fromData.stockId)
                this.fromData.stockName = temp ? temp.label : '';
                this.fromData.siteName = this.querySiteName(this.fromData.site)
                let params = this.$global.deepCopy(this.fromData);
                if (!this.isEdit) {
                    params['key'] = this.$global.uuid();
                }
                this.$emit('refresh', params);
                this.closeHandler();
            }
        },
        closeHandler() {
            this._clear(); //清空表单
            this.treeData = [];
            this.visible = false;
        },
        _openHandler() {
            if (!this.isEdit) return;
            this.$global.loadData(this.fromData, this.option);
        },
        querySite(id) {
            if (id === '') {
                this.treeData = [];
                Object.assign(this.fromData, { site: [], siteName: "" });
                return Promise.resolve();
            } else {
                if (id == 0) {
                    return Promise.resolve();
                } else {
                    return this.$api.storage.queryShelveAllocationById(id).then(json => {
                        let treeDataOne = json.data
                        // 处理纸质文档列表已有的数据，需要从下拉选择中删除
                        if (this.haveNode.length > 0) {
                            let tempNode = this.haveNode.filter(item => item.stockId == id)
                            treeDataOne.forEach((item, key) => {
                                tempNode.forEach(val => {
                                    if (val.site[0] == item.id) {
                                        treeDataOne[key].children.forEach((el, index) => {
                                            if(el.id == val.site[1]) {
                                                treeDataOne[key].children.splice(index, 1)
                                            }
                                        })
                                    }
                                })
                            })
                        }
                        // 处理纸质文档列表删除的数据，需要添加进下拉选择列表
                        if (this.deleNode.length > 0) {
                            let tempNode = this.deleNode.filter(item => item.stockId == id)
                            treeDataOne.forEach((item, key) => {
                                tempNode.forEach(val => {
                                    let temp = val.siteName.split('/')
                                    if (val.site[0] == item.id) {
                                        treeDataOne[key].children.forEach((el, index) => {
                                            if(el.id == val.site[1]) {
                                                treeDataOne[key].children.splice(index, 1)
                                            }
                                        })
                                        treeDataOne[key].children.push({ label: temp[1], value: val.site[1], id: val.site[1]})
                                    }
                                })
                            })
                        }
                        this.treeData = treeDataOne.filter(item => item.children != 0)
                        return Promise.resolve();
                    })
                }
            }
        },
        querySiteName(site) {
            let labelName = ''
            this.treeData.forEach((item) => {
                if (item.id == site[0]) {
                    let temp = ''
                    labelName = item.label
                    if (item.children.length > 0) {
                        
                        temp = item.children.filter(value => value.id == site[1])[0].label
                        labelName = `${labelName}/${temp}`
                    }
                    temp = null
                }
            })
            return labelName
        },
    }
};
</script>
<style lang="less" scoped>

</style>