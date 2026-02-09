<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="活动ID" prop="activityId">
        <el-input v-model="queryParams.activityId" placeholder="请输入活动ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="活动名称" prop="activityName">
        <el-input v-model="queryParams.activityName" placeholder="请输入活动名称" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="活动类型" prop="activityType">
        <el-select v-model="queryParams.activityType" placeholder="请选择活动类型" clearable>
          <el-option v-for="dict in dict.type.sys_activity_type" :key="dict.value" :label="dict.label"
            :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="学分数" prop="creditValue">
        <el-input v-model="queryParams.creditValue" placeholder="请输入学分数" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="发起人" prop="nickName">
        <el-input v-model="queryParams.nickName" placeholder="请输入发起人" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="报名开始时间" prop="enrollStart">
        <el-date-picker clearable v-model="queryParams.enrollStart" type="date" value-format="yyyy-MM-dd"
          placeholder="请选择报名开始时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="报名结束时间" prop="enrollEnd">
        <el-date-picker clearable v-model="queryParams.enrollEnd" type="date" value-format="yyyy-MM-dd"
          placeholder="请选择报名结束时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="活动时间" prop="activityTime">
        <el-date-picker clearable v-model="queryParams.activityTime" type="date" value-format="yyyy-MM-dd"
          placeholder="请选择活动时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="活动地点" prop="location">
        <el-input v-model="queryParams.location" placeholder="请输入活动地点" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="最大报名人数" prop="maxPeople">
        <el-input v-model="queryParams.maxPeople" placeholder="请输入最大报名人数" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="已报名人数" prop="enrolledCount">
        <el-input v-model="queryParams.enrolledCount" placeholder="请输入已报名人数" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option v-for="dict in dict.type.sys_activity_status" :key="dict.value" :label="dict.label"
            :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="活动图片路径" prop="imagePath">
        <el-input v-model="queryParams.imagePath" placeholder="请输入活动图片路径" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker clearable v-model="queryParams.createTime" type="date" value-format="yyyy-MM-dd"
          placeholder="请选择创建时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd"
          v-hasPermi="['activity:activityinfo:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate"
          v-hasPermi="['activity:activityinfo:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['activity:activityinfo:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['activity:activityinfo:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="activityinfoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="活动ID" align="center" prop="activityId" />
      <el-table-column label="活动名称" align="center" prop="activityName" />
      <el-table-column label="活动类型" align="center" prop="activityType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_activity_type" :value="scope.row.activityType" />
        </template>
      </el-table-column>
      <el-table-column label="学分数" align="center" prop="creditValue" />
      <el-table-column label="发起人" align="center" prop="nickName" />
      <el-table-column label="活动介绍" align="center" prop="description" />
      <el-table-column label="报名开始时间" align="center" prop="enrollStart" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.enrollStart, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="报名结束时间" align="center" prop="enrollEnd" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.enrollEnd, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="活动时间" align="center" prop="activityTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.activityTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="活动地点" align="center" prop="location" />
      <el-table-column label="最大报名人数" align="center" prop="maxPeople" />
      <el-table-column label="已报名人数" align="center" prop="enrolledCount" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_activity_status" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="活动图片路径" align="center" prop="imagePath" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['activity:activityinfo:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)"
            v-hasPermi="['activity:activityinfo:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <!-- 添加或修改活动信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="活动名称" prop="activityName">
          <el-input v-model="form.activityName" placeholder="请输入活动名称" />
        </el-form-item>
        <el-form-item label="活动类型" prop="activityType">
          <el-select v-model="form.activityType" placeholder="请选择活动类型">
            <el-option v-for="dict in dict.type.sys_activity_type" :key="dict.value" :label="dict.label"
              :value="parseInt(dict.value)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="学分数" prop="creditValue">
          <el-input v-model="form.creditValue" placeholder="请输入学分数" />
        </el-form-item>
        <el-form-item label="发起人ID" prop="creatorId">
          <el-input v-model="form.creatorId" placeholder="请输入发起人" />
        </el-form-item>
        <el-form-item label="活动介绍" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="报名开始时间" prop="enrollStart">
          <el-date-picker v-model="form.enrollStart" type="datetime" value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="选择报名开始时间" />
        </el-form-item>
        <el-form-item label="报名结束时间" prop="enrollEnd">
          <el-date-picker clearable v-model="form.enrollEnd" type="datetime" value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择报名结束时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="活动时间" prop="activityTime">
          <el-date-picker clearable v-model="form.activityTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择活动时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="活动地点" prop="location">
          <el-input v-model="form.location" placeholder="请输入活动地点" />
        </el-form-item>
        <el-form-item label="最大报名人数" prop="maxPeople">
          <el-input v-model="form.maxPeople" placeholder="请输入最大报名人数" />
        </el-form-item>
        <el-form-item label="已报名人数" prop="enrolledCount">
          <el-input v-model="form.enrolledCount" placeholder="请输入已报名人数" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
            <el-option v-for="dict in dict.type.sys_activity_status" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="活动图片路径" prop="imagePath">
          <el-input v-model="form.imagePath" placeholder="请输入活动图片路径" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listActivityinfo, getActivityinfo, delActivityinfo, addActivityinfo, updateActivityinfo } from "@/api/activity/activityinfo"

export default {
  name: "Activityinfo",
  dicts: ['sys_activity_status', 'sys_activity_type'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 活动信息表格数据
      activityinfoList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        activityId: null,
        activityName: null,
        activityType: null,
        creditValue: null,
        creatorId: null,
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
        createTime: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        activityName: [
          { required: true, message: "活动名称不能为空", trigger: "blur" }
        ],
        activityType: [
          { required: true, message: "活动类型不能为空", trigger: "change" }
        ],
        creditValue: [
          { required: true, message: "学分数不能为空", trigger: "blur" }
        ],
        creatorId: [
          { required: true, message: "发起人ID不能为空", trigger: "blur" }
        ],
        enrollStart: [
          { required: true, message: "报名开始时间不能为空", trigger: "blur" }
        ],
        enrollEnd: [
          { required: true, message: "报名结束时间不能为空", trigger: "blur" }
        ],
        activityTime: [
          { required: true, message: "活动时间不能为空", trigger: "blur" }
        ],
        maxPeople: [
          { required: true, message: "最大报名人数不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {

    /** 查询活动信息列表 */
    getList() {
      this.loading = true
      listActivityinfo(this.queryParams).then(response => {
        this.activityinfoList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        activityId: null,
        activityName: null,
        activityType: null,
        creditValue: null,
        creatorId: null,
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
        createTime: null,
        updateTime: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.activityId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加活动信息"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const activityId = row.activityId || this.ids
      getActivityinfo(activityId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改活动信息"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.activityId != null) {
            updateActivityinfo(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addActivityinfo(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const activityIds = row.activityId || this.ids
      this.$modal.confirm('是否确认删除活动信息编号为"' + activityIds + '"的数据项？').then(function () {
        return delActivityinfo(activityIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => { })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('activity/activityinfo/export', {
        ...this.queryParams
      }, `activityinfo_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
