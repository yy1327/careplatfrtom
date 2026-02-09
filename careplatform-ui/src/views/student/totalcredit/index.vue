<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户ID" prop="userId">
        <el-input v-model="queryParams.userId" placeholder="请输入用户ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="信誉积分" prop="reputationScore">
        <el-input v-model="queryParams.reputationScore" placeholder="请输入信誉积分" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="总学分" prop="totalCredit">
        <el-input v-model="queryParams.totalCredit" placeholder="请输入总学分" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="主题引领学分" prop="themeCredit">
        <el-input v-model="queryParams.themeCredit" placeholder="请输入主题引领学分" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="文化健康学分" prop="cultureCredit">
        <el-input v-model="queryParams.cultureCredit" placeholder="请输入文化健康学分" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="创新创业学分" prop="innovationCredit">
        <el-input v-model="queryParams.innovationCredit" placeholder="请输入创新创业学分" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="社会实践学分" prop="practiceCredit">
        <el-input v-model="queryParams.practiceCredit" placeholder="请输入社会实践学分" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd"
          v-hasPermi="['student:totalcredit:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate"
          v-hasPermi="['student:totalcredit:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['student:totalcredit:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['student:totalcredit:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="totalcreditList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="学分ID" align="center" prop="creditId" />
      <el-table-column label="用户ID" align="center" prop="userId" />
      <el-table-column label="信誉积分" align="center" prop="reputationScore" />
      <el-table-column label="总学分" align="center" prop="totalCredit" />
      <el-table-column label="主题引领学分" align="center" prop="themeCredit" />
      <el-table-column label="文化健康学分" align="center" prop="cultureCredit" />
      <el-table-column label="创新创业学分" align="center" prop="innovationCredit" />
      <el-table-column label="社会实践学分" align="center" prop="practiceCredit" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['student:totalcredit:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)"
            v-hasPermi="['student:totalcredit:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <!-- 添加或修改学分汇总对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户ID" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入学生ID" />
        </el-form-item>
        <el-form-item label="信誉积分" prop="reputationScore">
          <el-input v-model="form.reputationScore" placeholder="请输入信誉积分" />
        </el-form-item>
        <el-form-item label="总学分" prop="totalCredit">
          <el-input v-model="form.totalCredit" placeholder="请输入总学分" />
        </el-form-item>
        <el-form-item label="主题引领学分" prop="themeCredit">
          <el-input v-model="form.themeCredit" placeholder="请输入主题引领学分" />
        </el-form-item>
        <el-form-item label="文化健康学分" prop="cultureCredit">
          <el-input v-model="form.cultureCredit" placeholder="请输入文化健康学分" />
        </el-form-item>
        <el-form-item label="创新创业学分" prop="innovationCredit">
          <el-input v-model="form.innovationCredit" placeholder="请输入创新创业学分" />
        </el-form-item>
        <el-form-item label="社会实践学分" prop="practiceCredit">
          <el-input v-model="form.practiceCredit" placeholder="请输入社会实践学分" />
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
import { listTotalcredit, getTotalcredit, delTotalcredit, addTotalcredit, updateTotalcredit } from "@/api/student/totalcredit"

export default {
  name: "Totalcredit",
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
      // 学分汇总表格数据
      totalcreditList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        reputationScore: null,
        totalCredit: null,
        themeCredit: null,
        cultureCredit: null,
        innovationCredit: null,
        practiceCredit: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          { required: true, message: "用户ID不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询学分汇总列表 */
    getList() {
      this.loading = true
      listTotalcredit(this.queryParams).then(response => {
        this.totalcreditList = response.rows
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
        creditId: null,
        userId: null,
        reputationScore: null,
        totalCredit: null,
        themeCredit: null,
        cultureCredit: null,
        innovationCredit: null,
        practiceCredit: null,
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
      this.ids = selection.map(item => item.creditId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加学分汇总"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const creditId = row.creditId || this.ids
      getTotalcredit(creditId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改学分汇总"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.creditId != null) {
            updateTotalcredit(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addTotalcredit(this.form).then(response => {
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
      const creditIds = row.creditId || this.ids
      this.$modal.confirm('是否确认删除学分汇总编号为"' + creditIds + '"的数据项？').then(function () {
        return delTotalcredit(creditIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => { })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('student/totalcredit/export', {
        ...this.queryParams
      }, `totalcredit_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
