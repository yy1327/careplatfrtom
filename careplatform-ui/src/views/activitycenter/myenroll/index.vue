<template>
    <div class="app-container">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"
            label-width="68px">
            <el-form-item label="活动名称" prop="activityName">
                <el-input v-model="queryParams.activityName" placeholder="请输入活动名称" clearable size="small"
                    @keyup.enter.native="handleQuery" />
            </el-form-item>
            <el-form-item label="发起人" prop="nickName">
                <el-input v-model="queryParams.nickName" placeholder="请输入活动发起人" clearable size="small"
                    @keyup.enter.native="handleQuery" />
            </el-form-item>
            <el-form-item label="活动类型" prop="activityType">
                <el-select v-model="queryParams.activityType" placeholder="请选择活动类型" clearable size="small"
                    style="width: 140px">
                    <el-option v-for="item in dict.type.sys_activity_type" :key="item.value" :label="item.label"
                        :value="item.value" />
                </el-select>
            </el-form-item>
            <el-form-item label="活动状态" prop="status">
                <el-select v-model="queryParams.status" placeholder="请选择活动状态" clearable size="small"
                    style="width: 140px">
                    <el-option v-for="item in dict.type.sys_activity_status" :key="item.value" :label="item.label"
                        :value="item.value" />
                </el-select>
            </el-form-item>
            <el-form-item label="参加状态" prop="participationStatus">
                <el-select v-model="queryParams.participationStatus" placeholder="请选择参加状态" clearable size="small"
                    style="width: 140px">
                    <el-option v-for="item in dict.type.sys_activity_participation_status" :key="item.value"
                        :label="item.label" :value="item.value" />
                </el-select>
            </el-form-item>
            <el-form-item>
                <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
        </el-form>
        <el-row :gutter="10" class="mb8">
            <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
        <!-- 活动表格 -->
        <el-table v-loading="loading" :data="activityinfoList">
            <el-table-column label="活动名称" align="center" prop="activityName" width="150" />
            <el-table-column label="活动类型" align="center" prop="activityType" width="80">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_activity_type" :value="scope.row.activityType" />
                </template>
            </el-table-column>
            <el-table-column label="学分数" align="center" prop="creditValue" />
            <el-table-column label="发起人" align="center" prop="nickName" width="80" />
            <el-table-column label="报名开始时间" align="center" prop="enrollStart" width="150">
                <template slot-scope="scope">
                    <span>{{ formatTime(scope.row.enrollStart) }}</span>
                </template>
            </el-table-column>
            <el-table-column label="报名结束时间" align="center" prop="enrollEnd" width="150">
                <template slot-scope="scope">
                    <span>{{ formatTime(scope.row.enrollEnd) }}</span>
                </template>
            </el-table-column>
            <el-table-column label="活动时间" align="center" prop="activityTime" width="150">
                <template slot-scope="scope">
                    <span>{{ formatTime(scope.row.activityTime) }}</span>
                </template>
            </el-table-column>
            <el-table-column label="活动地点" align="center" prop="location" />
            <el-table-column label="最大报名人数" align="center" prop="maxPeople" />
            <el-table-column label="已报名人数" align="center" prop="enrolledCount" />
            <el-table-column label="活动状态" align="center" prop="status">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_activity_status" :value="scope.row.status" />
                </template>
            </el-table-column>
            <el-table-column label="参加状态" align="center" prop="status" width="110">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_activity_participation_status"
                        :value="scope.row.participationStatus" />
                </template>
            </el-table-column>
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
                <template slot-scope="scope">
                    <el-button size="mini" type="text" icon="el-icon-info" @click="handleInfo(scope.row)"
                        v-hasPermi="['activitycenter:myenroll:info']">详情</el-button>
                    <el-button size="mini" type="text" icon="el-icon-check" @click="handleCancelEnroll(scope.row)"
                        v-hasPermi="['activitycenter:myenroll:cancelenroll']">取消报名</el-button>
                </template>
            </el-table-column>
        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize" @pagination="getList" />

        <!-- 活动详情弹窗 -->
        <el-dialog title="活动详情" :visible.sync="open" width="75%" append-to-body class="activity-detail-dialog"
            :close-on-click-modal="true" :close-on-press-escape="true" :show-close="true" destroy-on-close
            :before-close="handleDialogClose">
            <div class="detail-dialog">

                <!-- 基本信息 -->
                <el-card shadow="never" class="detail-card">
                    <div class="card-title">基本信息</div>
                    <el-descriptions :column="3" border size="small">
                        <el-descriptions-item label="活动ID">
                            {{ form.activityId }}
                        </el-descriptions-item>
                        <el-descriptions-item label="活动名称">
                            {{ form.activityName }}
                        </el-descriptions-item>
                        <el-descriptions-item label="活动类型">
                            {{ getDictLabel(dict.type.sys_activity_type, form.activityType) }}
                        </el-descriptions-item>
                        <el-descriptions-item label="学分数">
                            {{ form.creditValue }}
                        </el-descriptions-item>
                        <el-descriptions-item label="发起人">
                            {{ form.nickName }}
                        </el-descriptions-item>
                        <el-descriptions-item label="审核信息">
                            {{ form.auditReason }}
                        </el-descriptions-item>
                    </el-descriptions>
                </el-card>

                <!-- 时间 & 状态 -->
                <el-card shadow="never" class="detail-card">
                    <div class="card-title">时间与状态</div>
                    <el-descriptions :column="3" border size="small">
                        <el-descriptions-item label="报名开始时间">
                            {{ formatTime(form.enrollStart) }}
                        </el-descriptions-item>
                        <el-descriptions-item label="报名结束时间">
                            {{ formatTime(form.enrollEnd) }}
                        </el-descriptions-item>
                        <el-descriptions-item label="活动时间">
                            {{ formatTime(form.activityTime) }}
                        </el-descriptions-item>
                        <el-descriptions-item label="活动地点">
                            {{ form.location }}
                        </el-descriptions-item>
                        <el-descriptions-item label="活动状态">
                            {{ getDictLabel(dict.type.sys_activity_status, form.status) }}
                        </el-descriptions-item>
                        <el-descriptions-item label="报名情况">
                            {{ form.enrolledCount }} / {{ form.maxPeople }}
                        </el-descriptions-item>
                    </el-descriptions>
                </el-card>

                <!-- 活动介绍 -->
                <el-card shadow="never" class="detail-card">
                    <div class="card-title">活动介绍</div>
                    <div class="description-text">
                        {{ form.description || '暂无介绍' }}
                    </div>
                </el-card>

                <!-- 活动图片（为后期预留） -->
                <el-card shadow="never" class="detail-card">
                    <div class="card-title">活动图片</div>

                    <!-- 现在：路径 -->
                    <div v-if="!form.imagePath" class="no-image">
                        暂无图片
                    </div>

                    <!-- 后期：直接换成 el-image 即可 -->
                    <el-image v-else :src="form.imagePath" fit="contain" style="max-width: 300px; border-radius: 6px"
                        :preview-src-list="[form.imagePath]" />
                </el-card>

                <!-- 评论列表 -->
                <el-card shadow="never" class="detail-card">
                    <div class="card-title">活动评论</div>
                    <div class="comment-section">
                        <!-- 发布评论 -->
                        <div class="comment-input-area" style="width: 100%;">
                            <el-input v-model="commentContent" type="textarea" placeholder="请输入评论内容" rows="3"
                                maxlength="500" show-word-limit style="width: 100%"></el-input>
                            <div class="comment-submit">
                                <el-button type="primary" :loading="commentLoading"
                                    @click="submitComment">发布评论</el-button>
                            </div>
                        </div>

                        <!-- 评论列表 -->
                        <div class="comment-list">
                            <div v-if="commentList.length === 0" class="no-comment">暂无评论</div>
                            <div v-for="(comment, index) in commentList" :key="index" class="comment-item">
                                <div class="comment-header">
                                    <span class="comment-user">{{ comment.userName || '匿名用户' }}</span>
                                    <span class="comment-time">{{ formatTime(comment.commentTime) }}</span>
                                    <!-- 删除按钮，仅评论发布者可见 -->
                                    <el-tooltip effect="dark" content="删除" placement="top">
                                        <el-button type="text" size="mini" icon="el-icon-delete"
                                            class="comment-delete-btn" @click="handleDeleteComment(comment)"
                                            v-if="comment.userId === $store.getters.id"></el-button>
                                    </el-tooltip>
                                </div>
                                <div class="comment-content">{{ comment.content || '无内容' }}</div>
                            </div>
                        </div>
                    </div>
                </el-card>

            </div>

            <div slot="footer" class="dialog-footer">
                <el-button type="primary" @click="open = false">关闭</el-button>
            </div>
        </el-dialog>
    </div>
