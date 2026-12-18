import { createRouter, createWebHistory } from 'vue-router'

const FrontLayout = () => import('../layout/FrontLayout.vue')
const AdminLayout = () => import('../layout/AdminLayout.vue')

const routes = [
  {
    path: '/',
    component: FrontLayout,
    children: [
      { path: '', name: 'home', component: () => import('../views/front/Home.vue'), meta: { title: '首页' } },
      { path: 'about', name: 'about', component: () => import('../views/front/About.vue'), meta: { title: '家乡概况' } },
      { path: 'news', name: 'news', component: () => import('../views/front/News.vue'), meta: { title: '家乡资讯' } },
      { path: 'news/:id', name: 'newsDetail', component: () => import('../views/front/NewsDetail.vue'), meta: { title: '资讯详情' } },
      { path: 'food', name: 'food', component: () => import('../views/front/Food.vue'), meta: { title: '寻味大余' } },
      { path: 'scenic', name: 'scenic', component: () => import('../views/front/Scenic.vue'), meta: { title: '山水大余' } },
      { path: 'culture', name: 'culture', component: () => import('../views/front/Culture.vue'), meta: { title: '人文大余' } },
      { path: 'celebrity', name: 'celebrity', component: () => import('../views/front/Celebrity.vue'), meta: { title: '家乡名人' } },
      { path: 'university', name: 'university', component: () => import('../views/front/University.vue'), meta: { title: '我的母校' } },
      { path: 'hobby', name: 'hobby', component: () => import('../views/front/Hobby.vue'), meta: { title: '关于我' } },
      { path: 'message', name: 'message', component: () => import('../views/front/Message.vue'), meta: { title: '留言板' } }
    ]
  },
  { path: '/login', name: 'login', component: () => import('../views/front/Login.vue'), meta: { title: '用户登录' } },
  { path: '/admin/login', name: 'adminLogin', component: () => import('../views/admin/Login.vue'), meta: { title: '后台登录' } },
  {
    path: '/admin',
    component: AdminLayout,
    redirect: '/admin/dashboard',
    children: [
      { path: 'dashboard', name: 'dashboard', component: () => import('../views/admin/Dashboard.vue'), meta: { title: '数据概览' } },
      { path: 'data/:resource', name: 'dataManage', component: () => import('../views/admin/DataManage.vue'), meta: { title: '内容管理' } }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/' }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) return savedPosition
    if (to.hash) return { el: to.hash, top: 90 }
    return { top: 0 }
  }
})

router.beforeEach((to) => {
  document.title = `${to.meta.title ? to.meta.title + ' · ' : ''}大余 · 我的家乡`
  if (to.path.startsWith('/admin') && to.name !== 'adminLogin') {
    const token = localStorage.getItem('dayu_admin_token')
    if (!token) return { name: 'adminLogin', query: { redirect: to.fullPath } }
  }
})

export default router
