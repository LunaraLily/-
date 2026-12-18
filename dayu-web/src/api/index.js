import axios from 'axios'
import { ElMessage } from 'element-plus'

const service = axios.create({
  baseURL: '/api',
  timeout: 20000
})

service.interceptors.request.use((config) => {
  const url = config.url || ''
  const adminToken = localStorage.getItem('dayu_admin_token')
  const userToken = localStorage.getItem('dayu_user_token')

  const isAdminApi = url.startsWith('/admin') && !url.includes('/admin/login')
  if (adminToken && isAdminApi) {
    config.headers.Authorization = `Bearer ${adminToken}`
  }

  const needUserToken = ['/public/messages', '/auth/user'].some(p => url.startsWith(p))
  if (userToken && needUserToken) {
    config.headers.Authorization = `Bearer ${userToken}`
  }

  return config
})

service.interceptors.response.use(
  (response) => {
    const result = response.data
    if (result.code === 200) {
      return result
    }
    ElMessage.error(result.message || '请求失败')
    return Promise.reject(new Error(result.message || '请求失败'))
  },
  (error) => {
    const status = error.response?.status
    const message = error.response?.data?.message || error.message || '网络异常'
    if (status === 401) {
      localStorage.removeItem('dayu_admin_token')
      localStorage.removeItem('dayu_user_token')
      ElMessage.error(message)
      if (location.pathname.startsWith('/admin') && !location.pathname.includes('/login')) {
        setTimeout(() => {
          location.href = '/admin/login'
        }, 800)
      }
    } else {
      ElMessage.error(message)
    }
    return Promise.reject(error)
  }
)

/* ------------------------------ 前台接口 ------------------------------ */
export const publicApi = {
  home: () => service.get('/public/home'),
  profile: () => service.get('/public/profile'),
  banners: () => service.get('/public/banners'),
  news: (params) => service.get('/public/news', { params }),
  newsDetail: (id) => service.get(`/public/news/${id}`),
  newsCategories: () => service.get('/public/news/categories'),
  foods: (params) => service.get('/public/foods', { params }),
  foodCategories: () => service.get('/public/foods/categories'),
  scenics: () => service.get('/public/scenics'),
  celebrities: () => service.get('/public/celebrities'),
  cultures: () => service.get('/public/cultures'),
  universities: () => service.get('/public/universities'),
  hobbies: () => service.get('/public/hobbies'),
  links: () => service.get('/public/links'),
  config: () => service.get('/public/config'),
  messages: (params) => service.get('/public/messages', { params }),
  createMessage: (data) => service.post('/public/messages', data)
}

/* ------------------------------ 登录注册 ------------------------------ */
export const authApi = {
  adminLogin: (data) => service.post('/admin/login', data),
  adminInfo: () => service.get('/admin/info'),
  adminLogout: () => service.post('/admin/logout'),

  getCaptcha: () => service.get('/auth/captcha'),

  userLogin: (data) => service.post('/auth/login', data),
  userRegister: (data) => service.post('/auth/register', data),

  sendEmailCode: (data) => service.post('/auth/email/code', data),
  emailLogin: (data) => service.post('/auth/login/email', data),
  emailRegister: (data) => service.post('/auth/register/email', data)
}

/* ------------------------------ 后台接口 ------------------------------ */
export const adminApi = {
  overview: () => service.get('/admin/stats/overview'),
  newsCategory: () => service.get('/admin/stats/news-category'),
  newsViews: () => service.get('/admin/stats/news-views'),
  messageTrend: () => service.get('/admin/stats/message-trend'),
  page: (resource, params) => service.get(`/admin/${resource}`, { params }),
  detail: (resource, id) => service.get(`/admin/${resource}/${id}`),
  create: (resource, data) => service.post(`/admin/${resource}`, data),
  update: (resource, id, data) => service.put(`/admin/${resource}/${id}`, data),
  remove: (resource, id) => service.delete(`/admin/${resource}/${id}`),
  removeBatch: (resource, ids) => service.delete(`/admin/${resource}/batch/${ids.join(',')}`),
  upload: (file) => {
    const form = new FormData()
    form.append('file', file)
    return service.post('/admin/upload', form, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  }
}

export default service