<template>
    <div class="app-container">
        <!-- 查询条件 -->
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"
            label-width="80px">
            <el-form-item label="活动名称">
                <el-input v-model="queryParams.activityName" placeholder="请输入活动名称" clearable
                    @keyup.enter.native="handleQuery" />
            </el-form-item>

            <el-form-item label="活动类型">
                <el-select v-model="queryParams.activityType" clearable placeholder="请选择">
                    <el-option v-for="dict in dict.type.sys_activity_type" :key="dict.value" :label="dict.label"
                        :value="dict.value" />
                </el-select>
            </el-form-item>

            <el-form-item label="发起人">
                <el-input v-model="queryParams.nickName" placeholder="请输入发起人" clearable />
            </el-form-item>

            <el-form-item>
                <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">
                    搜索
                </el-button>
                <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">
                    重置
                </el-button>
            </el-form-item>
        </el-form>

        <!-- 表格 -->
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>

        <el-table v-loading="loading" :data="activityList">
            <el-table-column label="活动名称" prop="activityName" />
            <el-table-column label="活动类型" prop="activityType">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_activity_type" :value="scope.row.activityType" />
                </template>
            </el-table-column>
            <el-table-column label="学分" prop="creditValue" />
            <el-table-column label="活动时间" prop="activityTime">
                <template slot-scope="scope">
                    {{ parseTime(scope.row.activityTime, '{y}-{m}-{d}') }}
                </template>
            </el-table-column>
            <el-table-column label="发起人" prop="nickName" />

            <el-table-column label="操作" fixed="right" width="120">
                <template slot-scope="scope">
                    <el-button size="mini" type="text" icon="el-icon-circle-check"
                        :disabled="scope.row.creditSettled === 1" @click="handleAward(scope.row)">
                        {{ scope.row.creditSettled === 1 ? '已结算' : '结算' }}
                    </el-button>
                </template>
            </el-table-column>
        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize" @pagination="getList" />
    </div>
</template>
<script>
import { listActivityinfo } from "@/api/activity/activityinfo"
import { awardActivityCredit } from "@/api/activity/credit"

export default {
    name: "ActivityCredit",
    dicts: ["sys_activity_type"],
    data() {
        return {
            loading: false,
            total: 0,
            activityList: [],
            showSearch: true,
            queryParams: {
                pageNum: 1,
                pageSize: 10,
                activityName: null,
                activityType: null,
                activityTime: null,
                nickName: null,
                status: 3
            }
        }
    },
    created() {
        this.getList()
    },
    methods: {
        /** 查询列表 */
        getList() {
            this.loading = true
            listActivityinfo(this.queryParams).then(res => {
                this.activityList = res.rows
                this.total = res.total
                this.loading = false
            })
        },

        /** 搜索 */
        handleQuery() {
            this.queryParams.pageNum = 1
            this.getList()
        },

        /** 重置 */
        resetQuery() {
            this.resetForm("queryForm")
            this.queryParams.status = 3 // 防止被清掉
            this.handleQuery()
        },

        handleAward(row) {
            this.$modal.confirm(
                `确认对【${row.activityName}】进行学分结算吗？该操作不可重复。`
            ).then(() => {
                this.loading = true
                awardActivityCredit(row.activityId)
                    .then(() => {
                        this.$modal.msgSuccess("学分结算成功")
                        this.getList() // 刷新列表
                    })
                    .finally(() => {
                        this.loading = false
                    })
            })
        }

    }
}
</script>
