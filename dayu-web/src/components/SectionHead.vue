<template>
  <div class="section-head" :class="{ center: align === 'center', light }">
    <div class="deco">
      <span class="en">{{ en }}</span>
      <span class="dot"></span>
      <span class="cn">{{ sub }}</span>
    </div>
    <h2 class="title">{{ title }}</h2>
    <p v-if="desc" class="desc">{{ desc }}</p>
    <slot />
  </div>
</template>

<script setup>
defineProps({
  en: { type: String, default: '' },
  cn: { type: String, default: '' },
  title: { type: String, default: '' },
  sub: { type: String, default: 'DAYU · JIANGXI' },
  desc: { type: String, default: '' },
  align: { type: String, default: 'left' },
  light: { type: Boolean, default: false }
})
</script>

<style scoped>
.section-head {
  margin-bottom: 46px;
}

.section-head.center {
  text-align: center;
}

.deco {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
  font-size: 11px;
  letter-spacing: 0.2em;
  color: var(--gold);
}

.center .deco {
  justify-content: center;
}

.en {
  font-family: Georgia, serif;
  text-transform: uppercase;
}

.dot {
  width: 26px;
  height: 1px;
  background: var(--gold);
  opacity: 0.6;
}

.cn {
  color: var(--ink-3);
  letter-spacing: 0.14em;
}

.title {
  font-size: 34px;
  line-height: 1.35;
  color: var(--ink);
}

.light .title {
  color: var(--paper);
}

.light .cn,
.light .desc {
  color: rgba(247, 243, 234, 0.6);
}

.desc {
  margin-top: 14px;
  max-width: 640px;
  font-size: 14px;
  color: var(--ink-3);
  line-height: 1.9;
}

.center .desc {
  margin-left: auto;
  margin-right: auto;
}

@media (max-width: 768px) {
  .title {
    font-size: 26px;
  }
  .section-head {
    margin-bottom: 30px;
  }
}
</style>
