<template>
    <div class="app-container">

        <!-- 查询条件 -->
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true">
            <el-form-item label="活动名称">
                <el-input v-model="queryParams.activityName" placeholder="请输入活动名称" clearable />
            </el-form-item>

            <el-form-item>
                <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
        </el-form>

        <el-row :gutter="10" class="mb8">
            <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>

        <!-- 表格 -->
        <el-table v-loading="loading" :data="activityList">
            <el-table-column label="活动名称" prop="activityName" />
            <el-table-column label="发起人" prop="nickName" width="100" />
            <el-table-column label="报名时间">
                <template slot-scope="scope">
                    {{ scope.row.enrollStart }} ~ {{ scope.row.enrollEnd }}
                </template>
            </el-table-column>

            <el-table-column label="状态" width="100">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_activity_status" :value="scope.row.status" />
                </template>
            </el-table-column>

            <el-table-column label="操作" width="200">
                <template slot-scope="scope">
                    <el-button v-if="scope.row.status === '5'" type="text" icon="el-icon-check"
                        @click="handleAudit(scope.row, true)">
                        通过
                    </el-button>

                    <el-button v-if="scope.row.status === '5'" type="text" icon="el-icon-close"
                        @click="handleAudit(scope.row, false)">
                        驳回
                    </el-button>
                </template>
            </el-table-column>
        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize" @pagination="getList" />

        <!-- 审核弹窗 -->
        <el-dialog title="审核活动" :visible.sync="auditOpen" width="400px">
            <el-form :model="auditForm" label-width="80px">
                <el-form-item label="审核结果">
                    <el-tag type="danger">不通过</el-tag>
                </el-form-item>

                <el-form-item label="原因">
                    <el-input v-model="auditForm.auditReason" type="textarea" placeholder="请输入不通过原因" rows="4" />
                </el-form-item>
            </el-form>

            <div slot="footer">
                <el-button @click="auditOpen = false">取消</el-button>
                <el-button type="primary" @click="submitAudit">确定</el-button>
            </div>
        </el-dialog>

    </div>
</template>

<script>
import { auditActivity } from "@/api/activity/audit"
import { listActivityinfo } from "@/api/activity/activityinfo"

export default {
    name: "ActivityAudit",
    dicts: ["sys_activity_status"],
    data() {
        return {
            loading: false,
            activityList: [],
            total: 0,

            queryParams: {
                activityName: null,
                status: "5",
                pageNum: 1,
                pageSize: 10
            },

            auditOpen: false,
            auditForm: {
                activityId: null,
                approved: false,
                auditReason: ""
            }
        }
    },
    created() {
        this.getList()
    },
    methods: {
        getList() {
            this.loading = true
            listActivityinfo(this.queryParams).then(res => {
                this.activityList = res.rows
                this.total = res.total
                this.loading = false
            })
        },
        handleQuery() {
            this.queryParams.pageNum = 1
            this.getList()
        },
        resetQuery() {
            this.resetForm("queryForm")
            this.handleQuery()
        },
        handleAudit(row, approved) {
            if (approved) {
                this.$confirm("确认审核通过该活动？", "提示")
                    .then(() => {
                        auditActivity({
                            activityId: row.activityId,
                            approved: true
                        }).then(() => {
                            this.$message.success("审核通过")
                            this.getList()
                        })
                    })
            } else {
                this.auditForm.activityId = row.activityId
                this.auditForm.approved = false
                this.auditForm.auditReason = ""
                this.auditOpen = true
            }
        },
        submitAudit() {
            if (!this.auditForm.auditReason) {
                this.$message.warning("请填写不通过原因")
                return
            }

            auditActivity(this.auditForm).then(() => {
                this.$message.success("审核完成")
                this.auditOpen = false
                this.getList()
            })
        }
    }
}
</script>