</template>

<script>
import { getActivityinfo } from "@/api/activity/activityinfo"
import { delEnrollinfo } from "@/api/activity/enrollinfo"
import { listUserActivities } from "@/api/activitycenter/activitylist"
import { listCommentinfo, addCommentinfo, delCommentinfo } from "@/api/activity/commentinfo" // 评论相关API
import dayjs from "dayjs"

export default {
    name: "MyActivityinfo",
    dicts: ["sys_activity_status", "sys_activity_type", "sys_activity_participation_status"],
    data() {
        return {
            loading: true,
            activityinfoList: [],
            total: 0,
            open: false,
            showSearch: true,
            form: {
                activityId: null,
                activityName: null,
                activityType: null,
                creditValue: null,
                nickName: null,
                description: null,
                enrollStart: null,
                enrollEnd: null,
                activityTime: null,
                location: null,
                maxPeople: null,
                enrolledCount: null,
                status: null,
                imagePath: null,
                enrollId: null,
                participationStatus: null,
                createTime: null
            },
            queryParams: {
                activityName: null,
                activityType: null,
                nickName: null,
                status: null,
                participationStatus: null,
                pageNum: 1,
                pageSize: 10,
            },
            // 评论相关
            commentList: [],
            commentContent: "",
            commentLoading: false,
        }
    },
    created() {
        this.getList()
    },
    methods: {
        getList() {
            this.loading = true
            listUserActivities(this.queryParams).then(res => {
                this.activityinfoList = res.rows
                this.total = res.total
                this.loading = false
            })
        },
        reset() {
            this.form = {
                activityName: null,
                activityType: null,
                nickName: null,
                status: null,
                participationStatus: null
            },
                this.resetForm("form")
        },
        handleQuery() {
            this.queryParams.pageNum = 1
            this.getList()
        },
        resetQuery() {
            this.resetForm("queryForm")
            this.handleQuery()
        },
        handleInfo(row) {
            getActivityinfo(row.activityId).then(res => {
                this.form = res.data
                this.open = true
                // 获取评论列表
                this.getCommentList(row.activityId)
            })
        },
        // 获取评论列表
        getCommentList(activityId) {
            console.log('=== 获取评论列表开始 ===')
            console.log('原始活动ID:', activityId, '类型:', typeof activityId)

            // 将activityId转换为数字类型，确保与后端匹配
            const numActivityId = parseInt(activityId)
            console.log('转换后活动ID:', numActivityId, '类型:', typeof numActivityId)

            // 准备请求参数
            const params = {
                activityId: numActivityId,
                pageNum: 1,
                pageSize: 100, // 一次性获取所有评论
                status: '1' // 明确获取有效状态的评论
            }

            console.log('请求参数:', params)
            console.log('API URL:', '/activity/commentinfo/list')

            listCommentinfo(params).then(res => {
                console.log('获取评论列表成功，返回结果:', res)

                // 检查响应数据结构
                if (res && typeof res === 'object') {
                    console.log('响应数据结构:', Object.keys(res))

                    if (Array.isArray(res)) {
                        // 如果直接返回数组
                        console.log('直接返回数组，评论数量:', res.length)
                        this.commentList = res
                    } else if (res.rows && Array.isArray(res.rows)) {
                        // 标准分页格式
                        console.log('标准分页格式，评论数量:', res.rows.length)
                        console.log('评论列表数据:', res.rows)
                        this.commentList = res.rows
                    } else {
                        // 其他格式
                        console.error('获取评论列表失败，返回数据格式异常:', res)
                        this.commentList = []
                        this.$message.error('获取评论列表失败：返回数据格式异常')
                    }
                } else {
                    console.error('获取评论列表失败，返回数据类型异常:', typeof res)
                    this.commentList = []
                    this.$message.error('获取评论列表失败：返回数据类型异常')
                }
            }).catch(error => {
                console.error('=== 获取评论列表失败 ===')
                console.error('错误详情:', error)
                if (error.response) {
                    console.error('响应状态:', error.response.status)
                    console.error('响应数据:', error.response.data)
                    console.error('响应头:', error.response.headers)
                }
                this.commentList = []
                this.$message.error('获取评论列表失败：' + (error.message || '未知错误'))
            }).finally(() => {
                console.log('=== 获取评论列表结束 ===')
            })
        },
        // 提交评论
        submitComment() {
            if (!this.commentContent.trim()) {
                this.$message.warning("请输入评论内容")
                return
            }

            if (!this.form.activityId) {
                this.$message.error("活动ID不能为空")
                return
            }

            this.commentLoading = true
            // 直接构造评论对象，不依赖store.getters.id
            const commentData = {
                activityId: parseInt(this.form.activityId), // 确保是数字类型
                content: this.commentContent,
                status: '1' // 明确设置评论状态为有效
            }

            console.log('=== 提交评论开始 ===')
            console.log('提交评论数据:', commentData)
            console.log('API URL:', '/activity/commentinfo')

            addCommentinfo(commentData).then(res => {
                console.log('评论发布成功，返回结果:', res)
                this.$message.success("评论发布成功")
                this.commentContent = ""

                // 延迟500ms再刷新评论列表，确保数据库已更新
                setTimeout(() => {
                    console.log('=== 刷新评论列表 ===')
                    console.log('活动ID:', this.form.activityId)
                    this.getCommentList(this.form.activityId)
                }, 500)
            }).catch((error) => {
                console.error('=== 评论发布失败 ===')
                console.error('错误详情:', error)
                if (error.response) {
                    console.error('响应状态:', error.response.status)
                    console.error('响应数据:', error.response.data)
                    console.error('响应头:', error.response.headers)
                }
                let errorMsg = "评论发布失败"
                if (error.response && error.response.data) {
                    errorMsg += ": " + (error.response.data.msg || JSON.stringify(error.response.data))
                } else {
                    errorMsg += ": " + (error.message || "未知错误")
                }
                this.$message.error(errorMsg)
            }).finally(() => {
                this.commentLoading = false
                console.log('=== 提交评论结束 ===')
            })
        },

        // 删除评论
        handleDeleteComment(comment) {
            this.$confirm("确定要删除这条评论吗？", "提示", {
                type: "warning",
                confirmButtonText: "确认",
                cancelButtonText: "取消"
            }).then(() => {
                console.log('删除评论ID:', comment.commentId)
                delCommentinfo(comment.commentId).then(res => {
                    console.log('评论删除成功，返回结果:', res)
                    this.$message.success("评论删除成功")
                    this.getCommentList(this.form.activityId)
                }).catch((error) => {
                    console.error('评论删除失败:', error)
                    let errorMsg = "删除失败"
                    if (error.response && error.response.data) {
                        errorMsg += ": " + (error.response.data.msg || JSON.stringify(error.response.data))
                    } else {
                        errorMsg += ": " + (error.message || "未知错误")
                    }
                    this.$message.error(errorMsg)
                })
            }).catch(() => {
                console.log('用户取消删除操作')
            })
        },
        // 对话框关闭前处理
        handleDialogClose(done) {
            console.log('对话框即将关闭')
            // 清理评论相关状态
            this.commentContent = ""
            this.commentList = []
            done()
        },

        handleCancelEnroll(row) {
            this.$confirm(`确认取消活动【${row.activityName}】的报名吗？`, "提示", {
                type: "info"
            }).then(() => {
                delEnrollinfo([row.enrollId])
                    .then(() => {
                        this.$message.success("取消成功")
                    })
            })
        },
        getDictLabel(list, value) {
            const item = list.find(v => v.value == value)
            return item ? item.label : ""
        },
        formatTime(time) {
            return time ? dayjs(time).format("YYYY-MM-DD HH:mm") : ""
        }
    }
}
</script>

