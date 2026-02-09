<template>
    <div class="app-container">
        <!-- 查询条件 -->
        <el-form :inline="true" size="small" class="mb10">
            <el-form-item label="活动名称">
                <el-input v-model="queryParams.activityName" placeholder="请输入活动名称" clearable />
            </el-form-item>

            <el-form-item>
                <el-button type="primary" icon="el-icon-search" @click="handleQuery">
                    查询
                </el-button>
            </el-form-item>

            <el-form-item label="选择活动">
                <el-select v-model="activityId" placeholder="请选择活动" style="width: 260px" @change="handleActivityChange">
                    <el-option v-for="item in activityList" :key="item.activityId" :label="item.activityName"
                        :value="item.activityId" />
                </el-select>
            </el-form-item>
        </el-form>

        <!-- 报名人员列表 -->
        <el-table :data="enrollList" border v-loading="loading">
            <el-table-column label="姓名" prop="nickName" align="center" />
            <el-table-column label="学号" prop="studentId" align="center" />

            <el-table-column label="签到状态" align="center">
                <template slot-scope="scope">
                    <el-tag v-if="scope.row.participationStatus == 0" type="info">已报名未参与</el-tag>
                    <el-tag v-else-if="scope.row.participationStatus == 1" type="success">已参与</el-tag>
                    <el-tag v-else-if="scope.row.participationStatus == 2" type="warning">缺席</el-tag>
                    <el-tag v-else type="info">未知</el-tag>
                </template>
            </el-table-column>

            <el-table-column label="操作" align="center" width="120">
                <template slot-scope="scope">
                    <el-button v-if="scope.row.participationStatus == 0" type="primary" size="mini"
                        @click="handleSign(scope.row)">
                        签到
                    </el-button>
                    <span v-else>已签到</span>
                </template>
            </el-table-column>
        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize" @pagination="getList" />

        <!-- 1. 新增：签到成功图片展示弹窗 -->
        <el-dialog title="签到成功" :visible.sync="imageDialogVisible" width="400px" center :close-on-click-modal="false">
            <!-- 1.1 图片展示区域 -->
            <div class="image-container" style="text-align: center;">
                <!-- 直接显示图片，不使用严格的错误处理 -->
                <img :src="signImageUrl" alt="签到成功二维码" style="width: 310px; height: auto;"
                    onerror="this.src='data:image/svg+xml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj4KPHJlY3Qgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiIGZpbGw9IiNmNWY1ZjUiLz4KPHJlY3QgeD0iMjAiIHk9IjIwIiB3aWR0aD0iNjAiIGhlaWdodD0iNjAiIGZpbGw9IiNmZmYiIHJ4PSIxMCIvPgo8cGF0aCBkPSJNMTAgMTAgOTAgOTAgTTEwIDkwIDkwIDEwIiBzdHJva2U9IiMwMDAiIHN0cm9rZS13aWR0aD0iMiIvPgo8c3RvcCBvZmZzZXQ9IjAlIiBmaWxsPSIjZmZmIi8+CjxyZWN0IHg9IjMwIiB5PSIzMCIgd2lkdGg9IjQwIiBoZWlnaHQ9IjQwIiBmaWxsPSIjMDBmZmZmIiBzdHJva2U9IiMwMDAiIHN0cm9rZS13aWR0aD0iMSIvPgo8L3N2Zz4='" />

                <!-- 1.2 图片不存在提示 -->
                <p v-if="!imageExist" style="color: #ff9900; margin-top: 10px;">
                    提示：当前显示的是默认签到图片
                </p>
            </div>
            <!-- 弹窗底部按钮 -->
            <div slot="footer" class="dialog-footer">
                <el-button type="primary" @click="imageDialogVisible = false">确 定</el-button>
            </div>
        </el-dialog>
    </div>
</template>
<script>
// 导入需要的图标组件（RuoYi Vue3需导入，Vue2可忽略）

import { scansignEnroll } from "@/api/activity/sign";
import { selectActivityEnrollStatus } from "@/api/activity/enrollinfo";
import { listActivityinfo } from "@/api/activity/activityinfo";

export default {
    name: "ActivitySign",

    data() {
        return {
            loading: false,
            queryParams: {
                pageNum: 1,    // 2.1 新增：分页参数（原代码缺失，补充完整）
                pageSize: 10,
                activityName: ""
            },
            activityList: [],
            activityId: null,
            enrollList: [],
            total: 0,        // 2.2 新增：分页总数（原代码缺失，补充完整）
            // 2.3 新增：图片展示相关变量
            imageDialogVisible: false, // 图片弹窗显示状态
            signImageUrl: "",          // 签到成功返回的二维码URL
            imageExist: true           // 图片是否为真实存在的图片（非默认）
        };
    },

    created() {
        this.handleQuery();
    },
    methods: {
        /** 查询活动 */
        handleQuery() {
            this.activityId = null;
            this.enrollList = [];

            listActivityinfo({
                activityName: this.queryParams.activityName,
                status: 2 // 进行中的活动
            }).then(res => {
                this.activityList = res.rows || [];
                if (this.activityList.length === 0) {
                    this.$message.warning("未查询到活动");
                }
            });
        },
        handleActivityChange(val) {
            if (!val) {
                this.enrollList = [];
                return;
            }
            this.getEnrollList();
        },

        /** 查询报名人员 */
        getEnrollList() {
            if (!this.activityId) return;

            this.loading = true;
            selectActivityEnrollStatus({ activityId: this.activityId }).then(res => {
                this.enrollList = res.rows || [];
                this.total = res.total || 0; // 3. 新增：赋值分页总数
                this.loading = false;
            });
        },

        /** 签到（核心修改） */
        handleSign(row) {
            if (row.participationStatus !== 0) return;

            this.$confirm("确认给该同学签到？", "提示", {
                type: "warning"
            }).then(() => {
                // 4. 修改：接收后端返回的图片URL数据
                scansignEnroll(row.enrollId).then(res => {
                    // 4.1 原有逻辑：提示签到成功并刷新列表
                    this.$message.success(res.msg || "签到成功");
                    this.getEnrollList();

                    // 4.2 新增：处理后端返回的图片数据
                    console.log('后端返回数据:', res);
                    if (res.data) {
                        console.log('imageUrl:', res.data.imageUrl);
                        // 4.2.1 使用后端返回的URL
                        this.signImageUrl = this.getFullImageUrl(res.data.imageUrl);
                        // 4.2.2 记录图片是否为真实存在的图片
                        this.imageExist = res.data.imageExist || true;
                        // 4.2.3 打开图片展示弹窗
                        this.imageDialogVisible = true;
                    }
                }).catch(error => {
                    // 4.3 新增：签到失败的异常处理
                    this.$message.error(error.msg || "签到失败");
                    console.error('签到失败:', error);
                });
            });
        },

        /** 5. 新增：拼接完整的图片访问URL */
        getFullImageUrl(imageUrl) {
            if (!imageUrl) {
                // 如果没有图片URL，返回空字符串
                return "";
            }

            // 直接返回完整URL，不进行任何转换
            return imageUrl;
        },

        /** 6. 新增：图片加载失败的处理 */
        handleImageError() {
            // 图片加载失败时，显示默认图片
            this.signImageUrl = '';
            this.imageExist = false;
        }
    }
};
</script>
<style scoped>
.mb10 {
    margin-bottom: 10px;
}

/* 7. 新增：图片弹窗样式优化 */
.image-container {
    padding: 10px 0;
}

.image-loading,
.image-error {
    width: 300px;
    height: 200px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    background-color: #f5f5f5;
}
</style>