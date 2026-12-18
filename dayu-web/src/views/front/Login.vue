<template>
  <div class="login-page">
    <div class="login-visual">
      <img src="/images/banner-1.jpg" alt="大余" />
      <div class="visual-mask"></div>
      <div class="visual-content">
        <span class="seal">余</span>
        <h1>大余 · 我的家乡</h1>
        <p>世界钨都 · 牡丹亭故乡</p>
        <div class="visual-line"></div>
        <p class="visual-desc">用代码记录家乡的山水人文，让更多人认识江西大余。</p>
      </div>
      <router-link to="/" class="back-home">
        <el-icon><ArrowLeft /></el-icon> 返回首页
      </router-link>
    </div>

    <div class="login-panel">
      <div class="panel-inner">
        <div class="tabs">
          <button :class="{ active: mode === 'login' }" @click="mode = 'login'">用户登录</button>
          <button :class="{ active: mode === 'register' }" @click="mode = 'register'">注册账号</button>
        </div>

        <el-form v-if="mode === 'login'" ref="loginRef" :model="loginForm" :rules="loginRules" label-position="top"
          class="form">
          <el-form-item label="账号" prop="username">
            <el-input v-model="loginForm.username" placeholder="请输入账号" size="large" :prefix-icon="User" />
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" size="large" show-password
              :prefix-icon="Lock" @keyup.enter="handleLogin" />
          </el-form-item>
          <el-button type="primary" size="large" class="submit" :loading="loading" @click="handleLogin">
            登 录
          </el-button>
          <p class="hint">体验账号：liyuan / 123456</p>
        </el-form>

        <el-form v-else ref="registerRef" :model="registerForm" :rules="registerRules" label-position="top" class="form">
          <el-form-item label="账号" prop="username">
            <el-input v-model="registerForm.username" placeholder="3-20 个字符" size="large" :prefix-icon="User" />
          </el-form-item>
          <el-form-item label="昵称" prop="nickname">
            <el-input v-model="registerForm.nickname" placeholder="展示给其他访客的名字" size="large" :prefix-icon="Avatar" />
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="registerForm.email" placeholder="选填" size="large" :prefix-icon="Message" />
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="registerForm.password" type="password" placeholder="至少 6 位" size="large" show-password
              :prefix-icon="Lock" />
          </el-form-item>
          <el-button type="primary" size="large" class="submit" :loading="loading" @click="handleRegister">
            注 册
          </el-button>
        </el-form>

        <router-link to="/admin/login" class="admin-entry">我是管理员，前往后台登录 →</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock, Avatar, Message } from '@element-plus/icons-vue'
import { authApi } from '../../api'
import { setUser } from '../../store/user'

const router = useRouter()
const route = useRoute()

const mode = ref('login')
const loading = ref(false)
const loginRef = ref()
const registerRef = ref()

const loginForm = reactive({ username: '', password: '' })
const registerForm = reactive({ username: '', nickname: '', email: '', password: '' })

const loginRules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const registerRules = {
  username: [
    { required: true, message: '请输入账号', trigger: 'blur' },
    { min: 3, max: 20, message: '账号长度需在 3-20 个字符之间', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码至少 6 位', trigger: 'blur' }
  ],
  email: [{ type: 'email', message: '邮箱格式不正确', trigger: 'blur' }]
}

async function handleLogin() {
  await loginRef.value.validate()
  loading.value = true
  try {
    const res = await authApi.userLogin(loginForm)
    setUser(res.data.userInfo)
    ElMessage.success('欢迎回来，' + (res.data.userInfo.nickname || res.data.userInfo.username))
    router.push(route.query.redirect || '/')
  } finally {
    loading.value = false
  }
}

async function handleRegister() {
  await registerRef.value.validate()
  loading.value = true
  try {
    await authApi.userRegister(registerForm)
    ElMessage.success('注册成功，请登录')
    loginForm.username = registerForm.username
    loginForm.password = ''
    mode.value = 'login'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1.1fr 1fr;
  background: var(--paper);
}

.login-visual {
  position: relative;
  overflow: hidden;
}

.login-visual > img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.visual-mask {
  position: absolute;
  inset: 0;
  background: linear-gradient(160deg, rgba(12, 32, 26, 0.82), rgba(12, 32, 26, 0.55));
}

.visual-content {
  position: absolute;
  left: 12%;
  top: 50%;
  transform: translateY(-50%);
  color: var(--paper);
}

.seal {
  display: grid;
  place-items: center;
  width: 56px;
  height: 56px;
  border: 1px solid var(--gold);
  color: var(--gold-light);
  font-family: var(--serif);
  font-size: 28px;
  margin-bottom: 26px;
}

.visual-content h1 {
  font-size: 44px;
  letter-spacing: 0.14em;
  color: #fffdf8;
}

.visual-content p {
  margin-top: 12px;
  font-size: 14px;
  letter-spacing: 0.14em;
  color: rgba(247, 243, 234, 0.72);
}

.visual-line {
  width: 56px;
  height: 1px;
  background: var(--gold);
  margin: 28px 0;
}

.visual-desc {
  max-width: 360px;
  line-height: 1.9;
  font-size: 13px !important;
}

.back-home {
  position: absolute;
  left: 12%;
  bottom: 40px;
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 12px;
  color: rgba(247, 243, 234, 0.6);
}

.back-home:hover {
  color: var(--gold-light);
}

.login-panel {
  display: grid;
  place-items: center;
  padding: 40px;
}

.panel-inner {
  width: 380px;
  max-width: 100%;
}

.tabs {
  display: flex;
  gap: 26px;
  border-bottom: 1px solid var(--line);
  margin-bottom: 30px;
}

.tabs button {
  border: none;
  background: transparent;
  padding: 0 0 14px;
  font-size: 18px;
  font-family: var(--serif);
  color: var(--ink-3);
  cursor: pointer;
  position: relative;
  letter-spacing: 0.08em;
}

.tabs button.active {
  color: var(--ink);
}

.tabs button.active::after {
  content: '';
  position: absolute;
  left: 0;
  bottom: -1px;
  width: 100%;
  height: 2px;
  background: var(--gold);
}

.submit {
  width: 100%;
  height: 46px;
  letter-spacing: 0.3em;
  margin-top: 6px;
}

.hint {
  margin-top: 16px;
  font-size: 12px;
  color: var(--ink-3);
  text-align: center;
}

.admin-entry {
  display: block;
  margin-top: 28px;
  text-align: center;
  font-size: 12px;
  color: var(--ink-3);
}

.admin-entry:hover {
  color: var(--primary);
}

@media (max-width: 900px) {
  .login-page {
    grid-template-columns: 1fr;
  }
  .login-visual {
    display: none;
  }
  .login-panel {
    min-height: 100vh;
  }
}
</style>
