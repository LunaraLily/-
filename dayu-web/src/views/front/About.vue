<template>
  <div class="about-page">
    <PageHero title="家乡概况" subtitle="千年南安古邑 · 世界钨都 · 牡丹亭故乡" en="ABOUT DAYU" :image="profile.coverUrl || '/images/profile-cover.jpg'" />

    <section class="section intro-section">
      <div class="container intro-grid">
        <div class="intro-left" v-reveal>
          <span class="en">DAYU COUNTY · GANZHOU · JIANGXI</span>
          <h1>{{ profile.name || '大余县' }}</h1>
          <p class="slogan">{{ profile.slogan }}</p>
          <div class="facts">
            <div class="fact">
              <span>地理位置</span>
              <strong>{{ profile.location }}</strong>
            </div>
            <div class="fact">
              <span>县域面积</span>
              <strong>{{ profile.area }}</strong>
            </div>
            <div class="fact">
              <span>人口规模</span>
              <strong>{{ profile.population }}</strong>
            </div>
            <div class="fact">
              <span>城市荣誉</span>
              <strong>{{ profile.honor }}</strong>
            </div>
          </div>
        </div>
        <div class="intro-right" v-reveal="{ delay: 120 }">
          <img :src="profile.coverUrl || '/images/profile-cover.jpg'" alt="大余风光" />
          <div class="quote">
            <p>“情不知所起，一往而深。”</p>
            <span>—— 汤显祖《牡丹亭》</span>
          </div>
        </div>
      </div>
    </section>

    <section class="section section--paper detail-section">
      <div class="container detail-grid">
        <aside class="side-nav">
          <h4>目录</h4>
          <a v-for="item in sections" :key="item.id" :href="`#${item.id}`" class="side-link">{{ item.label }}</a>
          <div class="side-deco">DAYU</div>
        </aside>

        <div class="detail-body">
          <article v-for="(item, index) in sections" :id="item.id" :key="item.id" class="detail-block" v-reveal>
            <header>
              <span class="index">{{ String(index + 1).padStart(2, '0') }}</span>
              <div>
                <h2>{{ item.label }}</h2>
                <span class="sub">{{ item.en }}</span>
              </div>
            </header>
            <div class="rich-text" v-html="item.content || '<p>内容整理中，敬请期待。</p>'"></div>
          </article>
        </div>
      </div>
    </section>

    <section class="section culture-strip">
      <div class="container">
        <SectionHead align="center" en="DAYU HONOR" sub="城市名片" title="大余的四张名片" />
        <div class="card-row">
          <div v-for="card in cards" :key="card.title" class="name-card" v-reveal>
            <span class="card-en">{{ card.en }}</span>
            <h3>{{ card.title }}</h3>
            <p>{{ card.desc }}</p>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import PageHero from '../../components/PageHero.vue'
import SectionHead from '../../components/SectionHead.vue'
import { publicApi } from '../../api'

const profile = ref({})

const sections = computed(() => [
  { id: 'history', label: '历史沿革', en: 'HISTORY', content: profile.value.history },
  { id: 'geography', label: '地理环境', en: 'GEOGRAPHY', content: profile.value.geography },
  { id: 'economy', label: '经济发展', en: 'ECONOMY', content: profile.value.economy },
  { id: 'education', label: '教育事业', en: 'EDUCATION', content: profile.value.education },
  { id: 'culture', label: '人文特色', en: 'CULTURE', content: profile.value.cultureIntro }
])

const cards = [
  { en: 'TUNGSTEN CAPITAL', title: '世界钨都', desc: '1907 年西华山发现钨矿，开启中国钨工业先河。' },
  { en: 'PEONY PAVILION', title: '牡丹亭故乡', desc: '汤显祖以古南安府为背景写下不朽名篇《牡丹亭》。' },
  { en: 'HAKKA COUNTY', title: '纯客家县', desc: '客家方言、民居、山歌与美食在这里完整传承。' },
  { en: 'FRAGRANT FLOWER', title: '金边瑞香之乡', desc: '叶镶金边、花香清雅，一花香透千年古城。' }
]

onMounted(async () => {
  const res = await publicApi.profile()
  profile.value = res.data || {}
})
</script>

<style scoped>
.intro-grid {
  display: grid;
  grid-template-columns: 1.15fr 1fr;
  gap: 70px;
  align-items: center;
}

.en {
  font-family: Georgia, serif;
  font-size: 11px;
  letter-spacing: 0.3em;
  color: var(--gold);
}

