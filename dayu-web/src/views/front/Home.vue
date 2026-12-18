<template>
  <div class="home">
    <!-- 首屏轮播 -->
    <section class="hero">
      <el-carousel v-if="banners.length" height="76vh" :interval="6500" arrow="hover" indicator-position="none">
        <el-carousel-item v-for="(banner, index) in banners" :key="banner.id">
          <div class="hero-slide" :style="{ backgroundImage: `url(${banner.imageUrl})` }">
            <div class="hero-mask"></div>
            <div class="container hero-copy">
              <div class="hero-en">DAYU · JIANGXI · CHINA</div>
              <h1>{{ banner.title }}</h1>
              <p>{{ banner.subtitle }}</p>
              <div class="hero-actions">
                <router-link :to="banner.linkUrl || '/about'" class="btn-line">走进大余</router-link>
                <router-link to="/scenic" class="btn-line hero-ghost">山水之旅</router-link>
              </div>
            </div>
            <div class="hero-vertical">世界钨都 · 牡丹亭故乡</div>
            <div class="hero-index">
              {{ String(index + 1).padStart(2, '0') }} / {{ String(banners.length).padStart(2, '0') }}
            </div>
          </div>
        </el-carousel-item>
      </el-carousel>
      <div v-else class="hero-fallback"></div>
    </section>

    <!-- 数据条 -->
    <section class="stats-wrap">
      <div class="container">
        <div class="stats-card">
          <div v-for="item in stats" :key="item.label" class="stat-item">
            <div class="stat-value">{{ item.value }}</div>
            <div class="stat-label">{{ item.label }}</div>
          </div>
        </div>
      </div>
    </section>

    <!-- 家乡概况 -->
    <section class="section">
      <div class="container about-grid">
        <div class="about-image" v-reveal>
          <img :src="profile.coverUrl || '/images/profile-cover.jpg'" alt="大余" />
          <div class="image-frame"></div>
          <div class="image-badge">
            <span>千年古邑</span>
            <strong>南安</strong>
          </div>
        </div>
        <div class="about-text" v-reveal="{ delay: 120 }">
          <SectionHead en="ABOUT DAYU" sub="家乡概况" title="一座写着千年故事的赣南古城" />
          <p class="lead">{{ profile.slogan }}</p>
          <p class="body">{{ stripHtml(profile.history).slice(0, 150) }}…</p>
          <div class="about-tags">
            <span v-for="tag in honors" :key="tag">{{ tag }}</span>
          </div>
          <router-link to="/about" class="btn-line btn-line--dark">了解更多</router-link>
        </div>
      </div>
    </section>

    <!-- 家乡资讯 -->
    <section class="section section--paper">
      <div class="container">
        <div class="section-row">
          <SectionHead en="DAYU NEWS" sub="家乡资讯" title="家乡的新鲜事" desc="记录大余的发展变化，也记录这片土地上的烟火日常。" />
          <router-link to="/news" class="more-link">查看全部 <el-icon><ArrowRight /></el-icon></router-link>
        </div>

        <div v-if="news.length" class="news-grid">
          <router-link :to="`/news/${news[0].id}`" class="news-feature" v-reveal>
            <div class="cover feature-cover">
              <img :src="news[0].coverUrl || '/images/news-1.jpg'" :alt="news[0].title" />
            </div>
            <div class="feature-body">
              <span class="news-cat">{{ news[0].category }}</span>
              <h3>{{ news[0].title }}</h3>
              <p>{{ news[0].summary }}</p>
              <div class="news-meta">
                <span>{{ formatDate(news[0].publishTime) }}</span>
                <span><el-icon><View /></el-icon> {{ news[0].views }}</span>
              </div>
            </div>
          </router-link>

          <div class="news-list">
            <router-link v-for="item in news.slice(1)" :key="item.id" :to="`/news/${item.id}`" class="news-row">
              <div class="row-date">
                <strong>{{ formatDay(item.publishTime) }}</strong>
                <span>{{ formatMonth(item.publishTime) }}</span>
              </div>
              <div class="row-body">
                <h4>{{ item.title }}</h4>
                <p>{{ item.summary }}</p>
              </div>
              <el-icon class="row-arrow"><ArrowRight /></el-icon>
            </router-link>
          </div>
        </div>
      </div>
    </section>

    <!-- 寻味大余 -->
    <section class="section">
      <div class="container">
        <div class="section-row">
          <SectionHead en="DAYU FOOD" sub="寻味大余" title="舌尖上的客家味道" desc="一只南安板鸭、一枚艾米果，都是离家后最想念的味道。" />
          <router-link to="/food" class="more-link">全部美食 <el-icon><ArrowRight /></el-icon></router-link>
        </div>
        <div class="food-grid">
          <router-link v-for="(food, i) in foods" :key="food.id" to="/food" class="food-card soft-card" v-reveal="{ delay: i * 80 }">
            <div class="cover food-cover">
              <img :src="food.coverUrl" :alt="food.name" />
              <span class="food-cat">{{ food.category }}</span>
            </div>
            <div class="food-body">
              <h4>{{ food.name }}</h4>
              <p>{{ food.intro }}</p>
              <div class="food-foot">
                <el-rate :model-value="Number(food.recommendScore)" disabled size="small" />
                <span class="score">{{ food.recommendScore }}</span>
              </div>
            </div>
          </router-link>
        </div>
      </div>
    </section>

    <!-- 山水大余 -->
    <section class="section scenic-section">
      <div class="container">
        <div class="section-row">
          <SectionHead en="DAYU SCENIC" sub="山水大余" title="好山好水好风光" desc="梅关古道横贯赣粤，丫山云海翻涌，章江清水长流。" light />
          <router-link to="/scenic" class="more-link light-link">全部景点 <el-icon><ArrowRight /></el-icon></router-link>
        </div>
        <div class="scenic-grid">
          <router-link v-for="(spot, i) in scenics" :key="spot.id" to="/scenic" class="scenic-card" v-reveal="{ delay: i * 90 }">
            <img :src="spot.coverUrl" :alt="spot.name" />
            <div class="scenic-mask"></div>
            <div class="scenic-info">
              <span class="scenic-level">{{ spot.level }}</span>
              <h3>{{ spot.name }}</h3>
              <p>{{ spot.intro }}</p>
            </div>
          </router-link>
        </div>
      </div>
    </section>

    <!-- 人文大余 -->
    <section class="section">
      <div class="container">
        <div class="section-row">
          <SectionHead en="DAYU CULTURE" sub="人文大余" title="古道 · 戏曲 · 客家" desc="千年文脉在这片土地上延续，塑造了大余人温厚而坚韧的性格。" />
          <router-link to="/culture" class="more-link">走进人文 <el-icon><ArrowRight /></el-icon></router-link>
        </div>
        <div class="culture-grid">
          <router-link v-for="(item, i) in cultures" :key="item.id" to="/culture" class="culture-card soft-card" v-reveal="{ delay: i * 80 }">
            <div class="culture-img">
              <img :src="item.coverUrl" :alt="item.name" />
            </div>
            <div class="culture-body">
              <span class="culture-cat">{{ item.category }}</span>
              <h4>{{ item.name }}</h4>
              <p>{{ item.intro }}</p>
            </div>
          </router-link>
        </div>
      </div>
    </section>

    <!-- 家乡名人 -->
    <section class="section section--paper">
      <div class="container">
        <SectionHead align="center" en="DAYU PEOPLE" sub="家乡名人" title="那些照亮大余的名字" desc="从开凿梅关的张九龄，到写下《梅岭三章》的陈毅，他们的故事让这片土地更有分量。" />
        <div class="celebrity-row">
          <router-link v-for="(person, i) in celebrities" :key="person.id" to="/celebrity" class="celebrity-item" v-reveal="{ delay: i * 70 }">
            <div class="avatar-ring">
              <img :src="person.avatarUrl" :alt="person.name" />
            </div>
            <h4>{{ person.name }}</h4>
            <span>{{ person.era }} · {{ person.title }}</span>
          </router-link>
        </div>
      </div>
    </section>

    <!-- 母校 -->
    <section class="section">
      <div class="container">
        <div class="section-row">
          <SectionHead en="MY SCHOOL" sub="我的母校" title="青春开始的地方" desc="从小学到高中，校园里的钟声、操场和同桌，都是回不去的旧时光。" />
          <router-link to="/university" class="more-link">母校介绍 <el-icon><ArrowRight /></el-icon></router-link>
        </div>
        <div class="school-grid">
          <router-link v-for="school in universities" :key="school.id" to="/university" class="school-card soft-card">
            <div class="school-img">
              <img :src="school.logoUrl" :alt="school.name" />
            </div>
            <div class="school-body">
              <h4>{{ school.name }}</h4>
              <span class="school-meta">{{ school.foundedYear }} · {{ school.type }}</span>
              <p>{{ school.intro }}</p>
            </div>
          </router-link>
        </div>
      </div>
    </section>

    <!-- 关于我 + 兴趣 -->
    <section class="section about-me">
      <div class="container me-grid">
        <div class="me-card">
          <img :src="config.owner_avatar || '/images/avatar-owner.svg'" alt="站长头像" class="me-avatar" />
          <div>
            <span class="me-en">ABOUT ME</span>
            <h3>{{ config.owner_name || '刘丽媛' }}</h3>
            <p class="me-title">{{ config.owner_title }}</p>
            <p class="me-intro">{{ config.owner_intro }}</p>
            <div class="me-actions">
              <router-link to="/hobby" class="btn-line">认识我</router-link>
              <router-link to="/message" class="btn-line btn-line--dark">给我留言</router-link>
            </div>
          </div>
        </div>
        <div class="hobby-list">
          <div class="hobby-head">
            <span>MY HOBBIES</span>
            <h3>兴趣与热爱</h3>
          </div>
          <div class="hobby-tags">
            <div v-for="hobby in hobbies" :key="hobby.id" class="hobby-tag">
              <el-icon><component :is="hobby.icon || 'Star'" /></el-icon>
              <span>{{ hobby.name }}</span>
            </div>
          </div>
          <p class="hobby-note">热爱可抵岁月漫长，愿我们都能在喜欢的事情里闪闪发光。</p>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import SectionHead from '../../components/SectionHead.vue'
