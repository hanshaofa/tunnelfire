<template>
    <a-card :bordered="false">
        <!--查询区域-->
        <lk-search v-model="search" :toggleSearch="false" :loading="tableLoading" @search="searchList">
            <a-form-model-item prop="userName" label="操作人">
                    <a-input v-model="search.userName" placeholder="请输入操作人"></a-input>
                </a-form-model-item>
                <a-form-model-item prop="operateType" label="操作类型">
                    <a-input v-model="search.operateType" placeholder="请输入操作类型"></a-input>
                </a-form-model-item>
                <a-form-model-item prop="createTime" label="操作时间">
                    <a-range-picker v-model="search.createTime" valueFormat="x" style="width:200px;" />
                </a-form-model-item>

        </lk-search>
        <!--table-->
        <lk-data-table>
            <a-table ref="table" size="middle" rowKey="id" :columns="columns" :dataSource="dataSource"
                :pagination="pagination" :loading="tableLoading" @change="handleTableChange">
                <template slot="module" slot-scope="text">
                    {{ text | dict($ls.get('LOG_TYPE')) }}
                </template>
                <template slot="time" slot-scope="text">
                    {{ text | format }}
                </template>
                <template slot="status" slot-scope="text">
                    {{ (text) ? '成功' : '失败' }}
                </template>
                <template slot="opt" slot-scope="text,record">
                    <a @click.stop="lookHandler(record)" v-auth="`log:details`">查看</a>
                </template>
            </a-table>
        </lk-data-table>
        <!--查看-->
        <log-details v-model="visible" :option.sync="option" width="600px"></log-details>
    </a-card>
</template>
<script>
import mixins from "@/utils/mixins/table";
import LogDetails from './LogDetails.vue'
export default {
    mixins: [mixins],
    components: { LogDetails },
    data() {
        return {
            option: {
                id: ''
            },
            visible: false,
            search: {
                keyword: "",
                userName: "",
                operateType: '',
                createTime: [],
                // org: ''
            },
            fetch: this.$api.log.queryLogList,
            columns: [
                {
                    title: "序号",
                    dataIndex: "",
                    key: "rowIndex",
                    width: 120,
                    align: "center",
                    customRender: function (t, r, index) {
                        return parseInt(index) + 1;
                    },
                },
                // {
                //     title: "模块名称",
                //     dataIndex: "module",
                //     scopedSlots: { customRender: "module" },
                // },
                {
                    title: "操作类型",
                    dataIndex: "operateType",
                },
                {
                    title: "操作人",
                    dataIndex: "userName",
                },
                {
                    title: "登录IP",
                    dataIndex: "ip",
                },
                {
                    title: "操作结果",
                    dataIndex: "isSuccess",
                    scopedSlots: { customRender: "status" },
                },
                {
                    title: "创建时间",
                    dataIndex: "createTime",
                    scopedSlots: { customRender: "time" },
                },
                {
                    title: "操作",
                    align: "center",
                    width: 100,
                    dataIndex: "id",
                    scopedSlots: { customRender: "opt" },
                },
            ],
        };
    },
    methods: {
        lookHandler(row) {
            this.visible = true;
            Object.assign(this.option, row)
        },
    },
    created() {
        this.initDataTable(); //初始化表格
    },
};
</script>
<style lang="less" scoped>

</style>