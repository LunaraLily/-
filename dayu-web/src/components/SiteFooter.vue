<template>
  <footer class="site-footer">
    <div class="container footer-grid">
      <div class="footer-brand">
        <div class="brand-row">
          <span class="brand-seal">余</span>
          <div>
            <strong>{{ config.site_name || '大余 · 我的家乡' }}</strong>
            <small>{{ config.site_subtitle || '世界钨都 · 牡丹亭故乡' }}</small>
          </div>
        </div>
        <p class="intro">{{ config.owner_intro }}</p>
        <p class="meta">
          <span>站长：{{ config.owner_name }}</span>
          <span v-if="config.student_no">学号：{{ config.student_no }}</span>
        </p>
      </div>

      <div class="footer-col">
        <h4>快速导航</h4>
        <div class="link-grid">
          <router-link v-for="item in navs" :key="item.path" :to="item.path">{{ item.label }}</router-link>
        </div>
      </div>

      <div class="footer-col">
        <h4>友情链接</h4>
        <div class="link-grid">
          <a v-for="link in links" :key="link.id" :href="link.url" target="_blank" rel="noopener">{{ link.name }}</a>
        </div>
        <p class="contact" v-if="config.email">联系邮箱：{{ config.email }}</p>
      </div>
    </div>

    <div class="footer-bottom">
      <div class="container bottom-inner">
        <span>© {{ year }} {{ config.site_name || '大余 · 我的家乡' }} · {{ config.icp }}</span>
        <span class="built">Vue3 + Element Plus + Spring Boot + MySQL 课程实践作品</span>
      </div>
    </div>
  </footer>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { publicApi } from '../api'

const config = ref({})
const links = ref([])

const navs = [
  { label: '家乡概况', path: '/about' },
  { label: '家乡资讯', path: '/news' },
  { label: '寻味大余', path: '/food' },
  { label: '山水大余', path: '/scenic' },
  { label: '人文大余', path: '/culture' },
  { label: '家乡名人', path: '/celebrity' },
  { label: '我的母校', path: '/university' },
  { label: '留言板', path: '/message' },
  { label: '后台管理', path: '/admin/login' }
]

const year = new Date().getFullYear()

onMounted(async () => {
  try {
    const [configRes, linkRes] = await Promise.all([publicApi.config(), publicApi.links()])
    config.value = configRes.data || {}
    links.value = linkRes.data || []
  } catch (e) {
    /* 首页已加载配置时忽略 */
  }
})
</script>

<style scoped>
.site-footer {
  background: var(--ink);
  color: rgba(247, 243, 234, 0.72);
  padding-top: 64px;
}

.footer-grid {
  display: grid;
  grid-template-columns: 1.4fr 1fr 1fr;
  gap: 56px;
  padding-bottom: 48px;
}

.brand-row {
  display: flex;
  align-items: center;
  gap: 14px;
  margin-bottom: 18px;
}

.brand-seal {
  width: 44px;
  height: 44px;
  display: grid;
  place-items: center;
  border: 1px solid var(--gold);
  color: var(--gold-light);
  font-family: var(--serif);
  font-size: 22px;
}

.brand-row strong {
  display: block;
  font-family: var(--serif);
  font-size: 20px;
  color: var(--paper);
  letter-spacing: 0.1em;
}

.brand-row small {
  font-size: 11px;
  letter-spacing: 0.16em;
  color: rgba(247, 243, 234, 0.5);
}

.intro {
  font-size: 13px;
  line-height: 1.9;
  max-width: 380px;
  color: rgba(247, 243, 234, 0.62);
}

.meta {
  display: flex;
  gap: 20px;
  font-size: 12px;
  color: rgba(247, 243, 234, 0.45);
}

.footer-col h4 {
  font-size: 15px;
  color: var(--gold-light);
  letter-spacing: 0.14em;
  margin-bottom: 20px;
}

.link-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 10px 20px;
}

.link-grid a {
  font-size: 13px;
  color: rgba(247, 243, 234, 0.65);
  transition: color 0.25s ease;
}

.link-grid a:hover {
  color: var(--gold-light);
}

.contact {
  margin-top: 20px;
  font-size: 12px;
  color: rgba(247, 243, 234, 0.45);
}

.footer-bottom {
  border-top: 1px solid rgba(247, 243, 234, 0.1);
  padding: 18px 0;
}

.bottom-inner {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  font-size: 12px;
  color: rgba(247, 243, 234, 0.4);
  flex-wrap: wrap;
}

.built {
  letter-spacing: 0.04em;
}

@media (max-width: 900px) {
  .footer-grid {
    grid-template-columns: 1fr;
    gap: 36px;
  }
}
</style>