import { publicApi } from '../../api'

const banners = ref([])
const profile = ref({})
const news = ref([])
const foods = ref([])
const scenics = ref([])
const cultures = ref([])
const celebrities = ref([])
const universities = ref([])
const hobbies = ref([])
const config = ref({})

const honors = computed(() => {
  const honor = profile.value.honor || ''
  return honor.split(/[、,，]/).filter(Boolean).slice(0, 4)
})

const stats = computed(() => [
  { value: '590', label: '建县年份（隋开皇十年）' },
  { value: profile.value.area || '1368 km²', label: '县域面积' },
  { value: profile.value.population || '31 万', label: '常住人口' },
  { value: '1400+', label: '建县历史（年）' }
])

function stripHtml(html = '') {
  return html.replace(/<[^>]+>/g, '').replace(/\s+/g, ' ').trim()
}

function formatDate(value) {
  if (!value) return ''
  return value.slice(0, 10)
}

function formatDay(value) {
  return value ? value.slice(8, 10) : '--'
}

function formatMonth(value) {
  return value ? value.slice(5, 7) + '月' : ''
}

onMounted(async () => {
  try {
    const res = await publicApi.home()
    const data = res.data
    banners.value = data.banners || []
    profile.value = data.profile || {}
    news.value = data.news || []
    foods.value = data.foods || []
    scenics.value = data.scenics || []
    cultures.value = data.cultures || []
    celebrities.value = data.celebrities || []
    universities.value = data.universities || []
    hobbies.value = data.hobbies || []
    config.value = data.config || {}
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.hero {
  position: relative;
}

.hero-slide {
  position: relative;
  height: 76vh;
  min-height: 520px;
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: center;
}

.hero-mask {
  position: absolute;
  inset: 0;
  background: linear-gradient(90deg, rgba(12, 26, 22, 0.78) 0%, rgba(12, 26, 22, 0.42) 48%, rgba(12, 26, 22, 0.15) 100%);
}

.hero-copy {
  position: relative;
  color: var(--paper);
  padding-bottom: 72px;
}

.hero-en {
  font-family: Georgia, serif;
  font-size: 12px;
  letter-spacing: 0.34em;
  color: var(--gold-light);
  margin-bottom: 22px;
}

.hero-copy h1 {
  font-size: 64px;
  letter-spacing: 0.1em;
  line-height: 1.2;
  color: #fffdf8;
  text-shadow: 0 4px 24px rgba(0, 0, 0, 0.3);
}

.hero-copy p {
  margin-top: 18px;
  font-size: 17px;
  letter-spacing: 0.1em;
  color: rgba(247, 243, 234, 0.85);
}

.hero-actions {
  display: flex;
  gap: 14px;
  margin-top: 38px;
}

.hero-ghost {
  border-color: rgba(247, 243, 234, 0.45);
  color: rgba(247, 243, 234, 0.9);
}

.hero-ghost:hover {
  border-color: var(--paper);
  background: var(--paper);
  color: var(--ink);
}

.hero-vertical {
  position: absolute;
  right: 6%;
  top: 50%;
  transform: translateY(-50%);
  writing-mode: vertical-rl;
  letter-spacing: 0.5em;
  font-family: var(--serif);
  font-size: 13px;
  color: rgba(247, 243, 234, 0.5);
  border-left: 1px solid rgba(247, 243, 234, 0.25);
  padding-left: 14px;
}

.hero-index {
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  bottom: 26px;
  font-family: Georgia, serif;
  font-size: 12px;
  letter-spacing: 0.24em;
  color: rgba(247, 243, 234, 0.6);
}

.hero-fallback {
  height: 60vh;
  background: linear-gradient(135deg, var(--primary-dark), var(--primary));
}

.stats-wrap {
  margin-top: -58px;
  position: relative;
  z-index: 5;
}

.stats-card {
  background: var(--white);
  border: 1px solid var(--line);
  box-shadow: 0 20px 50px rgba(27, 42, 38, 0.1);
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  padding: 30px 10px;
}

.stat-item {
  text-align: center;
  border-right: 1px solid var(--line);
}

.stat-item:last-child {
  border-right: none;
}

.stat-value {
  font-family: var(--serif);
  font-size: 26px;
  color: var(--primary);
  letter-spacing: 0.04em;
}

.stat-label {
  margin-top: 4px;
  font-size: 12px;
  color: var(--ink-3);
  letter-spacing: 0.08em;
}

.about-grid {
  display: grid;
  grid-template-columns: 1fr 1.05fr;
  gap: 70px;
  align-items: center;
}

.about-image {
  position: relative;
}

.about-image img {
  width: 100%;
  height: 460px;
  object-fit: cover;
}

.image-frame {
  position: absolute;
  inset: 18px -18px -18px 18px;
  border: 1px solid var(--gold);
  opacity: 0.55;
  z-index: -1;
}

.image-badge {
  position: absolute;
  right: -24px;
  bottom: 34px;
  background: var(--primary);
  color: var(--gold-light);
  padding: 18px 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  border: 1px solid var(--gold);
}

.image-badge span {
  font-size: 10px;
  letter-spacing: 0.3em;
  opacity: 0.75;
}

.image-badge strong {
  font-family: var(--serif);
  font-size: 24px;
  letter-spacing: 0.2em;
  margin-top: 6px;
}

.about-text .lead {
  font-family: var(--serif);
  font-size: 19px;
  color: var(--primary);
  letter-spacing: 0.06em;
}

.about-text .body {
  color: var(--ink-2);
  line-height: 2;
  font-size: 15px;
}

.about-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin: 26px 0 34px;
}

.about-tags span {
  font-size: 12px;
  padding: 5px 14px;
  border: 1px solid rgba(191, 160, 99, 0.5);
  color: var(--ink-2);
  letter-spacing: 0.06em;
}

.section-row {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  gap: 30px;
}

.more-link {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: var(--ink-3);
  padding-bottom: 6px;
  border-bottom: 1px solid var(--line);
  margin-bottom: 46px;
  white-space: nowrap;
  transition: all 0.25s ease;
}

.more-link:hover {
  color: var(--gold);
  border-color: var(--gold);
}

.light-link {
  color: rgba(247, 243, 234, 0.6);
  border-color: rgba(247, 243, 234, 0.2);
}

.news-grid {
  display: grid;
  grid-template-columns: 1.05fr 1fr;
  gap: 48px;
}

.news-feature {
  background: var(--white);
  border: 1px solid var(--line);
  display: flex;
  flex-direction: column;
  transition: transform 0.35s ease, box-shadow 0.35s ease;
}

.news-feature:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow);
}

