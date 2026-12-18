<template>
  <section class="page-hero" :style="{ backgroundImage: `url(${image})` }">
    <div class="overlay"></div>
    <div class="container hero-content">
      <div class="en">{{ en }}</div>
      <h1>{{ title }}</h1>
      <p v-if="subtitle">{{ subtitle }}</p>
      <div class="breadcrumb">
        <router-link to="/">首页</router-link>
        <span>/</span>
        <span>{{ title }}</span>
      </div>
    </div>
  </section>
</template>

<script setup>
defineProps({
  title: { type: String, required: true },
  subtitle: { type: String, default: '' },
  en: { type: String, default: 'DAYU · JIANGXI' },
  image: { type: String, default: '/images/banner-1.jpg' }
})
</script>

<style scoped>
.page-hero {
  position: relative;
  height: 340px;
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: center;
  overflow: hidden;
}

.overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(90deg, rgba(18, 32, 28, 0.82) 0%, rgba(18, 32, 28, 0.45) 55%, rgba(18, 32, 28, 0.25) 100%);
}

.hero-content {
  position: relative;
  color: var(--paper);
}

.en {
  font-family: Georgia, serif;
  font-size: 11px;
  letter-spacing: 0.3em;
  color: var(--gold-light);
  margin-bottom: 12px;
}

h1 {
  font-size: 42px;
  letter-spacing: 0.12em;
  color: #fffdf8;
}

p {
  margin-top: 12px;
  font-size: 14px;
  color: rgba(247, 243, 234, 0.75);
  letter-spacing: 0.06em;
}

.breadcrumb {
  display: flex;
  gap: 10px;
  align-items: center;
  margin-top: 26px;
  font-size: 12px;
  color: rgba(247, 243, 234, 0.55);
}

.breadcrumb a:hover {
  color: var(--gold-light);
}

@media (max-width: 768px) {
  .page-hero {
    height: 240px;
  }
  h1 {
    font-size: 28px;
  }
}
</style>
