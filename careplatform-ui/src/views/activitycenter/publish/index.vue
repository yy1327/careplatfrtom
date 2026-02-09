<template>
    <div class="app-container">
        <el-form ref="form" :model="form" :rules="rules" label-width="110px">
            <!-- 活动名称 -->
            <el-form-item label="活动名称" prop="activityName">
                <el-input v-model="form.activityName" />
            </el-form-item>

            <!-- 活动类型 -->
            <el-form-item label="活动类型" prop="activityType">
                <el-select v-model="form.activityType" placeholder="请选择活动类型">
                    <el-option v-for="item in dict.type.sys_activity_type" :key="item.value" :label="item.label"
                        :value="item.value" />
                </el-select>
            </el-form-item>

            <!-- 学分数（只读，自动计算） -->
            <el-form-item label="学分数" prop="creditValue">
                <el-input-number v-model="form.creditValue" :min="0" disabled />
                <span style="color:#909399; margin-left:10px">注：每30分钟计1学分</span>
            </el-form-item>

            <!-- 报名开始时间 -->
            <el-form-item label="报名开始时间" required>
                <el-date-picker v-model="enrollStartDate" type="date" placeholder="选择开始日期" value-format="yyyy-MM-dd"
                    style="width: 180px; margin-right: 10px" />
                <el-time-select v-model="enrollStartTime" start="00:00" step="00:30" end="23:30" placeholder="选择开始时间"
                    style="width: 160px" />
            </el-form-item>

            <!-- 报名结束时间 -->
            <el-form-item label="报名结束时间" required>
                <el-date-picker v-model="enrollEndDate" type="date" placeholder="选择结束日期" value-format="yyyy-MM-dd"
                    style="width: 180px; margin-right: 10px" />
                <el-time-select v-model="enrollEndTime" start="00:00" step="00:30" end="23:30" placeholder="选择结束时间"
                    style="width: 160px" />
            </el-form-item>

            <!-- 活动开始时间 -->
            <el-form-item label="活动开始时间" required>
                <el-date-picker v-model="activityStartDate" type="date" placeholder="选择活动日期" value-format="yyyy-MM-dd"
                    style="width: 180px; margin-right: 10px" @change="calculateCredit" />
                <el-time-select v-model="activityStartTime" start="00:00" step="00:30" end="23:30" placeholder="选择活动时间"
                    style="width: 160px" @change="calculateCredit" />
            </el-form-item>

            <!-- 新增：活动结束时间 -->
            <el-form-item label="活动结束时间" required>
                <el-date-picker v-model="activityEndDate" type="date" placeholder="选择结束日期" value-format="yyyy-MM-dd"
                    style="width: 180px; margin-right: 10px" @change="calculateCredit" />
                <el-time-select v-model="activityEndTime" start="00:00" step="00:30" end="23:30" placeholder="选择结束时间"
                    style="width: 160px" @change="calculateCredit" />
            </el-form-item>

            <!-- 地点 -->
            <el-form-item label="活动地点">
                <el-input v-model="form.location" />
            </el-form-item>

            <!-- 人数上限 -->
            <el-form-item label="人数上限" prop="maxPeople">
                <el-input-number v-model="form.maxPeople" :min="1" />
            </el-form-item>

            <!-- 活动介绍 -->
            <el-form-item label="活动介绍">
                <el-input type="textarea" v-model="form.description" :rows="4" />
            </el-form-item>

            <!-- 操作按钮 -->
            <el-form-item>
                <el-button type="primary" @click="submit">
                    发布
                </el-button>
                <el-button @click="reset">
                    重置
                </el-button>
            </el-form-item>
        </el-form>
    </div>
</template>

<script>
import { publishActivity } from '@/api/activitycenter/activitylist/'
import dayjs from 'dayjs' // 引入dayjs处理时间计算