.feature-cover {
  height: 300px;
}

.feature-body {
  padding: 26px 28px 30px;
}

.news-cat {
  font-size: 11px;
  letter-spacing: 0.2em;
  color: var(--gold);
}

.feature-body h3 {
  font-size: 22px;
  margin: 10px 0 12px;
  line-height: 1.5;
}

.feature-body p {
  color: var(--ink-3);
  font-size: 14px;
  line-height: 1.9;
}

.news-meta {
  display: flex;
  gap: 20px;
  margin-top: 18px;
  font-size: 12px;
  color: var(--ink-3);
}

.news-meta span {
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.news-list {
  display: flex;
  flex-direction: column;
}

.news-row {
  display: flex;
  align-items: flex-start;
  gap: 20px;
  padding: 20px 10px;
  border-bottom: 1px solid var(--line);
  transition: background 0.25s ease, padding 0.25s ease;
}

.news-row:hover {
  background: rgba(255, 253, 248, 0.7);
  padding-left: 18px;
}

.row-date {
  display: flex;
  flex-direction: column;
  align-items: center;
  min-width: 54px;
  padding-top: 2px;
}

.row-date strong {
  font-family: var(--serif);
  font-size: 26px;
  color: var(--primary);
  line-height: 1;
}

.row-date span {
  font-size: 11px;
  color: var(--ink-3);
  margin-top: 6px;
}

.row-body h4 {
  font-size: 16px;
  margin-bottom: 6px;
  transition: color 0.25s ease;
}

.news-row:hover .row-body h4 {
  color: var(--primary);
}

.row-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.7;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin: 0;
}

