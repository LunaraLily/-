<template>
  <div class="celebrity-page">
    <PageHero title="家乡名人" subtitle="从张九龄到陈毅，他们让大余的名字被历史记住" en="DAYU PEOPLE" image="/images/culture-3.jpg" />

    <section class="section">
      <div class="container">
        <SectionHead en="FAMOUS PEOPLE" sub="人物长廊" title="与大余相遇的名字" desc="有人开凿了古道，有人写下了名篇，有人在这片土地上浴血奋战。他们的故事，是大余最珍贵的人文财富。" />

        <div class="people-grid">
          <article v-for="(person, index) in people" :key="person.id" class="person-card soft-card" v-reveal="{ delay: (index % 2) * 80 }">
            <div class="avatar">
              <img :src="person.avatarUrl" :alt="person.name" />
              <span class="era">{{ person.era }}</span>
            </div>
            <div class="person-body">
              <h3>{{ person.name }}</h3>
              <span class="title">{{ person.title }}</span>
              <p>{{ person.intro }}</p>
              <button class="detail-btn" @click="openPerson(person)">
                生平事迹 <el-icon><ArrowRight /></el-icon>
              </button>
            </div>
          </article>
        </div>
      </div>
    </section>

    <section class="section section--paper legacy">
      <div class="container legacy-inner">
        <div>
          <SectionHead en="THEIR LEGACY" sub="精神传承" title="斯人已去，风骨长存" />
          <p>从唐代开凿梅关古道的名相张九龄，到在梅岭写下《梅岭三章》的陈毅，一代代人在这片土地上留下了足迹。今天，我们重走古道、瞻仰旧址，不只是怀古，更是在寻找继续前行的力量。</p>
        </div>
        <div class="legacy-quote">
          <p>“断头今日意如何？创业艰难百战多。”</p>
          <span>陈毅《梅岭三章》</span>
        </div>
      </div>
    </section>

    <el-dialog v-model="dialogVisible" width="760px">
      <div v-if="current.id" class="dialog-content">
        <div class="dialog-head">
          <img :src="current.avatarUrl" :alt="current.name" />
          <div>
            <span class="dialog-era">{{ current.era }}</span>
            <h2>{{ current.name }}</h2>
            <p class="dialog-title">{{ current.title }}</p>
          </div>
        </div>
        <p class="dialog-intro">{{ current.intro }}</p>
        <div class="rich-text" v-html="current.deeds"></div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import PageHero from '../../components/PageHero.vue'
import SectionHead from '../../components/SectionHead.vue'
import { publicApi } from '../../api'

const people = ref([])
const dialogVisible = ref(false)
const current = ref({})

function openPerson(person) {
  current.value = person
  dialogVisible.value = true
}

onMounted(async () => {
  const res = await publicApi.celebrities()
  people.value = res.data || []
})
</script>

<style scoped>
.people-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
}

.person-card {
  display: flex;
  gap: 26px;
  padding: 26px;
  align-items: flex-start;
}

.avatar {
  position: relative;
  flex-shrink: 0;
}

.avatar img {
  width: 130px;
  height: 160px;
  object-fit: cover;
}

.era {
  position: absolute;
  left: -1px;
  bottom: -1px;
  background: var(--primary);
  color: var(--gold-light);
  font-size: 11px;
  padding: 3px 10px;
  letter-spacing: 0.1em;
}

.person-body h3 {
  font-size: 24px;
  letter-spacing: 0.12em;
}

.title {
  display: block;
  margin: 6px 0 12px;
  font-size: 12px;
  color: var(--gold);
  letter-spacing: 0.08em;
}

.person-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.85;
}

.detail-btn {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  margin-top: 14px;
  border: none;
  background: transparent;
  padding: 0;
  font-size: 12px;
  color: var(--primary);
  letter-spacing: 0.08em;
  cursor: pointer;
  font-family: var(--sans);
}

.detail-btn:hover {
  color: var(--gold);
}

.legacy-inner {
  display: grid;
  grid-template-columns: 1.2fr 1fr;
  gap: 60px;
  align-items: center;
}

.legacy-inner p {
  color: var(--ink-2);
  line-height: 2;
}

.legacy-quote {
  background: var(--ink);
  color: var(--paper);
  padding: 40px 34px;
}

.legacy-quote p {
  font-family: var(--serif);
  font-size: 22px;
  line-height: 1.8;
  color: var(--paper);
  letter-spacing: 0.06em;
}

.legacy-quote span {
  font-size: 12px;
  color: rgba(247, 243, 234, 0.5);
}

.dialog-head {
  display: flex;
  gap: 22px;
  align-items: flex-start;
  margin-bottom: 18px;
}

.dialog-head img {
  width: 110px;
  height: 136px;
  object-fit: cover;
}

.dialog-era {
  font-size: 11px;
  color: var(--gold);
  letter-spacing: 0.16em;
}

.dialog-head h2 {
  font-size: 26px;
  margin: 4px 0;
  letter-spacing: 0.1em;
}

.dialog-title {
  font-size: 12px;
  color: var(--ink-3);
  margin: 0;
}

.dialog-intro {
  font-family: var(--serif);
  color: var(--primary);
  font-size: 15px;
  margin-bottom: 14px;
}

@media (max-width: 1024px) {
  .people-grid,
  .legacy-inner {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .person-card {
    flex-direction: column;
  }
  .avatar img {
    width: 100%;
    height: 200px;
  }
}
</style>
