<template>
  <div class="university-page">
    <PageHero title="我的母校" subtitle="青春开始的地方，梦想出发的站台" en="MY SCHOOL" image="/images/news-6.jpg" />

    <section class="section">
      <div class="container">
        <SectionHead en="MY SCHOOLS" sub="求学足迹" title="从这里，走向更远的地方" desc="母校是每个人心里最柔软的地方。那些年走过的走廊、跑过的操场，都还在记忆里发着光。" />

        <div class="school-list">
          <article v-for="(school, index) in schools" :key="school.id" class="school-card" v-reveal="{ delay: index * 70 }">
            <div class="school-media">
              <img :src="school.logoUrl" :alt="school.name" />
              <div class="school-badge">{{ String(index + 1).padStart(2, '0') }}</div>
            </div>
            <div class="school-body">
              <span class="school-type">{{ school.type }}</span>
              <h3>{{ school.name }}</h3>
              <div class="school-meta">
                <span>创办时间：{{ school.foundedYear }}</span>
                <span>地址：{{ school.address }}</span>
              </div>
              <p class="motto">校训：{{ school.motto }}</p>
              <p class="intro">{{ school.intro }}</p>
              <div class="rich-text" v-html="school.description"></div>
              <a v-if="school.website" :href="school.website" target="_blank" rel="noopener" class="btn-line btn-line--dark link-btn">
                访问学校网站
              </a>
            </div>
          </article>
        </div>
      </div>
    </section>

    <section class="memory-section">
      <div class="container memory-inner">
        <div class="memory-text">
          <span class="en">SCHOOL MEMORY</span>
          <h3>致那段再也回不去的校园时光</h3>
          <p>铃声响起时冲向食堂的人群、晚自习窗外的一轮月亮、黑板上还没擦掉的公式，还有一起笑过闹过的同学。多年以后再回头看，才明白那些平凡的日子，原来闪闪发光。</p>
        </div>
        <div class="memory-img">
          <img src="/images/univ-2.svg" alt="校园记忆" />
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import PageHero from '../../components/PageHero.vue'
import SectionHead from '../../components/SectionHead.vue'
import { publicApi } from '../../api'

const schools = ref([])

onMounted(async () => {
  const res = await publicApi.universities()
  schools.value = res.data || []
})
</script>

<style scoped>
.school-list {
  display: flex;
  flex-direction: column;
  gap: 44px;
}

.school-card {
  display: grid;
  grid-template-columns: 320px 1fr;
  gap: 40px;
  background: var(--white);
  border: 1px solid var(--line);
  padding: 28px;
  transition: box-shadow 0.35s ease;
}

.school-card:hover {
  box-shadow: var(--shadow);
}

.school-media {
  position: relative;
  height: 300px;
}

.school-media img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.school-badge {
  position: absolute;
  right: -1px;
  top: -1px;
  background: var(--gold);
  color: #fff;
  font-family: Georgia, serif;
  font-size: 14px;
  padding: 4px 10px;
}

.school-type {
  font-size: 11px;
  color: var(--gold);
  letter-spacing: 0.14em;
}

.school-body h3 {
  font-size: 28px;
  margin: 8px 0 12px;
  letter-spacing: 0.1em;
}

.school-meta {
  display: flex;
  gap: 24px;
  flex-wrap: wrap;
  font-size: 12px;
  color: var(--ink-3);
}

.motto {
  font-family: var(--serif);
  font-size: 16px;
  color: var(--primary);
  letter-spacing: 0.12em;
  margin: 14px 0 8px;
}

.intro {
  font-size: 14px;
  color: var(--ink-2);
  line-height: 1.9;
}

.rich-text {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.9;
  max-height: 132px;
  overflow: hidden;
}

.link-btn {
  margin-top: 10px;
  font-size: 12px;
  padding: 8px 20px;
}

.memory-section {
  background: var(--paper-2);
  padding: 80px 0;
}

.memory-inner {
  display: grid;
  grid-template-columns: 1.1fr 1fr;
  gap: 60px;
  align-items: center;
}

.en {
  font-family: Georgia, serif;
  font-size: 11px;
  letter-spacing: 0.28em;
  color: var(--gold);
}

.memory-text h3 {
  font-size: 30px;
  margin: 12px 0 18px;
  letter-spacing: 0.06em;
}

.memory-text p {
  color: var(--ink-2);
  line-height: 2;
}

.memory-img img {
  width: 100%;
  height: 300px;
  object-fit: cover;
}

@media (max-width: 1024px) {
  .school-card,
  .memory-inner {
    grid-template-columns: 1fr;
  }
  .school-media {
    height: 220px;
  }
}
</style>