.row-arrow {
  color: var(--ink-3);
  margin-top: 8px;
  flex-shrink: 0;
}

.food-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

.food-card {
  overflow: hidden;
}

.food-cover {
  height: 200px;
  position: relative;
}

.food-cat {
  position: absolute;
  left: 12px;
  top: 12px;
  background: rgba(18, 32, 28, 0.72);
  color: var(--gold-light);
  font-size: 11px;
  padding: 3px 10px;
  letter-spacing: 0.1em;
}

.food-body {
  padding: 18px 20px 22px;
}

.food-body h4 {
  font-size: 18px;
  margin-bottom: 8px;
}

.food-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.8;
  height: 46px;
  overflow: hidden;
}

.food-foot {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-top: 12px;
}

.score {
  font-size: 12px;
  color: var(--gold);
}

.scenic-section {
  background: var(--ink);
}

.scenic-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.scenic-card {
  position: relative;
  height: 380px;
  overflow: hidden;
}

.scenic-card:nth-child(even) {
  margin-top: 34px;
}

.scenic-card img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.8s ease;
}

.scenic-card:hover img {
  transform: scale(1.07);
}

.scenic-mask {
  position: absolute;
  inset: 0;
  background: linear-gradient(to top, rgba(10, 22, 18, 0.92) 5%, rgba(10, 22, 18, 0.15) 60%);
}

