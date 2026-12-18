<template>
  <div class="culture-page">
    <PageHero title="人文大余" subtitle="古道文化、牡丹亭、客家风情与钨都记忆" en="DAYU CULTURE" image="/images/culture-2.jpg" />

    <section class="section">
      <div class="container">
        <SectionHead en="CULTURAL HERITAGE" sub="人文脉络" title="一座城的文化底色" desc="中原文化与岭南文化在此交汇，孕育出大余独特的人文气质。" />

        <div class="culture-grid">
          <article v-for="(item, index) in cultures" :key="item.id" class="culture-card soft-card" v-reveal="{ delay: (index % 3) * 80 }">
            <div class="cover card-img">
              <img :src="item.coverUrl" :alt="item.name" />
              <span class="cat">{{ item.category }}</span>
            </div>
            <div class="card-body">
              <h3>{{ item.name }}</h3>
              <p>{{ item.intro }}</p>
              <button class="read-btn" @click="openCulture(item)">
                阅读全文 <el-icon><ArrowRight /></el-icon>
              </button>
            </div>
          </article>
        </div>
      </div>
    </section>

    <section class="section quote-section">
      <div class="container quote-inner">
        <span class="quote-mark">“</span>
        <p>原来姹紫嫣红开遍，似这般都付与断井颓垣。</p>
        <span class="from">汤显祖《牡丹亭 · 惊梦》</span>
      </div>
    </section>

    <el-dialog v-model="dialogVisible" width="820px">
      <div v-if="current.id" class="dialog-content">
        <img :src="current.coverUrl" :alt="current.name" class="dialog-img" />
        <span class="dialog-cat">{{ current.category }}</span>
        <h2>{{ current.name }}</h2>
        <p class="dialog-intro">{{ current.intro }}</p>
        <div class="rich-text" v-html="current.content"></div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import PageHero from '../../components/PageHero.vue'
import SectionHead from '../../components/SectionHead.vue'
import { publicApi } from '../../api'

const cultures = ref([])
const dialogVisible = ref(false)
const current = ref({})

function openCulture(item) {
  current.value = item
  dialogVisible.value = true
}

onMounted(async () => {
  const res = await publicApi.cultures()
  cultures.value = res.data || []
})
</script>

<style scoped>
.culture-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

.culture-card {
  overflow: hidden;
}

.card-img {
  height: 220px;
  position: relative;
}

.cat {
  position: absolute;
  left: 14px;
  top: 14px;
  background: rgba(18, 32, 28, 0.75);
  color: var(--gold-light);
  font-size: 11px;
  padding: 3px 10px;
  letter-spacing: 0.1em;
}

.card-body {
  padding: 24px 26px 28px;
}

.card-body h3 {
  font-size: 20px;
  letter-spacing: 0.08em;
  margin-bottom: 10px;
}

.card-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.85;
  min-height: 48px;
}

.read-btn {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  margin-top: 16px;
  border: none;
  background: transparent;
  padding: 0;
  font-size: 12px;
  color: var(--gold);
  letter-spacing: 0.08em;
  cursor: pointer;
  font-family: var(--sans);
}

.read-btn:hover {
  color: var(--primary);
}

.quote-section {
  background: var(--ink);
  padding: 80px 0;
}

.quote-inner {
  text-align: center;
  color: var(--paper);
}

.quote-mark {
  font-family: Georgia, serif;
  font-size: 80px;
  color: var(--gold);
  line-height: 0.6;
}

.quote-inner p {
  font-family: var(--serif);
  font-size: 26px;
  letter-spacing: 0.1em;
  margin: 20px 0 16px;
}

.from {
  font-size: 12px;
  color: rgba(247, 243, 234, 0.5);
  letter-spacing: 0.14em;
}

.dialog-img {
  width: 100%;
  height: 260px;
  object-fit: cover;
  margin-bottom: 20px;
}

.dialog-cat {
  font-size: 11px;
  color: var(--gold);
  letter-spacing: 0.16em;
}

.dialog-content h2 {
  font-size: 26px;
  margin: 6px 0 12px;
  letter-spacing: 0.08em;
}

.dialog-intro {
  font-family: var(--serif);
  color: var(--primary);
  font-size: 15px;
  margin-bottom: 18px;
}

@media (max-width: 1024px) {
  .culture-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .quote-inner p {
    font-size: 20px;
  }
}

@media (max-width: 768px) {
  .culture-grid {
    grid-template-columns: 1fr;
  }
}
</style>
