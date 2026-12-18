<template>
  <div class="admin-login">
    <div class="login-bg"></div>
    <div class="login-box">
      <div class="brand">
        <span class="seal">余</span>
        <div>
          <h1>大余 · 个人网站</h1>
          <p>内容管理后台</p>
        </div>
      </div>

      <el-form ref="formRef" :model="form" :rules="rules" label-position="top" class="form" @keyup.enter="handleLogin">
        <el-form-item label="管理员账号" prop="username">
          <el-input v-model="form.username" size="large" placeholder="请输入账号" :prefix-icon="User" />
        </el-form-item>
        <el-form-item label="登录密码" prop="password">
          <el-input v-model="form.password" type="password" size="large" placeholder="请输入密码" show-password
            :prefix-icon="Lock" />
        </el-form-item>
        <el-button type="primary" size="large" class="submit" :loading="loading" @click="handleLogin">
          登 录 后 台
        </el-button>
      </el-form>

      <div class="tips">
        <p>默认账号：admin ／ 123456</p>
        <div class="links">
          <router-link to="/">返回网站首页</router-link>
          <router-link to="/login">前台用户登录</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { authApi } from '../../api'

const router = useRouter()
const route = useRoute()
const formRef = ref()
const loading = ref(false)

const form = reactive({ username: 'admin', password: '123456' })

const rules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

async function handleLogin() {
  await formRef.value.validate()
  loading.value = true
  try {
    const res = await authApi.adminLogin(form)
    localStorage.setItem('dayu_admin_token', res.data.token)
    localStorage.setItem('dayu_admin_info', JSON.stringify(res.data.userInfo))
    ElMessage.success('登录成功，欢迎回来！')
    router.push(route.query.redirect || '/admin/dashboard')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.admin-login {
  min-height: 100vh;
  display: grid;
  place-items: center;
  position: relative;
  overflow: hidden;
  background: #12211c;
}

.login-bg {
  position: absolute;
  inset: 0;
  background:
    radial-gradient(circle at 20% 20%, rgba(31, 95, 79, 0.55), transparent 45%),
    radial-gradient(circle at 80% 80%, rgba(191, 160, 99, 0.28), transparent 45%),
    linear-gradient(135deg, #0d1a16, #1c3a30);
}

.login-bg::after {
  content: '大余';
  position: absolute;
  right: 4%;
  bottom: 2%;
  font-family: var(--serif);
  font-size: 24vw;
  color: rgba(247, 243, 234, 0.03);
  line-height: 1;
}

.login-box {
  position: relative;
  width: 420px;
  max-width: 90%;
  background: rgba(255, 253, 248, 0.98);
  padding: 44px 42px 34px;
  border-top: 3px solid var(--gold);
  box-shadow: 0 30px 80px rgba(0, 0, 0, 0.35);
}

.brand {
  display: flex;
  gap: 14px;
  align-items: center;
  margin-bottom: 32px;
}

.seal {
  width: 50px;
  height: 50px;
  display: grid;
  place-items: center;
  background: var(--primary);
  color: var(--gold-light);
  font-family: var(--serif);
  font-size: 26px;
  border: 1px solid var(--gold);
}

.brand h1 {
  font-size: 21px;
  letter-spacing: 0.1em;
}

.brand p {
  margin: 4px 0 0;
  font-size: 11px;
  letter-spacing: 0.22em;
  color: var(--ink-3);
}

.submit {
  width: 100%;
  height: 46px;
  letter-spacing: 0.2em;
  margin-top: 8px;
}

.tips {
  margin-top: 24px;
  padding-top: 18px;
  border-top: 1px solid var(--line);
  font-size: 12px;
  color: var(--ink-3);
  text-align: center;
}

.tips p {
  margin-bottom: 8px;
}

.links {
  display: flex;
  justify-content: center;
  gap: 18px;
}

.links a:hover {
  color: var(--primary);
}
</style>