.scenic-info {
  position: absolute;
  left: 22px;
  right: 22px;
  bottom: 24px;
  color: var(--paper);
}

.scenic-level {
  font-size: 10px;
  letter-spacing: 0.14em;
  color: var(--gold-light);
  border: 1px solid rgba(230, 215, 179, 0.4);
  padding: 2px 8px;
}

.scenic-info h3 {
  font-size: 20px;
  margin: 12px 0 6px;
  letter-spacing: 0.08em;
}

.scenic-info p {
  font-size: 12px;
  color: rgba(247, 243, 234, 0.65);
  line-height: 1.7;
  margin: 0;
}

.culture-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 26px;
}

.culture-card {
  overflow: hidden;
}

.culture-img {
  height: 210px;
  overflow: hidden;
}

.culture-img img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.7s ease;
}

.culture-card:hover .culture-img img {
  transform: scale(1.06);
}

.culture-body {
  padding: 22px 24px 26px;
}

.culture-cat {
  font-size: 11px;
  color: var(--gold);
  letter-spacing: 0.16em;
}

.culture-body h4 {
  font-size: 19px;
  margin: 8px 0 10px;
}

.culture-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.85;
}

.celebrity-row {
  display: flex;
  justify-content: space-between;
  gap: 20px;
  margin-top: 60px;
  flex-wrap: wrap;
}

.celebrity-item {
  text-align: center;
  flex: 1;
  min-width: 120px;
}