.intro-left h1 {
  font-size: 54px;
  letter-spacing: 0.14em;
  margin: 14px 0 6px;
}

.slogan {
  font-family: var(--serif);
  font-size: 17px;
  color: var(--primary);
  letter-spacing: 0.08em;
  margin-bottom: 34px;
}

.facts {
  display: grid;
  gap: 18px;
}

.fact {
  display: grid;
  grid-template-columns: 80px 1fr;
  gap: 20px;
  padding-bottom: 16px;
  border-bottom: 1px solid var(--line);
}

.fact span {
  font-size: 12px;
  color: var(--ink-3);
  letter-spacing: 0.12em;
  padding-top: 2px;
}

.fact strong {
  font-weight: 400;
  font-size: 14px;
  color: var(--ink-2);
  line-height: 1.8;
}

.intro-right {
  position: relative;
}

.intro-right img {
  width: 100%;
  height: 470px;
  object-fit: cover;
}

.quote {
  position: absolute;
  left: -32px;
  bottom: 34px;
  background: var(--white);
  border: 1px solid var(--line);
  padding: 20px 26px;
  max-width: 320px;
  box-shadow: var(--shadow);
}

.quote p {
  font-family: var(--serif);
  font-size: 18px;
  color: var(--ink);
  margin-bottom: 6px;
}

.quote span {
  font-size: 11px;
  color: var(--ink-3);
}

.detail-grid {
  display: grid;
  grid-template-columns: 180px 1fr;
  gap: 60px;
  align-items: start;
}

.side-nav {
  position: sticky;
  top: 110px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.side-nav h4 {
  font-size: 12px;
  letter-spacing: 0.3em;
  color: var(--ink-3);
  margin-bottom: 12px;
}

.side-link {
  padding: 10px 0;
  font-size: 14px;
  color: var(--ink-2);
  border-bottom: 1px solid var(--line);
  transition: all 0.25s ease;
}

.side-link:hover {
  color: var(--gold);
  padding-left: 6px;
}

.side-deco {
  margin-top: 30px;
  font-family: Georgia, serif;
  font-size: 40px;
  letter-spacing: 0.12em;
  color: rgba(27, 42, 38, 0.08);
}

.detail-block {
  padding: 10px 0 50px;
  border-bottom: 1px solid var(--line);
  margin-bottom: 46px;
  scroll-margin-top: 110px;
}

.detail-block:last-child {
  border-bottom: none;
  margin-bottom: 0;
}

.detail-block header {
  display: flex;
  align-items: flex-start;
  gap: 20px;
  margin-bottom: 24px;
}

.index {
  font-family: Georgia, serif;
  font-size: 34px;
  color: rgba(191, 160, 99, 0.55);
  line-height: 1;
}

.detail-block h2 {
  font-size: 26px;
  letter-spacing: 0.1em;
}

.sub {
  font-family: Georgia, serif;
  font-size: 11px;
  letter-spacing: 0.24em;
  color: var(--ink-3);
}

.card-row {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
  margin-top: 50px;
}

.name-card {
  background: var(--white);
  border: 1px solid var(--line);
  padding: 30px 24px;
  transition: all 0.35s ease;
}

.name-card:hover {
  border-color: var(--gold);
  transform: translateY(-6px);
  box-shadow: var(--shadow);
}

.card-en {
  font-family: Georgia, serif;
  font-size: 10px;
  letter-spacing: 0.2em;
  color: var(--gold);
}

.name-card h3 {
  font-size: 20px;
  margin: 12px 0 10px;
  letter-spacing: 0.08em;
}

.name-card p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.85;
  margin: 0;
}

@media (max-width: 1024px) {
  .intro-grid {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  .intro-right img {
    height: 340px;
  }
  .quote {
    left: 16px;
  }
  .detail-grid {
    grid-template-columns: 1fr;
  }
  .side-nav {
    position: static;
    flex-direction: row;
    flex-wrap: wrap;
    gap: 16px;
    padding-bottom: 12px;
    border-bottom: 1px solid var(--line);
  }
  .side-nav h4,
  .side-deco {
    display: none;
  }
  .side-link {
    border-bottom: none;
    padding: 4px 0;
  }
  .card-row {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .intro-left h1 {
    font-size: 38px;
  }
  .card-row {
    grid-template-columns: 1fr;
  }
  .fact {
    grid-template-columns: 1fr;
    gap: 4px;
  }
}
</style>
