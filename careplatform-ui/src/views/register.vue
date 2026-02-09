<template>
  <div class="register">
    <el-form ref="registerForm" :model="registerForm" :rules="registerRules" class="register-form">
      <h3 class="title">{{ title }}</h3>

      <!-- 用户名 -->
      <el-form-item prop="username">
        <el-input v-model="registerForm.username" placeholder="账户名">
          <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>

      <!-- 密码 -->
      <el-form-item prop="password">
        <el-input v-model="registerForm.password" type="password" placeholder="密码" @keyup.enter.native="handleRegister">
          <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>

      <!-- 确认密码 -->
      <el-form-item prop="confirmPassword">
        <el-input v-model="registerForm.confirmPassword" type="password" placeholder="确认密码"
          @keyup.enter.native="handleRegister">
          <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>

      <!-- 学号 -->
      <el-form-item prop="studentNo">
        <el-input v-model="registerForm.studentNo" placeholder="请输入学号" clearable />
      </el-form-item>


      <!-- 学院 -->
      <el-form-item prop="college">
        <el-select v-model="registerForm.college" placeholder="请选择学院">
          <el-option v-for="dict in collegeOptions" :key="dict.dictValue" :label="dict.dictLabel"
            :value="dict.dictValue" />
        </el-select>
      </el-form-item>

      <!-- 专业 -->
      <el-form-item prop="major">
        <el-select v-model="registerForm.major" placeholder="请选择专业">
          <el-option v-for="dict in majorOptions" :key="dict.dictValue" :label="dict.dictLabel"
            :value="dict.dictValue" />
        </el-select>
      </el-form-item>

      <!-- 年级 -->
      <el-form-item prop="grade">
        <el-select v-model="registerForm.grade" placeholder="请选择年级">
          <el-option v-for="dict in gradeOptions" :key="dict.dictValue" :label="dict.dictLabel"
            :value="dict.dictValue" />
        </el-select>
      </el-form-item>

      <!-- 班级 -->
      <el-form-item prop="className">
        <el-input v-model="registerForm.className" placeholder="请输入班级" clearable />
      </el-form-item>

      <!-- 验证码 -->
      <el-form-item prop="code" v-if="captchaEnabled">
        <el-input v-model="registerForm.code" placeholder="验证码" style="width: 63%" @keyup.enter.native="handleRegister">
          <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon" />
        </el-input>
        <div class="register-code">
          <img :src="codeUrl" @click="getCode" class="register-code-img" />
        </div>
      </el-form-item>

      <!-- 注册按钮 -->
      <el-form-item>
        <el-button :loading="loading" type="primary" style="width: 100%" @click.native.prevent="handleRegister">
          <span v-if="!loading">注 册</span>
          <span v-else>注 册 中...</span>
        </el-button>
        <div style="float: right">
          <router-link class="link-type" to="/login">使用已有账户登录</router-link>
        </div>
      </el-form-item>
    </el-form>

    <!-- 底部 -->
    <div class="el-register-footer">
      <span>{{ footerContent }}</span>
    </div>
  </div>
</template>

<script>
import { getCodeImg, register } from "@/api/login"
import defaultSettings from "@/settings"
import { getDicts } from "@/api/system/dict/data"

export default {
  name: "Register",

  data() {
    const equalToPassword = (rule, value, callback) => {
      if (this.registerForm.password !== value) {
        callback(new Error("两次输入的密码不一致"))
      } else {
        callback()
      }
    }

    return {
      title: process.env.VUE_APP_TITLE,
      footerContent: defaultSettings.footerContent,
      codeUrl: "",
      loading: false,
      captchaEnabled: true,
      collegeOptions: [],
      majorOptions: [],
      gradeOptions: [],

      registerForm: {
        username: "",
        password: "",
        confirmPassword: "",
        studentNo: "",
        college: "",
        major: "",
        grade: "",
        code: "",
        className: "",
        uuid: ""
      },

      registerRules: {
        username: [
          { required: true, message: "请输入账号", trigger: "blur" },
          { min: 2, max: 20, message: "账号长度 2-20 位", trigger: "blur" }
        ],
        password: [
          { required: true, message: "请输入密码", trigger: "blur" },
          { min: 5, max: 20, message: "密码长度 5-20 位", trigger: "blur" }
        ],
        confirmPassword: [
          { required: true, message: "请确认密码", trigger: "blur" },
          { validator: equalToPassword, trigger: "blur" }
        ],
        studentNo: [
          { required: true, message: "请输入学号", trigger: "blur" }
        ],

        college: [
          { required: true, message: "请选择学院", trigger: "change" }
        ],
        major: [
          { required: true, message: "请选择专业", trigger: "change" }
        ],
        grade: [
          { required: true, message: "请选择年级", trigger: "change" }
        ],
        className: [
          { required: true, message: "请输入班级", trigger: "blur" }
        ],
        code: [
          { required: true, message: "请输入验证码", trigger: "change" }
        ]
      }
    }
  },

  created() {
    this.getCode()
    this.loadDicts()
  },

  methods: {
    getCode() {
      getCodeImg().then(res => {
        this.captchaEnabled =
          res.captchaEnabled === undefined ? true : res.captchaEnabled
        if (this.captchaEnabled) {
          this.codeUrl = "data:image/gif;base64," + res.img
          this.registerForm.uuid = res.uuid
        }
      })
    },
    loadDicts() {
      getDicts("sys_college").then(res => {
        this.collegeOptions = res.data
      })
      getDicts("sys_major").then(res => {
        this.majorOptions = res.data
      })
      getDicts("sys_grade").then(res => {
        this.gradeOptions = res.data
      })
    },

    handleRegister() {
      this.$refs.registerForm.validate(valid => {
        if (!valid) return
        this.loading = true
        register(this.registerForm)
          .then(() => {
            this.$alert(
              `<font color='red'>恭喜你，账号 ${this.registerForm.username} 注册成功！</font>`,
              "系统提示",
              { dangerouslyUseHTMLString: true }
            ).then(() => {
              this.$router.push("/login")
            })
          })
          .finally(() => {
            this.loading = false
            if (this.captchaEnabled) {
              this.getCode()
            }
          })
      })
    }
  }
}
</script>

<style scoped lang="scss">
.register {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  background-image: url("../assets/images/login-background.jpg");
  background-size: cover;
}

.title {
  margin-bottom: 30px;
  text-align: center;
  color: #707070;
}

.register-form {
  width: 400px;
  padding: 25px;
  background: #fff;
  border-radius: 6px;
}

.register-code {
  width: 33%;
  float: right;
}

.register-code-img {
  height: 38px;
  cursor: pointer;
}

.el-register-footer {
  position: fixed;
  bottom: 0;
  width: 100%;
  text-align: center;
  color: #fff;
}
</style>
