<template>
  <div class="hobby-page">
    <PageHero title="关于我" subtitle="热爱家乡，也热爱代码与生活" en="ABOUT ME" image="/images/hobby-4.jpg" />

    <section class="section">
      <div class="container me-section">
        <div class="me-photo" v-reveal>
          <img :src="config.owner_avatar || '/images/avatar-owner.svg'" alt="站长" />
          <div class="photo-frame"></div>
        </div>
        <div class="me-info" v-reveal="{ delay: 120 }">
          <span class="en">HELLO, I AM</span>
          <h1>{{ config.owner_name || '刘丽媛' }}</h1>
          <p class="me-title">{{ config.owner_title }}</p>
          <p class="me-intro">{{ config.owner_intro }}</p>
          <div class="info-grid">
            <div><span>学号</span><strong>{{ config.student_no }}</strong></div>
            <div><span>邮箱</span><strong>{{ config.email }}</strong></div>
            <div><span>家乡</span><strong>江西省赣州市大余县</strong></div>
            <div><span>专业方向</span><strong>Web 前端 / 全栈开发</strong></div>
          </div>
          <div class="skills">
            <span class="skills-label">正在学习的技能</span>
            <div class="skill-tags">
              <span>Vue 3</span>
              <span>Element Plus</span>
              <span>Axios</span>
              <span>Spring Boot</span>
              <span>MyBatis-Plus</span>
              <span>MySQL</span>
            </div>
          </div>
        </div>
      </div>
    </section>

    <section class="section section--paper">
      <div class="container">
        <SectionHead en="MY HOBBIES" sub="兴趣与热爱" title="让生活发光的那些事" desc="热爱可抵岁月漫长。运动、摄影、阅读和代码，构成了我生活的全部底色。" />

        <div class="hobby-grid">
          <article v-for="(hobby, index) in hobbies" :key="hobby.id" class="hobby-card soft-card" v-reveal="{ delay: (index % 3) * 70 }">
            <div class="cover hobby-img">
              <img :src="hobby.coverUrl" :alt="hobby.name" />
              <span class="hobby-cat">{{ hobby.category }}</span>
            </div>
            <div class="hobby-body">
              <div class="hobby-head">
                <el-icon class="hobby-icon"><component :is="hobby.icon || 'Star'" /></el-icon>
                <h3>{{ hobby.name }}</h3>
              </div>
              <p>{{ hobby.description }}</p>
            </div>
          </article>
        </div>
      </div>
    </section>

    <section class="section note-section">
      <div class="container note-inner">
        <div class="note-quote">
          <p>“把喜欢的事做到极致，本身就是一种浪漫。”</p>
          <span>—— 写给自己</span>
        </div>
        <div class="note-text">
          <h3>关于这个网站</h3>
          <p>这个个人网站是我《Web 技术开发》课程的期末作品。从数据库设计到前端页面，从后台管理到接口联调，都由我一个人完成。</p>
          <p>我希望它不只是一个作业，而是一扇窗——让更多人看见我的家乡，江西赣州大余。</p>
          <router-link to="/message" class="btn-line btn-line--dark">给我留言</router-link>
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

const hobbies = ref([])
const config = ref({})

onMounted(async () => {
  const [hobbyRes, configRes] = await Promise.all([publicApi.hobbies(), publicApi.config()])
  hobbies.value = hobbyRes.data || []
  config.value = configRes.data || {}
})
</script>

<style scoped>
.me-section {
  display: grid;
  grid-template-columns: 320px 1fr;
  gap: 70px;
  align-items: center;
}

.me-photo {
  position: relative;
}

.me-photo img {
  width: 100%;
  height: 420px;
  object-fit: cover;
}

.photo-frame {
  position: absolute;
  inset: 16px -16px -16px 16px;
  border: 1px solid var(--gold);
  opacity: 0.5;
  z-index: -1;
}

.en {
  font-family: Georgia, serif;
  font-size: 11px;
  letter-spacing: 0.3em;
  color: var(--gold);
}

.me-info h1 {
  font-size: 46px;
  letter-spacing: 0.14em;
  margin: 10px 0 4px;
}

.me-title {
  font-size: 13px;
  color: var(--ink-3);
  letter-spacing: 0.1em;
  margin-bottom: 18px;
}

.me-intro {
  font-size: 15px;
  color: var(--ink-2);
  line-height: 2;
  font-family: var(--serif);
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px 30px;
  margin: 26px 0;
  padding: 22px 0;
  border-top: 1px solid var(--line);
  border-bottom: 1px solid var(--line);
}

.info-grid span {
  display: block;
  font-size: 11px;
  color: var(--ink-3);
  letter-spacing: 0.12em;
  margin-bottom: 2px;
}

.info-grid strong {
  font-weight: 400;
  font-size: 14px;
  color: var(--ink);
}

.skills-label {
  font-size: 12px;
  color: var(--ink-3);
  letter-spacing: 0.1em;
}

.skill-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-top: 12px;
}

.skill-tags span {
  font-size: 12px;
  padding: 5px 14px;
  border: 1px solid rgba(31, 95, 79, 0.3);
  color: var(--primary);
  letter-spacing: 0.04em;
}

.hobby-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 28px;
}

.hobby-card {
  overflow: hidden;
}

.hobby-img {
  height: 190px;
  position: relative;
}

.hobby-cat {
  position: absolute;
  left: 12px;
  top: 12px;
  background: rgba(18, 32, 28, 0.72);
  color: var(--gold-light);
  font-size: 11px;
  padding: 2px 9px;
  letter-spacing: 0.1em;
}

.hobby-body {
  padding: 20px 22px 24px;
}

.hobby-head {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 8px;
}

.hobby-icon {
  color: var(--gold);
  font-size: 18px;
}

.hobby-head h3 {
  font-size: 19px;
  letter-spacing: 0.08em;
}

.hobby-body p {
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.9;
  margin: 0;
}

.note-section {
  background: var(--paper-2);
}

.note-inner {
  display: grid;
  grid-template-columns: 1fr 1.2fr;
  gap: 60px;
  align-items: center;
}

.note-quote p {
  font-family: var(--serif);
  font-size: 26px;
  line-height: 1.7;
  color: var(--ink);
  letter-spacing: 0.04em;
}

.note-quote span {
  font-size: 12px;
  color: var(--ink-3);
}

.note-text h3 {
  font-size: 24px;
  margin-bottom: 14px;
  letter-spacing: 0.08em;
}

.note-text p {
  color: var(--ink-2);
  line-height: 2;
  font-size: 14px;
}

.note-text .btn-line {
  margin-top: 12px;
}

@media (max-width: 1024px) {
  .me-section,
  .note-inner {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  .me-photo img {
    height: 320px;
  }
  .hobby-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .me-info h1 {
    font-size: 34px;
  }
  .hobby-grid,
  .info-grid {
    grid-template-columns: 1fr;
  }
}
</style>
