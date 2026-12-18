<template>
  <div class="news-page">
    <PageHero title="家乡资讯" subtitle="记录大余的每一次进步与每一份烟火" en="DAYU NEWS" image="/images/news-1.jpg" />

    <section class="section">
      <div class="container">
        <div class="toolbar">
          <div class="cats">
            <button class="cat-btn" :class="{ active: !query.category }" @click="changeCategory('')">全部</button>
            <button v-for="cat in categories" :key="cat" class="cat-btn"
              :class="{ active: query.category === cat }" @click="changeCategory(cat)">
              {{ cat }}
            </button>
          </div>
          <el-input v-model="query.keyword" placeholder="搜索资讯标题" clearable class="search"
            :prefix-icon="Search" @keyup.enter="search" @clear="search" />
        </div>

        <div v-loading="loading" class="news-grid">
          <router-link v-for="(item, index) in list" :key="item.id" :to="`/news/${item.id}`" class="news-card soft-card"
            v-reveal="{ delay: (index % 3) * 80 }">
            <div class="cover card-cover">
              <img :src="item.coverUrl || '/images/news-1.svg'" :alt="item.title" />
              <span class="category">{{ item.category }}</span>
              <span v-if="item.isTop === 1" class="top-flag">置顶</span>
            </div>
            <div class="card-body">
              <div class="meta">
                <span>{{ formatDate(item.publishTime) }}</span>
                <span><el-icon><View /></el-icon> {{ item.views }}</span>
              </div>
              <h3>{{ item.title }}</h3>
              <p>{{ item.summary }}</p>
              <span class="read-more">阅读全文 <el-icon><ArrowRight /></el-icon></span>
            </div>
          </router-link>
        </div>

        <el-empty v-if="!loading && list.length === 0" description="暂无相关资讯" />

        <el-pagination v-if="total > query.size" background layout="prev, pager, next" :total="total"
          :page-size="query.size" :current-page="query.page" @current-change="handlePageChange" />
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import PageHero from '../../components/PageHero.vue'
import { publicApi } from '../../api'

const list = ref([])
const categories = ref([])
const total = ref(0)
const loading = ref(false)

const query = reactive({
  page: 1,
  size: 6,
  category: '',
  keyword: ''
})

function formatDate(value) {
  return value ? value.slice(0, 10) : ''
}

async function loadNews() {
  loading.value = true
  try {
    const res = await publicApi.news(query)
    list.value = res.data.records || []
    total.value = res.data.total || 0
  } finally {
    loading.value = false
  }
}

function changeCategory(category) {
  query.category = category
  query.page = 1
  loadNews()
}

function search() {
  query.page = 1
  loadNews()
}

function handlePageChange(page) {
  query.page = page
  loadNews()
}

onMounted(async () => {
  const catRes = await publicApi.newsCategories()
  categories.value = catRes.data || []
  loadNews()
})
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 24px;
  margin-bottom: 40px;
  flex-wrap: wrap;
}

.cats {
  display: flex;
  gap: 6px;
  flex-wrap: wrap;
}

.cat-btn {
  border: 1px solid transparent;
  background: transparent;
  padding: 8px 18px;
  font-size: 13px;
  color: var(--ink-2);
  cursor: pointer;
  letter-spacing: 0.06em;
  transition: all 0.25s ease;
  font-family: var(--sans);
}

.cat-btn:hover {
  color: var(--primary);
}

.cat-btn.active {
  border-color: var(--primary);
  color: var(--primary);
  background: rgba(31, 95, 79, 0.05);
}

.search {
  width: 260px;
}

.news-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
  min-height: 200px;
}

.news-card {
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.card-cover {
  height: 210px;
  position: relative;
}

.category {
  position: absolute;
  left: 14px;
  top: 14px;
  background: rgba(18, 32, 28, 0.75);
  color: var(--gold-light);
  font-size: 11px;
  padding: 3px 10px;
  letter-spacing: 0.08em;
}

.top-flag {
  position: absolute;
  right: 14px;
  top: 14px;
  background: var(--gold);
  color: #fff;
  font-size: 11px;
  padding: 3px 8px;
}

.card-body {
  padding: 22px 24px 26px;
  display: flex;
  flex-direction: column;
  flex: 1;
}

.meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: var(--ink-3);
}

.meta span {
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.card-body h3 {
  font-size: 18px;
  line-height: 1.6;
  margin: 10px 0 10px;
  transition: color 0.25s ease;
}

.news-card:hover h3 {
  color: var(--primary);
}

.card-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.85;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  flex: 1;
}

.read-more {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  margin-top: 16px;
  font-size: 12px;
  color: var(--gold);
  letter-spacing: 0.08em;
}

@media (max-width: 1024px) {
  .news-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .news-grid {
    grid-template-columns: 1fr;
  }
  .search {
    width: 100%;
  }
}
</style>