<style scoped>
.activity-detail-dialog ::v-deep .el-dialog__body {
    padding: 15px 20px;
}

.detail-dialog {
    max-height: 75vh;
    overflow-y: auto;
}

.detail-card {
    margin-bottom: 12px;
    border-radius: 6px;
}

.card-title {
    font-weight: 600;
    font-size: 15px;
    margin-bottom: 8px;
    color: #409EFF;
}

.description-text {
    line-height: 1.6;
    color: #606266;
    white-space: pre-wrap;
}

.no-image {
    color: #909399;
    font-size: 13px;
}

/* 评论样式 */
.comment-section {
    margin-top: 10px;
}

.comment-input-area {
    margin-bottom: 20px;
}

.comment-submit {
    text-align: right;
    margin-top: 10px;
}

.comment-list {
    margin-top: 20px;
}

.comment-item {
    padding: 15px 0;
    border-bottom: 1px solid #f0f0f0;
}

.comment-item:last-child {
    border-bottom: none;
}

.comment-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 8px;
}

.comment-header .el-button {
    margin: 0;
    padding: 0;
    min-width: auto;
}

.comment-user {
    font-weight: 600;
    color: #303133;
}

.comment-time {
    font-size: 12px;
    color: #909399;
}

.comment-content {
    line-height: 1.5;
    color: #606266;
    word-break: break-word;
}

.comment-delete-btn {
    color: #f56c6c;
    font-size: 14px;
}

.comment-delete-btn:hover {
    color: #f78989;
}

.no-comment {
    text-align: center;
    color: #909399;
    padding: 20px 0;
}
</style>