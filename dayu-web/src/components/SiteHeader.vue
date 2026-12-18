<template>
  <header class="site-header">
    <div class="container header-inner">
      <router-link to="/" class="brand">
        <span class="brand-seal">余</span>
        <span class="brand-text">
          <strong>大余</strong>
          <small>DAYU · 我的家乡</small>
        </span>
      </router-link>

      <nav class="nav">
        <router-link v-for="item in navs" :key="item.path" :to="item.path" class="nav-link"
          :class="{ active: isActive(item.path) }">
          {{ item.label }}
        </router-link>
      </nav>

      <div class="header-actions">
        <template v-if="userState.user">
          <el-dropdown trigger="click">
            <span class="user-chip">
              <img :src="userState.user.avatar || '/images/avatar-owner.svg'" alt="头像" />
              {{ userState.user.nickname || userState.user.username }}
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <router-link v-else to="/login" class="login-link">登录 / 注册</router-link>
        <router-link to="/admin/login" class="admin-link">后台管理</router-link>
      </div>

      <button class="menu-btn" @click="drawerVisible = true">
        <el-icon><Menu /></el-icon>
      </button>
    </div>

    <el-drawer v-model="drawerVisible" direction="rtl" size="64%" :with-header="false" class="mobile-drawer">
      <div class="drawer-body">
        <div class="drawer-brand">
          <span class="brand-seal">余</span>
          <span class="brand-text">
            <strong>大余</strong>
            <small>DAYU · 我的家乡</small>
          </span>
        </div>
        <router-link v-for="item in navs" :key="item.path" :to="item.path" class="drawer-link"
          :class="{ active: isActive(item.path) }" @click="drawerVisible = false">
          {{ item.label }}
        </router-link>
        <router-link to="/admin/login" class="drawer-link" @click="drawerVisible = false">后台管理</router-link>
      </div>
    </el-drawer>
  </header>
</template>

<script setup>
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { userState, logoutUser } from '../store/user'

const route = useRoute()
const router = useRouter()
const drawerVisible = ref(false)

const navs = [
  { label: '首页', path: '/' },
  { label: '家乡概况', path: '/about' },
  { label: '家乡资讯', path: '/news' },
  { label: '寻味大余', path: '/food' },
  { label: '山水大余', path: '/scenic' },
  { label: '人文大余', path: '/culture' },
  { label: '家乡名人', path: '/celebrity' },
  { label: '我的母校', path: '/university' },
  { label: '关于我', path: '/hobby' },
  { label: '留言板', path: '/message' }
]

function isActive(path) {
  if (path === '/') return route.path === '/'
  return route.path.startsWith(path)
}

function handleLogout() {
  logoutUser()
  router.push('/')
}
</script>

<style scoped>
.site-header {
  position: sticky;
  top: 0;
  z-index: 100;
  background: rgba(247, 243, 234, 0.94);
  backdrop-filter: blur(10px);
  border-bottom: 1px solid var(--line);
}

.header-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 76px;
  gap: 20px;
}

.brand {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-shrink: 0;
}

.brand-seal {
  width: 42px;
  height: 42px;
  display: grid;
  place-items: center;
  background: var(--primary);
  color: var(--gold-light);
  font-family: var(--serif);
  font-size: 22px;
  border: 1px solid var(--gold);
  box-shadow: inset 0 0 0 3px rgba(255, 253, 248, 0.12);
}

.brand-text {
  display: flex;
  flex-direction: column;
  line-height: 1.2;
}

.brand-text strong {
  font-family: var(--serif);
  font-size: 21px;
  letter-spacing: 0.18em;
  color: var(--ink);
}

.brand-text small {
  font-size: 10px;
  letter-spacing: 0.22em;
  color: var(--ink-3);
  margin-top: 3px;
}

.nav {
  display: flex;
  align-items: center;
  gap: 22px;
  flex: 1;
  justify-content: center;
}

.nav-link {
  position: relative;
  font-size: 14px;
  color: var(--ink-2);
  letter-spacing: 0.06em;
  padding: 6px 0;
  white-space: nowrap;
  transition: color 0.25s ease;
}

.nav-link::after {
  content: '';
  position: absolute;
  left: 50%;
  bottom: 0;
  width: 0;
  height: 1px;
  background: var(--gold);
  transition: all 0.3s ease;
  transform: translateX(-50%);
}

.nav-link:hover {
  color: var(--primary);
}

.nav-link:hover::after,
.nav-link.active::after {
  width: 100%;
}

.nav-link.active {
  color: var(--primary);
  font-weight: 600;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-shrink: 0;
}

.login-link {
  font-size: 13px;
  color: var(--ink-2);
}

.login-link:hover {
  color: var(--primary);
}

.admin-link {
  font-size: 12px;
  padding: 7px 14px;
  border: 1px solid var(--line);
  color: var(--ink-2);
  transition: all 0.25s ease;
}

.admin-link:hover {
  border-color: var(--gold);
  color: var(--gold);
}

.user-chip {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: var(--ink-2);
  cursor: pointer;
}

.user-chip img {
  width: 30px;
  height: 30px;
  border-radius: 50%;
  object-fit: cover;
}

.menu-btn {
  display: none;
  border: none;
  background: transparent;
  color: var(--ink);
  font-size: 22px;
  cursor: pointer;
}

.drawer-body {
  display: flex;
  flex-direction: column;
  gap: 4px;
  padding: 8px 4px;
}

.drawer-brand {
  display: flex;
  align-items: center;
  gap: 12px;
  padding-bottom: 18px;
  margin-bottom: 10px;
  border-bottom: 1px solid var(--line);
}

.drawer-link {
  padding: 14px 6px;
  font-size: 16px;
  color: var(--ink-2);
  border-bottom: 1px solid rgba(27, 42, 38, 0.06);
}

.drawer-link.active {
  color: var(--primary);
  font-weight: 600;
}

@media (max-width: 1200px) {
  .nav {
    gap: 12px;
  }
  .nav-link {
    font-size: 12.5px;
  }
  .admin-link {
    display: none;
  }
}

@media (max-width: 900px) {
  .nav,
  .header-actions {
    display: none;
  }
  .menu-btn {
    display: block;
  }
}
</style>
