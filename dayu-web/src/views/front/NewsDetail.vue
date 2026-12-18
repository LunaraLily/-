<template>
  <div class="detail-page" v-loading="loading">
    <template v-if="article.id">
      <section class="article-hero" :style="{ backgroundImage: `url(${article.coverUrl || '/images/news-1.jpg'})` }">
        <div class="mask"></div>
        <div class="container hero-inner">
          <div class="breadcrumb">
            <router-link to="/">首页</router-link>
            <span>/</span>
            <router-link to="/news">家乡资讯</router-link>
            <span>/</span>
            <span>正文</span>
          </div>
          <span class="category">{{ article.category }}</span>
          <h1>{{ article.title }}</h1>
          <div class="meta">
            <span>{{ article.author }}</span>
            <span>{{ article.source }}</span>
            <span>{{ article.publishTime }}</span>
            <span><el-icon><View /></el-icon> {{ article.views }}</span>
          </div>
        </div>
      </section>

      <section class="section">
        <div class="container article-layout">
          <article class="article-body">
            <p class="summary">{{ article.summary }}</p>
            <div class="rich-text" v-html="article.content"></div>
            <div class="article-footer">
              <router-link to="/news" class="btn-line btn-line--dark">← 返回资讯列表</router-link>
              <span class="share-note">本文为个人网站课程实践整理内容，仅供学习交流。</span>
            </div>
          </article>

          <aside class="aside">
            <div class="aside-card">
              <h4>更多资讯</h4>
              <router-link v-for="item in related" :key="item.id" :to="`/news/${item.id}`" class="aside-item">
                <span class="aside-title">{{ item.title }}</span>
                <span class="aside-date">{{ (item.publishTime || '').slice(0, 10) }}</span>
              </router-link>
            </div>
            <div class="aside-quote">
              <p>“情不知所起，一往而深。”</p>
              <span>汤显祖《牡丹亭》</span>
            </div>
          </aside>
        </div>
      </section>
    </template>

    <el-empty v-else-if="!loading" description="文章不存在或已下架">
      <router-link to="/news" class="btn-line btn-line--dark">返回资讯列表</router-link>
    </el-empty>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { publicApi } from '../../api'

const route = useRoute()
const article = ref({})
const related = ref([])
const loading = ref(false)

async function loadArticle(id) {
  loading.value = true
  try {
    const res = await publicApi.newsDetail(id)
    article.value = res.data
    const listRes = await publicApi.news({ page: 1, size: 5 })
    related.value = (listRes.data.records || []).filter((item) => item.id !== Number(id)).slice(0, 4)
  } catch (e) {
    article.value = {}
  } finally {
    loading.value = false
  }
}

watch(() => route.params.id, (id) => {
  if (id) loadArticle(id)
}, { immediate: true })
</script>

<style scoped>
.detail-page {
  min-height: 60vh;
}

.article-hero {
  position: relative;
  min-height: 420px;
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: flex-end;
  padding-bottom: 48px;
}

.mask {
  position: absolute;
  inset: 0;
  background: linear-gradient(to top, rgba(12, 24, 20, 0.92), rgba(12, 24, 20, 0.35) 70%, rgba(12, 24, 20, 0.5));
}

.hero-inner {
  position: relative;
  color: var(--paper);
}

.breadcrumb {
  display: flex;
  gap: 8px;
  font-size: 12px;
  color: rgba(247, 243, 234, 0.55);
  margin-bottom: 20px;
}

.breadcrumb a:hover {
  color: var(--gold-light);
}

.category {
  display: inline-block;
  font-size: 11px;
  letter-spacing: 0.14em;
  color: var(--gold-light);
  border: 1px solid rgba(230, 215, 179, 0.45);
  padding: 3px 10px;
  margin-bottom: 14px;
}

h1 {
  font-size: 38px;
  line-height: 1.4;
  max-width: 860px;
  color: #fffdf8;
  letter-spacing: 0.03em;
}

.meta {
  display: flex;
  gap: 22px;
  flex-wrap: wrap;
  margin-top: 18px;
  font-size: 12px;
  color: rgba(247, 243, 234, 0.66);
}

.meta span {
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.article-layout {
  display: grid;
  grid-template-columns: 1fr 300px;
  gap: 60px;
  align-items: start;
}

.summary {
  font-family: var(--serif);
  font-size: 17px;
  color: var(--primary);
  line-height: 1.9;
  padding: 18px 22px;
  background: rgba(31, 95, 79, 0.06);
  border-left: 3px solid var(--gold);
  margin-bottom: 30px;
}

.article-footer {
  margin-top: 50px;
  padding-top: 26px;
  border-top: 1px solid var(--line);
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
}

.share-note {
  font-size: 12px;
  color: var(--ink-3);
}

.aside-card {
  background: var(--white);
  border: 1px solid var(--line);
  padding: 24px;
}

.aside-card h4 {
  font-size: 16px;
  letter-spacing: 0.1em;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--line);
  margin-bottom: 8px;
}

.aside-item {
  display: flex;
  flex-direction: column;
  gap: 4px;
  padding: 12px 0;
  border-bottom: 1px dashed var(--line);
}

.aside-item:last-child {
  border-bottom: none;
}

.aside-title {
  font-size: 13px;
  color: var(--ink-2);
  line-height: 1.6;
}

.aside-item:hover .aside-title {
  color: var(--primary);
}

.aside-date {
  font-size: 11px;
  color: var(--ink-3);
}

.aside-quote {
  margin-top: 26px;
  padding: 26px 22px;
  background: var(--ink);
  color: var(--paper);
}

.aside-quote p {
  font-family: var(--serif);
  font-size: 16px;
  letter-spacing: 0.06em;
}

.aside-quote span {
  font-size: 11px;
  color: rgba(247, 243, 234, 0.5);
}

@media (max-width: 1024px) {
  .article-layout {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  h1 {
    font-size: 28px;
  }
  .article-hero {
    min-height: 340px;
  }
}
</style>