.avatar-ring {
  width: 118px;
  height: 118px;
  margin: 0 auto 16px;
  border-radius: 50%;
  padding: 5px;
  border: 1px solid var(--gold);
  transition: transform 0.35s ease;
}

.celebrity-item:hover .avatar-ring {
  transform: translateY(-6px);
}

.avatar-ring img {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  object-fit: cover;
}

.celebrity-item h4 {
  font-size: 17px;
  letter-spacing: 0.1em;
}

.celebrity-item span {
  display: block;
  margin-top: 4px;
  font-size: 11px;
  color: var(--ink-3);
}

.school-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 26px;
}

.school-card {
  overflow: hidden;
}

.school-img {
  height: 180px;
  overflow: hidden;
}

.school-img img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.school-body {
  padding: 20px 22px 24px;
}

.school-body h4 {
  font-size: 18px;
}

.school-meta {
  display: block;
  margin: 6px 0 10px;
  font-size: 11px;
  color: var(--gold);
  letter-spacing: 0.08em;
}

.school-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.8;
  margin: 0;
}

.about-me {
  background: var(--paper-2);
}

.me-grid {
  display: grid;
  grid-template-columns: 1.15fr 1fr;
  gap: 60px;
  align-items: center;
}

.me-card {
  display: flex;
  gap: 28px;
  align-items: flex-start;
  background: var(--white);
  border: 1px solid var(--line);
  padding: 34px;
}

.me-avatar {
  width: 118px;
  height: 148px;
  object-fit: cover;
  flex-shrink: 0;
}

.me-en {
  font-family: Georgia, serif;
  font-size: 11px;
  letter-spacing: 0.26em;
  color: var(--gold);
}

.me-card h3 {
  font-size: 26px;
  margin: 8px 0 4px;
  letter-spacing: 0.1em;
}

.me-title {
  font-size: 12px;
  color: var(--ink-3);
  margin-bottom: 12px;
}

.me-intro {
  font-size: 14px;
  color: var(--ink-2);
  line-height: 1.9;
}

.me-actions {
  display: flex;
  gap: 12px;
  margin-top: 20px;
}

.hobby-head span {
  font-family: Georgia, serif;
  font-size: 11px;
  letter-spacing: 0.26em;
  color: var(--gold);
}

.hobby-head h3 {
  font-size: 26px;
  margin-top: 8px;
}

.hobby-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin: 24px 0;
}

.hobby-tag {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 9px 18px;
  border: 1px solid rgba(31, 95, 79, 0.25);
  background: rgba(255, 253, 248, 0.6);
  font-size: 13px;
  color: var(--ink-2);
  transition: all 0.3s ease;
}

.hobby-tag:hover {
  background: var(--primary);
  color: var(--paper);
  border-color: var(--primary);
}

.hobby-note {
  font-size: 13px;
  color: var(--ink-3);
  font-family: var(--serif);
  letter-spacing: 0.04em;
}

@media (max-width: 1024px) {
  .hero-copy h1 {
    font-size: 44px;
  }
  .hero-vertical {
    display: none;
  }
  .about-grid,
  .news-grid,
  .me-grid {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  .food-grid,
  .scenic-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .culture-grid,
  .school-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .scenic-card:nth-child(even) {
    margin-top: 0;
  }
  .image-badge {
    right: 16px;
  }
}

@media (max-width: 768px) {
  .hero-slide {
    height: 66vh;
    min-height: 440px;
  }
  .hero-copy h1 {
    font-size: 34px;
  }
  .hero-copy p {
    font-size: 14px;
  }
  .stats-card {
    grid-template-columns: repeat(2, 1fr);
    row-gap: 22px;
  }
  .stat-item:nth-child(2) {
    border-right: none;
  }
  .food-grid,
  .scenic-grid,
  .culture-grid,
  .school-grid {
    grid-template-columns: 1fr;
  }
  .about-image img {
    height: 320px;
  }
  .scenic-card {
    height: 300px;
  }
  .section-row {
    flex-direction: column;
    align-items: flex-start;
  }
  .more-link {
    margin-bottom: 24px;
  }
  .celebrity-row {
    gap: 30px;
  }
  .celebrity-item {
    flex: 0 0 30%;
  }
  .avatar-ring {
    width: 90px;
    height: 90px;
  }
  .me-card {
    flex-direction: column;
  }
  .me-avatar {
    width: 90px;
    height: 110px;
  }
}
</style>
