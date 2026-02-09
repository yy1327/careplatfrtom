<template>
    <div class="app-container">

        <!-- ================= 活动列表表格（未选择活动时显示） ================= -->
        <div v-if="!activityId" class="activity-list-container">
            <el-card shadow="never">
                <div slot="header">
                    <span>可签到活动列表</span>
                </div>

                <el-table :data="activityList" border stripe v-loading="loadingActivity">
                    <el-table-column label="活动名称" prop="activityName" align="center" />
                    <el-table-column label="活动类型" prop="activityType" align="center" />
                    <!-- <el-table-column label="开始时间" prop="startTime" align="center" />
                    <el-table-column label="结束时间" prop="endTime" align="center" /> -->

                    <el-table-column label="操作" align="center" width="120">
                        <template slot-scope="scope">
                            <el-button type="primary" size="mini" @click="selectActivity(scope.row)">
                                进入签到
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>

                <div v-if="activityList.length == 0" class="empty-tip">
                    暂无可签到的活动
                </div>
            </el-card>
        </div>

        <!-- ================= 签到人员列表（选择活动后显示） ================= -->
        <div v-else class="enroll-list-container">
            <el-card shadow="never" class="mb10">
                <div slot="header" class="clearfix">
                    <span>活动签到人员列表</span>
                    <el-button style="float: right" size="mini" icon="el-icon-back" @click="resetActivity">
                        重新选择活动
                    </el-button>
                </div>

                <el-table :data="enrollList" border stripe v-loading="loadingEnroll">
                    <el-table-column label="姓名" prop="nickName" align="center" />
                    <el-table-column label="学号" prop="studentNo" align="center" />

                    <el-table-column label="签到状态" align="center">
                        <template slot-scope="scope">
                            <el-tag v-if="scope.row.participationStatus == 0" type="info">
                                已报名未参与
                            </el-tag>
                            <el-tag v-else-if="scope.row.participationStatus == 1" type="success">
                                已参与
                            </el-tag>
                            <el-tag v-else-if="scope.row.participationStatus == 2" type="warning">
                                缺席
                            </el-tag>
                            <el-tag v-else type="info">未知</el-tag>
                        </template>
                    </el-table-column>

                    <el-table-column label="操作" align="center" width="160">
                        <template slot-scope="scope">
                            <el-button type="primary" size="mini" @click="handleSign(scope.row)"
                                :disabled="scope.row.participationStatus == 1">
                                签到
                            </el-button>
                            <el-button type="warning" size="mini" @click="handleUnSign(scope.row)"
                                :disabled="scope.row.participationStatus == 2">
                                未到
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>

                <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
                    :limit.sync="queryParams.pageSize" @pagination="getEnrollList" />
            </el-card>
        </div>

    </div>
</template>

<script>
import { signEnroll, unSignEnroll } from "@/api/activity/sign";
import { selectActivityEnrollStatus } from "@/api/activity/enrollinfo";
import { listActivityinfo } from "@/api/activity/activityinfo";

export default {
    name: "ActivitySign",
    data() {
        return {
            // 加载状态
            loadingActivity: false,
            loadingEnroll: false,

            // 活动列表
            activityList: [],
            activityId: null,

            // 报名人员
            enrollList: [],
            total: 0,

            queryParams: {
                pageNum: 1,
                pageSize: 10
            }
        };
    },
    created() {
        this.getActivityList();
    },
    methods: {
        /** 获取可签到活动 */
        getActivityList() {
            this.loadingActivity = true;
            listActivityinfo({ status: 2 }).then(res => {
                this.activityList = res.rows || [];
                this.loadingActivity = false;
            }).catch(() => {
                this.loadingActivity = false;
                this.$message.error("获取活动列表失败");
            });
        },

        /** 选择活动 */
        selectActivity(activity) {
            this.activityId = activity.activityId;
            this.queryParams.pageNum = 1;
            this.getEnrollList();
        },

        /** 返回重新选择活动 */
        resetActivity() {
            this.activityId = null;
            this.enrollList = [];
            this.total = 0;
        },

        /** 查询签到人员 */
        getEnrollList() {
            if (!this.activityId) return;
            this.loadingEnroll = true;

            selectActivityEnrollStatus({
                activityId: this.activityId,
                pageNum: this.queryParams.pageNum,
                pageSize: this.queryParams.pageSize
            }).then(res => {
                this.enrollList = res.rows || [];
                this.total = res.total || 0;
                this.loadingEnroll = false;
            }).catch(() => {
                this.loadingEnroll = false;
                this.$message.error("获取签到人员失败");
            });
        },

        /** 签到 */
        handleSign(row) {
            this.$confirm("确认签到？", "提示", { type: "warning" }).then(() => {
                signEnroll(row.enrollId).then(() => {
                    this.$message.success("签到成功");
                    this.getEnrollList();
                });
            });
        },

        /** 标记未到 */
        handleUnSign(row) {
            this.$confirm("确认标记未到？", "提示", { type: "warning" }).then(() => {
                unSignEnroll(row.enrollId, 2).then(() => {
                    this.$message.success("标记成功");
                    this.getEnrollList();
                });
            });
        }
    }
};
</script>

<style scoped>
.mb10 {
    margin-bottom: 10px;
}

.empty-tip {
    text-align: center;
    padding: 20px;
    color: #999;
}
</style>