export default {
    dicts: ['sys_activity_type'],

    data() {
        return {
            form: {
                activityName: '',
                activityType: null,
                creditValue: 0, // 初始学分0
                description: '',
                enrollStart: null,
                enrollEnd: null,
                activityTime: null, // 活动开始时间
                activityEnd: null,  // 新增：活动结束时间
                location: '',
                maxPeople: null
            },

            // 报名时间拆分字段
            enrollStartDate: '',
            enrollStartTime: '',
            enrollEndDate: '',
            enrollEndTime: '',

            // 活动时间拆分字段（重命名更清晰）
            activityStartDate: '', // 原activityDate
            activityStartTime: '', // 原activityTime
            activityEndDate: '',   // 新增：活动结束日期
            activityEndTime: '',   // 新增：活动结束时间

            // 表单校验规则
            rules: {
                activityName: [
                    { required: true, message: '请输入活动名称', trigger: 'blur' }
                ],
                activityType: [
                    { required: true, message: '请选择活动类型', trigger: 'change' }
                ],
                creditValue: [
                    { required: true, message: '学分将自动计算', trigger: 'change' }
                ],
                maxPeople: [
                    { required: true, message: '请输入人数上限', trigger: 'blur' }
                ]
            }
        }
    },

    methods: {
        // 核心：自动计算学分（每30分钟1学分）
        calculateCredit() {
            // 校验是否完整选择了活动开始/结束时间
            if (!this.activityStartDate || !this.activityStartTime || !this.activityEndDate || !this.activityEndTime) {
                this.form.creditValue = 0
                return
            }

            // 拼接完整的开始/结束时间
            const startDateTime = dayjs(`${this.activityStartDate} ${this.activityStartTime}:00`)
            const endDateTime = dayjs(`${this.activityEndDate} ${this.activityEndTime}:00`)

            // 校验结束时间不能早于开始时间
            if (endDateTime.isBefore(startDateTime)) {
                this.$message.warning('活动结束时间不能早于开始时间')
                this.form.creditValue = 0
                return
            }

            // 计算时间差（分钟）
            const diffMinutes = endDateTime.diff(startDateTime, 'minute')
            // 每30分钟1学分，向下取整（例如：29分钟=0学分，30分钟=1学分，60分钟=2学分）
            const credit = Math.floor(diffMinutes / 30)
            this.form.creditValue = credit > 0 ? credit : 0
        },

        submit() {
            // 1. 报名时间校验
            if (!this.enrollStartDate || !this.enrollStartTime || !this.enrollEndDate || !this.enrollEndTime) {
                this.$message.error('请完整选择报名开始和结束时间')
                return
            }

            // 2. 活动时间校验
            if (!this.activityStartDate || !this.activityStartTime || !this.activityEndDate || !this.activityEndTime) {
                this.$message.error('请完整选择活动开始和结束时间')
                return
            }

            // 3. 再次校验活动时间逻辑（防止手动修改）
            const startDateTime = dayjs(`${this.activityStartDate} ${this.activityStartTime}:00`)
            const endDateTime = dayjs(`${this.activityEndDate} ${this.activityEndTime}:00`)
            if (endDateTime.isBefore(startDateTime)) {
                this.$message.error('活动结束时间不能早于开始时间')
                return
            }

            // 4. 拼接时间字段
            this.form.enrollStart = `${this.enrollStartDate} ${this.enrollStartTime}:00`
            this.form.enrollEnd = `${this.enrollEndDate} ${this.enrollEndTime}:00`
            this.form.activityTime = `${this.activityStartDate} ${this.activityStartTime}:00` // 活动开始时间
            this.form.activityEnd = `${this.activityEndDate} ${this.activityEndTime}:00`     // 活动结束时间

            // 5. 表单校验&提交
            this.$refs.form.validate(valid => {
                if (!valid) return

                publishActivity(this.form).then(() => {
                    this.$message.success('发布成功，等待审核')
                    this.reset()
                }).catch(err => {
                    this.$message.error('发布失败：' + (err.msg || '未知错误'))
                })
            })
        },

        reset() {
            this.$refs.form.resetFields()

            // 重置所有时间字段
            this.enrollStartDate = ''
            this.enrollStartTime = ''
            this.enrollEndDate = ''
            this.enrollEndTime = ''
            this.activityStartDate = ''
            this.activityStartTime = ''
            this.activityEndDate = ''
            this.activityEndTime = ''

            // 重置其他字段
            this.form.creditValue = 0
            this.form.maxPeople = null
            this.form.location = ''
            this.form.description = ''
        }
    }
}
</script>
