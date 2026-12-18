<template>
  <div class="food-page">
    <PageHero title="寻味大余" subtitle="舌尖上的客家味道，藏在街头巷尾的烟火气" en="DAYU FOOD" image="/images/food-5.jpg" />

    <section class="section">
      <div class="container">
        <div class="toolbar">
          <div class="cats">
            <button class="cat-btn" :class="{ active: !category }" @click="category = ''">全部美食</button>
            <button v-for="cat in categories" :key="cat" class="cat-btn"
              :class="{ active: category === cat }" @click="category = cat">
              {{ cat }}
            </button>
          </div>
          <span class="count">共 {{ filteredFoods.length }} 道家乡味道</span>
        </div>

        <div v-loading="loading" class="food-grid">
          <div v-for="(food, index) in filteredFoods" :key="food.id" class="food-card soft-card" v-reveal="{ delay: (index % 3) * 70 }"
            @click="openFood(food)">
            <div class="cover food-cover">
              <img :src="food.coverUrl" :alt="food.name" />
              <span class="cat-tag">{{ food.category }}</span>
              <span v-if="food.isRecommend === 1" class="rec-tag">推荐</span>
            </div>
            <div class="food-body">
              <div class="food-head">
                <h3>{{ food.name }}</h3>
                <span class="score">{{ food.recommendScore }}</span>
              </div>
              <p>{{ food.intro }}</p>
              <div class="food-foot">
                <span class="price">{{ food.priceRange }}</span>
                <el-rate :model-value="Number(food.recommendScore)" disabled size="small" />
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <el-dialog v-model="dialogVisible" width="760px" class="food-dialog" :show-close="true">
      <div v-if="currentFood.id" class="dialog-content">
        <div class="dialog-cover">
          <img :src="currentFood.coverUrl" :alt="currentFood.name" />
        </div>
        <div class="dialog-body">
          <div class="dialog-head">
            <div>
              <span class="dialog-cat">{{ currentFood.category }}</span>
              <h2>{{ currentFood.name }}</h2>
            </div>
            <div class="dialog-score">
              <strong>{{ currentFood.recommendScore }}</strong>
              <el-rate :model-value="Number(currentFood.recommendScore)" disabled size="small" />
            </div>
          </div>
          <p class="dialog-intro">{{ currentFood.intro }}</p>
          <div class="rich-text" v-html="currentFood.description"></div>
          <div class="dialog-meta">
            <div><span>参考价格</span><strong>{{ currentFood.priceRange || '以店内为准' }}</strong></div>
            <div><span>推荐去处</span><strong>{{ currentFood.recommendPlace || '大余县城老街' }}</strong></div>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import PageHero from '../../components/PageHero.vue'
import { publicApi } from '../../api'

const foods = ref([])
const categories = ref([])
const category = ref('')
const loading = ref(false)
const dialogVisible = ref(false)
const currentFood = ref({})

const filteredFoods = computed(() => {
  if (!category.value) return foods.value
  return foods.value.filter((item) => item.category === category.value)
})

function openFood(food) {
  currentFood.value = food
  dialogVisible.value = true
}

onMounted(async () => {
  loading.value = true
  try {
    const [foodRes, catRes] = await Promise.all([publicApi.foods(), publicApi.foodCategories()])
    foods.value = foodRes.data || []
    categories.value = catRes.data || []
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 20px;
  margin-bottom: 40px;
  flex-wrap: wrap;
}

.cats {
  display: flex;
  gap: 6px;
  flex-wrap: wrap;
}

.cat-btn {
  border: 1px solid transparent;
  background: transparent;
  padding: 8px 18px;
  font-size: 13px;
  color: var(--ink-2);
  cursor: pointer;
  letter-spacing: 0.06em;
  transition: all 0.25s ease;
  font-family: var(--sans);
}

.cat-btn.active {
  border-color: var(--primary);
  color: var(--primary);
  background: rgba(31, 95, 79, 0.05);
}

.count {
  font-size: 12px;
  color: var(--ink-3);
  letter-spacing: 0.08em;
}

.food-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
  min-height: 200px;
}

.food-card {
  overflow: hidden;
  cursor: pointer;
}

.food-cover {
  height: 230px;
  position: relative;
}

.cat-tag {
  position: absolute;
  left: 14px;
  top: 14px;
  background: rgba(18, 32, 28, 0.75);
  color: var(--gold-light);
  font-size: 11px;
  padding: 3px 10px;
  letter-spacing: 0.08em;
}

.rec-tag {
  position: absolute;
  right: 14px;
  top: 14px;
  background: var(--gold);
  color: #fff;
  font-size: 11px;
  padding: 3px 8px;
}

.food-body {
  padding: 22px 24px 26px;
}

.food-head {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
}

.food-head h3 {
  font-size: 20px;
  letter-spacing: 0.06em;
}

.score {
  font-family: var(--serif);
  font-size: 20px;
  color: var(--gold);
}

.food-body p {
  margin: 10px 0 16px;
  font-size: 13px;
  color: var(--ink-3);
  line-height: 1.8;
  min-height: 46px;
}

.food-foot {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 14px;
  border-top: 1px dashed var(--line);
}

.price {
  font-size: 12px;
  color: var(--primary);
}

.dialog-content {
  display: grid;
  grid-template-columns: 300px 1fr;
  gap: 28px;
}

.dialog-cover img {
  width: 100%;
  height: 100%;
  max-height: 380px;
  object-fit: cover;
}

.dialog-head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 20px;
}

.dialog-cat {
  font-size: 11px;
  color: var(--gold);
  letter-spacing: 0.16em;
}

.dialog-head h2 {
  font-size: 26px;
  margin-top: 4px;
  letter-spacing: 0.08em;
}

.dialog-score {
  text-align: right;
}

.dialog-score strong {
  display: block;
  font-family: var(--serif);
  font-size: 26px;
  color: var(--gold);
}

.dialog-intro {
  margin: 12px 0 16px;
  font-family: var(--serif);
  color: var(--primary);
  font-size: 15px;
}

.dialog-meta {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  margin-top: 20px;
  padding-top: 18px;
  border-top: 1px solid var(--line);
}

.dialog-meta span {
  display: block;
  font-size: 11px;
  color: var(--ink-3);
  letter-spacing: 0.1em;
}

.dialog-meta strong {
  font-size: 13px;
  font-weight: 400;
  color: var(--ink-2);
}

@media (max-width: 1024px) {
  .food-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .food-grid {
    grid-template-columns: 1fr;
  }
  .dialog-content {
    grid-template-columns: 1fr;
  }
  .dialog-cover img {
    max-height: 220px;
  }
}
</style>
