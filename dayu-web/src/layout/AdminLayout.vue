<template>
  <div class="admin-layout">
    <aside class="sidebar" :class="{ collapsed }">
      <div class="brand">
        <span class="brand-seal">余</span>
        <div v-show="!collapsed" class="brand-text">
          <strong>大余后台</strong>
          <small>CONTENT MANAGEMENT</small>
        </div>
      </div>

      <el-scrollbar class="menu-scroll">
        <div class="menu">
          <router-link to="/admin/dashboard" class="menu-item" :class="{ active: route.path === '/admin/dashboard' }">
            <el-icon><DataLine /></el-icon>
            <span v-show="!collapsed">数据概览</span>
          </router-link>

          <div v-for="group in menuGroups" :key="group.title" class="menu-group">
            <div v-show="!collapsed" class="group-title">{{ group.title }}</div>
            <router-link v-for="key in group.items" :key="key" :to="`/admin/data/${key}`" class="menu-item"
              :class="{ active: route.path === `/admin/data/${key}` }">
              <el-icon><component :is="icons[key]" /></el-icon>
              <span v-show="!collapsed">{{ resources[key].title }}</span>
            </router-link>
          </div>
        </div>
      </el-scrollbar>

      <div class="sidebar-foot">
        <router-link to="/" class="foot-link">
          <el-icon><HomeFilled /></el-icon>
          <span v-show="!collapsed">返回网站首页</span>
        </router-link>
      </div>
    </aside>

    <div class="main">
      <header class="topbar">
        <div class="topbar-left">
          <button class="collapse-btn" @click="collapsed = !collapsed">
            <el-icon><Fold v-if="!collapsed" /><Expand v-else /></el-icon>
          </button>
          <div class="page-title">
            <h2>{{ pageTitle }}</h2>
            <span>{{ pageDesc }}</span>
          </div>
        </div>

        <div class="topbar-right">
          <el-dropdown trigger="click" @command="handleCommand">
            <span class="admin-chip">
              <img :src="adminInfo.avatar || '/images/avatar-owner.svg'" alt="管理员头像" />
              <span>{{ adminInfo.nickname || adminInfo.username || '管理员' }}</span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="home">访问前台网站</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>

      <main class="content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { resources, menuGroups } from '../admin/resources'

const route = useRoute()
const router = useRouter()
const collapsed = ref(false)

const adminInfo = JSON.parse(localStorage.getItem('dayu_admin_info') || '{}')

const icons = {
  banners: 'Picture',
  news: 'Document',
  foods: 'Food',
  scenics: 'Place',
  celebrities: 'User',
  cultures: 'Reading',
  universities: 'School',
  hobbies: 'Star',
  messages: 'ChatDotRound',
  profile: 'Location',
  configs: 'Setting',
  links: 'Link',
  users: 'UserFilled',
  admins: 'Lock'
}

const pageTitle = computed(() => {
  if (route.path === '/admin/dashboard') return '数据概览'
  const key = route.params.resource
  return resources[key]?.title || '内容管理'
})

const pageDesc = computed(() => {
  if (route.path === '/admin/dashboard') return '一屏掌握网站内容与访问数据'
  return resources[route.params.resource]?.desc || ''
})

function handleCommand(command) {
  if (command === 'home') {
    window.open('/', '_blank')
    return
  }
  localStorage.removeItem('dayu_admin_token')
  localStorage.removeItem('dayu_admin_info')
  ElMessage.success('已退出登录')
  router.push('/admin/login')
}
</script>

<style scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
  background: #f2f4f1;
}

.sidebar {
  width: 226px;
  background: #16241f;
  color: rgba(247, 243, 234, 0.72);
  display: flex;
  flex-direction: column;
  transition: width 0.25s ease;
  flex-shrink: 0;
}

.sidebar.collapsed {
  width: 68px;
}

.brand {
  display: flex;
  align-items: center;
  gap: 10px;
  height: 66px;
  padding: 0 16px;
  border-bottom: 1px solid rgba(247, 243, 234, 0.08);
  overflow: hidden;
}

.brand-seal {
  width: 36px;
  height: 36px;
  flex-shrink: 0;
  display: grid;
  place-items: center;
  background: var(--primary);
  border: 1px solid var(--gold);
  color: var(--gold-light);
  font-family: var(--serif);
  font-size: 19px;
}

.brand-text strong {
  display: block;
  font-family: var(--serif);
  font-size: 16px;
  color: var(--paper);
  letter-spacing: 0.1em;
  white-space: nowrap;
}

.brand-text small {
  font-size: 9px;
  letter-spacing: 0.14em;
  color: rgba(247, 243, 234, 0.4);
  white-space: nowrap;
}

.menu-scroll {
  flex: 1;
}

.menu {
  padding: 16px 10px;
}

.menu-group {
  margin-top: 18px;
}

.group-title {
  font-size: 11px;
  letter-spacing: 0.18em;
  color: rgba(247, 243, 234, 0.35);
  padding: 0 12px 8px;
}

.menu-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 11px 12px;
  font-size: 13.5px;
  color: rgba(247, 243, 234, 0.68);
  border-radius: 2px;
  margin-bottom: 2px;
  white-space: nowrap;
  transition: all 0.2s ease;
}

.menu-item:hover {
  background: rgba(247, 243, 234, 0.06);
  color: var(--paper);
}

.menu-item.active {
  background: linear-gradient(90deg, rgba(31, 95, 79, 0.9), rgba(31, 95, 79, 0.35));
  color: #fff;
  box-shadow: inset 2px 0 0 var(--gold);
}

.sidebar-foot {
  border-top: 1px solid rgba(247, 243, 234, 0.08);
  padding: 12px 10px;
}

.foot-link {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 12px;
  font-size: 12.5px;
  color: rgba(247, 243, 234, 0.55);
  white-space: nowrap;
}

.foot-link:hover {
  color: var(--gold-light);
}

.main {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.topbar {
  height: 66px;
  background: #fff;
  border-bottom: 1px solid var(--line);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 26px;
  gap: 20px;
}

.topbar-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.collapse-btn {
  border: 1px solid var(--line);
  background: transparent;
  width: 32px;
  height: 32px;
  display: grid;
  place-items: center;
  cursor: pointer;
  color: var(--ink-2);
}

.page-title h2 {
  font-size: 18px;
  letter-spacing: 0.06em;
}

.page-title span {
  font-size: 11.5px;
  color: var(--ink-3);
}

.admin-chip {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: var(--ink-2);
  cursor: pointer;
}

.admin-chip img {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
}

.content {
  flex: 1;
  padding: 24px 26px 40px;
  overflow: auto;
}

@media (max-width: 900px) {
  .sidebar {
    position: fixed;
    z-index: 200;
    height: 100vh;
  }
  .sidebar.collapsed {
    width: 0;
    overflow: hidden;
  }
  .main {
    margin-left: 0;
  }
}
</style>
