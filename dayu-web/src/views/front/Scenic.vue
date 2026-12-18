<template>
  <div class="scenic-page">
    <PageHero title="山水大余" subtitle="梅关古道、丫山云海、章江清流，一步一景" en="DAYU SCENIC" image="/images/scenic-2.jpg" />

    <section class="section">
      <div class="container">
        <SectionHead en="SCENIC SPOTS" sub="景点导览" title="到大余，去看这些地方" desc="从千年古道到森林康养，从古城遗存到红色记忆，大余的风景有故事，也有温度。" />

        <div class="scenic-list">
          <article v-for="(spot, index) in spots" :key="spot.id" class="scenic-row" :class="{ reverse: index % 2 === 1 }"
            v-reveal>
            <div class="cover row-img" @click="openSpot(spot)">
              <img :src="spot.coverUrl" :alt="spot.name" />
              <span class="row-index">{{ String(index + 1).padStart(2, '0') }}</span>
            </div>
            <div class="row-body">
              <div class="row-head">
                <span class="level">{{ spot.level }}</span>
                <span class="score">{{ spot.recommendScore }} 分推荐</span>
              </div>
              <h3>{{ spot.name }}</h3>
              <p class="intro">{{ spot.intro }}</p>
              <div class="meta-grid">
                <div><span>地址</span><strong>{{ spot.address }}</strong></div>
                <div><span>门票</span><strong>{{ spot.ticketPrice }}</strong></div>
                <div><span>开放时间</span><strong>{{ spot.openTime }}</strong></div>
              </div>
              <button class="btn-line btn-line--dark detail-btn" @click="openSpot(spot)">查看详情</button>
            </div>
          </article>
        </div>
      </div>
    </section>

    <el-dialog v-model="dialogVisible" width="860px" class="spot-dialog">
      <div v-if="currentSpot.id" class="dialog-content">
        <div class="dialog-gallery">
          <img :src="gallery[0] || currentSpot.coverUrl" :alt="currentSpot.name" class="main-img" />
          <div v-if="gallery.length > 1" class="thumbs">
            <img v-for="(img, i) in gallery" :key="i" :src="img" :class="{ active: currentIndex === i }"
              @click="currentIndex = i" alt="景点图片" />
          </div>
        </div>
        <div class="dialog-body">
          <span class="level">{{ currentSpot.level }}</span>
          <h2>{{ currentSpot.name }}</h2>
          <p class="intro">{{ currentSpot.intro }}</p>
          <div class="meta-grid">
            <div><span>地址</span><strong>{{ currentSpot.address }}</strong></div>
            <div><span>门票</span><strong>{{ currentSpot.ticketPrice }}</strong></div>
            <div><span>开放时间</span><strong>{{ currentSpot.openTime }}</strong></div>
          </div>
          <div class="rich-text" v-html="currentSpot.description"></div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import PageHero from '../../components/PageHero.vue'
import SectionHead from '../../components/SectionHead.vue'
import { publicApi } from '../../api'

const spots = ref([])
const dialogVisible = ref(false)
const currentSpot = ref({})
const currentIndex = ref(0)

const gallery = computed(() => {
  const images = (currentSpot.value.images || '').split(',').map((item) => item.trim()).filter(Boolean)
  return images.length ? images : [currentSpot.value.coverUrl].filter(Boolean)
})

function openSpot(spot) {
  currentSpot.value = spot
  currentIndex.value = 0
  dialogVisible.value = true
}

onMounted(async () => {
  const res = await publicApi.scenics()
  spots.value = res.data || []
})
</script>

<style scoped>
.scenic-list {
  display: flex;
  flex-direction: column;
  gap: 60px;
}

.scenic-row {
  display: grid;
  grid-template-columns: 1.05fr 1fr;
  gap: 50px;
  align-items: center;
}

.scenic-row.reverse {
  grid-template-columns: 1fr 1.05fr;
}

.scenic-row.reverse .row-img {
  order: 2;
}

.row-img {
  position: relative;
  height: 340px;
  cursor: pointer;
}

.row-index {
  position: absolute;
  left: 18px;
  bottom: 14px;
  font-family: Georgia, serif;
  font-size: 42px;
  color: rgba(255, 253, 248, 0.85);
  line-height: 1;
  text-shadow: 0 2px 12px rgba(0, 0, 0, 0.35);
}

.row-body {
  padding: 6px 0;
}

.row-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 11px;
}

.level {
  color: var(--gold);
  border: 1px solid rgba(191, 160, 99, 0.5);
  padding: 3px 10px;
  letter-spacing: 0.1em;
}

.score {
  color: var(--ink-3);
  letter-spacing: 0.08em;
}

.row-body h3 {
  font-size: 30px;
  margin: 14px 0 12px;
  letter-spacing: 0.08em;
}

.intro {
  font-size: 14px;
  color: var(--ink-2);
  line-height: 1.9;
  font-family: var(--serif);
}

.meta-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
  margin: 22px 0 26px;
  padding-top: 18px;
  border-top: 1px solid var(--line);
}

.meta-grid span {
  display: block;
  font-size: 11px;
  color: var(--ink-3);
  letter-spacing: 0.12em;
  margin-bottom: 4px;
}

.meta-grid strong {
  font-weight: 400;
  font-size: 13px;
  color: var(--ink-2);
  line-height: 1.6;
}

.detail-btn {
  background: transparent;
}

.dialog-content {
  display: grid;
  grid-template-columns: 380px 1fr;
  gap: 30px;
}

.main-img {
  width: 100%;
  height: 250px;
  object-fit: cover;
}

.thumbs {
  display: flex;
  gap: 10px;
  margin-top: 10px;
}

.thumbs img {
  width: 68px;
  height: 50px;
  object-fit: cover;
  cursor: pointer;
  opacity: 0.55;
  border: 1px solid transparent;
}

.thumbs img.active {
  opacity: 1;
  border-color: var(--gold);
}

.dialog-body h2 {
  font-size: 28px;
  margin: 8px 0 10px;
  letter-spacing: 0.08em;
}

.dialog-body .meta-grid {
  margin: 16px 0 20px;
}

@media (max-width: 1024px) {
  .scenic-row,
  .scenic-row.reverse {
    grid-template-columns: 1fr;
    gap: 24px;
  }
  .scenic-row.reverse .row-img {
    order: 0;
  }
  .row-img {
    height: 260px;
  }
  .dialog-content {
    grid-template-columns: 1fr;
  }
  .meta-grid {
    grid-template-columns: 1fr;
    gap: 10px;
  }
}
</style>
