<template>
    <div class="paper-mange-container" ref="paper">
        <div class="paper-mange-toolbar flex-layout">
            <div class="flex-item"></div>
            <div class="toolbar-item right" >
                <a-button @click.stop="addPaper" v-if="!look">添加纸质文档</a-button>
                <export-action ghost :ids="selectedRowKeys" :fetch="$api.document.printPaperDocument" v-else>
                </export-action>
            </div>
        </div>
        <a-table :rowKey="rowKey" :data-source="node" :pagination="false" bordered size="small" 
            :rowSelection="(look)?rowSelection:undefined">
            <a-table-column title="文档名称" data-index="name"></a-table-column>
            <a-table-column title="存放地址" data-index="address"></a-table-column>
            <a-table-column title="库房位置" data-index="stockName"></a-table-column>
            <a-table-column title="货架货位" data-index="siteName"></a-table-column>
            <a-table-column title="操作" data-index="key" align="center" v-if="!look">
                <template slot-scope="text,record">
                    <template v-if="edit">
                        <a href="javascript:;" @click="editHandler(record)">编辑</a>
                        <a-divider type="vertical" />
                    </template>
                    <a-popconfirm placement="left" title="确定删除吗?" @confirm="() => deleteHandler(record)">
                        <a>删除</a>
                    </a-popconfirm>
                </template>
            </a-table-column>
        </a-table>
        <!--编辑纸质文档-->
        <paper-edit v-model="visible" :option.sync="option" :deleNode="deleNode" :haveNode="node" @refresh="refreshHandler"></paper-edit>
    </div>
</template>

<script>
import mixins from "@/utils/mixins/model";
import paperEdit from './PaperEdit.vue'
import exportAction from '../../pages/common/btn/ExportAction.vue'
export default {
    mixins: [mixins],
    components: { exportAction, paperEdit },
    props: {
        edit: {
            type: Boolean,
            default() {
                return false;
            }
        },
        look: {
            type: Boolean,
            default() {
                return false;
            }
        }
    },
    data() {
        return {
            rowKey: 'key',
            visible: false,
            isScan: false,
            selectedRowKeys: [],
            selectionRows: [],
            option: {
                key: ""
            },
            deleNode: []
        }
    },
    computed: {
        rowSelection() {
            let { selectedRowKeys, onChange } = this;
            return {
                selectedRowKeys,
                onChange,
            }
        },
    },
    methods: {
        onChange(selectedRowKeys, selectionRows) {
            this.selectedRowKeys = selectedRowKeys;
            this.selectionRows = selectionRows;
        },
        addPaper() {
            this.visible = true;
        },
        editHandler(row) {
            this.visible = true;
            Object.assign(this.option, row);
        },
        deleteHandler({ key }) {
            this.deleNode = [...this.deleNode, ...this.node.filter(item => item.key == key)]
            this.node = this.node.filter(item => item.key != key);
        },
        refreshHandler(row) {
            if (this.option.key) {
                this.node = this.node.map(item => {
                    if (item.key == row.key) item = row;
                    return item;
                });
            } else {
                this.node.push(row);
            }
        },
    },
    beforeDestroy() {
        this.selectedRowKeys = [];
        this.selectionRows = [];
    }
}
</script>

<style scoped lang="less">
.paper-mange-container {
    // padding: 0 20px;

    .paper-mange-toolbar {
        padding-bottom: 5px;
    }
}
</style>