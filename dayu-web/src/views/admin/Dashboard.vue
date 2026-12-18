<template>
  <div class="dashboard">
    <div class="stat-grid">
      <div v-for="card in cards" :key="card.label" class="stat-card">
        <div class="stat-icon" :style="{ background: card.bg, color: card.color }">
          <el-icon><component :is="card.icon" /></el-icon>
        </div>
        <div>
          <span class="stat-label">{{ card.label }}</span>
          <strong class="stat-value">{{ card.value }}</strong>
        </div>
      </div>
    </div>

    <div class="chart-grid">
      <div class="panel">
        <div class="panel-head">
          <h3>新闻栏目分布</h3>
          <span>按栏目统计资讯数量</span>
        </div>
        <div ref="pieRef" class="chart"></div>
      </div>

      <div class="panel">
        <div class="panel-head">
          <h3>新闻阅读量排行</h3>
          <span>阅读量最高的 8 条资讯</span>
        </div>
        <div ref="barRef" class="chart"></div>
      </div>

      <div class="panel wide">
        <div class="panel-head">
          <h3>近 6 个月留言趋势</h3>
          <span>访客留言数量变化</span>
        </div>
        <div ref="lineRef" class="chart chart-lg"></div>
      </div>
    </div>

    <div class="panel tips-panel">
      <h3>使用提示</h3>
      <ul>
        <li>左侧菜单可对 14 张数据表进行增删改查；新增图片时支持本地上传或直接填写地址。</li>
        <li>新闻、景点、美食等富文本字段支持 HTML 标签，例如 <code>&lt;p&gt;段落&lt;/p&gt;</code>。</li>
        <li>前台页面通过 axios 调用 <code>/api/public/**</code> 接口，后台通过 <code>/api/admin/**</code> 接口（JWT 鉴权）。</li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onBeforeUnmount, nextTick } from 'vue'
import * as echarts from 'echarts'
import { adminApi } from '../../api'

const overview = ref({})
const pieRef = ref()
const barRef = ref()
const lineRef = ref()
let charts = []

const cards = computed(() => [
  { label: '家乡新闻', value: overview.value.newsCount ?? 0, icon: 'Document', bg: '#e6efec', color: '#1f5f4f' },
  { label: '家乡美食', value: overview.value.foodCount ?? 0, icon: 'Food', bg: '#f7efe0', color: '#b08a45' },
  { label: '旅游景点', value: overview.value.scenicCount ?? 0, icon: 'Place', bg: '#e8eef2', color: '#3d6a80' },
  { label: '访客留言', value: overview.value.messageCount ?? 0, icon: 'ChatDotRound', bg: '#f2e9ea', color: '#9a5a63' },
  { label: '注册用户', value: overview.value.userCount ?? 0, icon: 'UserFilled', bg: '#eaeaf3', color: '#5b5f9e' },
  { label: '资讯总阅读', value: overview.value.totalViews ?? 0, icon: 'View', bg: '#e9f1e6', color: '#4a7a3d' }
])

function renderPie(data) {
  const chart = echarts.init(pieRef.value)
  chart.setOption({
    color: ['#1f5f4f', '#bfa063', '#5b8a7b', '#8aa79b', '#bcc9c2', '#d8c9a4', '#7b9e90'],
    tooltip: { trigger: 'item', formatter: '{b}：{c} 条（{d}%）' },
    legend: { bottom: 0, icon: 'circle', textStyle: { color: '#45564f', fontSize: 12 } },
    series: [
      {
        type: 'pie',
        radius: ['42%', '66%'],
        center: ['50%', '44%'],
        itemStyle: { borderColor: '#fff', borderWidth: 2 },
        label: { formatter: '{b}\n{c}', color: '#45564f', fontSize: 11 },
        data
      }
    ]
  })
  charts.push(chart)
}

function renderBar(data) {
  const chart = echarts.init(barRef.value)
  chart.setOption({
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    grid: { left: 10, right: 24, top: 20, bottom: 10, containLabel: true },
    xAxis: { type: 'value', splitLine: { lineStyle: { color: '#eef1ee' } }, axisLabel: { color: '#6c7a73' } },
    yAxis: {
      type: 'category',
      inverse: true,
      data: data.map((item) => item.name.length > 16 ? item.name.slice(0, 16) + '…' : item.name),
      axisLine: { show: false },
      axisTick: { show: false },
      axisLabel: { color: '#45564f', fontSize: 11 }
    },
    series: [
      {
        type: 'bar',
        barWidth: 14,
        itemStyle: { color: '#1f5f4f', borderRadius: [0, 2, 2, 0] },
        data: data.map((item) => item.value)
      }
    ]
  })
  charts.push(chart)
}

function renderLine(data) {
  const chart = echarts.init(lineRef.value)
  chart.setOption({
    color: ['#bfa063'],
    tooltip: { trigger: 'axis' },
    grid: { left: 10, right: 30, top: 30, bottom: 10, containLabel: true },
    xAxis: { type: 'category', boundaryGap: false, data: data.labels, axisLine: { lineStyle: { color: '#d5ddd7' } }, axisLabel: { color: '#6c7a73' } },
    yAxis: { type: 'value', minInterval: 1, splitLine: { lineStyle: { color: '#eef1ee' } }, axisLabel: { color: '#6c7a73' } },
    series: [
      {
        type: 'line',
        smooth: true,
        symbolSize: 7,
        lineStyle: { width: 2 },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(191,160,99,0.35)' },
            { offset: 1, color: 'rgba(191,160,99,0.02)' }
          ])
        },
        data: data.values
      }
    ]
  })
  charts.push(chart)
}

function handleResize() {
  charts.forEach((chart) => chart.resize())
}

onMounted(async () => {
  const [overviewRes, pieRes, barRes, lineRes] = await Promise.all([
    adminApi.overview(),
    adminApi.newsCategory(),
    adminApi.newsViews(),
    adminApi.messageTrend()
  ])
  overview.value = overviewRes.data || {}
  await nextTick()
  renderPie(pieRes.data || [])
  renderBar(barRes.data || [])
  renderLine(lineRes.data || { labels: [], values: [] })
  window.addEventListener('resize', handleResize)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', handleResize)
  charts.forEach((chart) => chart.dispose())
  charts = []
})
</script>

<style scoped>
.stat-grid {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 16px;
}

.stat-card {
  background: #fff;
  border: 1px solid var(--line);
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 14px;
}

.stat-icon {
  width: 46px;
  height: 46px;
  display: grid;
  place-items: center;
  font-size: 20px;
  flex-shrink: 0;
}

.stat-label {
  display: block;
  font-size: 12px;
  color: var(--ink-3);
}

.stat-value {
  font-family: var(--serif);
  font-size: 24px;
  color: var(--ink);
}

.chart-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  margin-top: 16px;
}

.panel {
  background: #fff;
  border: 1px solid var(--line);
  padding: 20px 22px;
}

.panel.wide {
  grid-column: span 2;
}

.panel-head {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
  margin-bottom: 8px;
}

.panel-head h3 {
  font-size: 16px;
  letter-spacing: 0.06em;
}

.panel-head span {
  font-size: 11.5px;
  color: var(--ink-3);
}

.chart {
  height: 280px;
}

.chart-lg {
  height: 240px;
}

.tips-panel {
  margin-top: 16px;
}

.tips-panel h3 {
  font-size: 16px;
  margin-bottom: 12px;
}

.tips-panel ul {
  list-style: none;
  padding: 0;
  margin: 0;
}

.tips-panel li {
  font-size: 13px;
  color: var(--ink-2);
  line-height: 2;
  padding-left: 16px;
  position: relative;
}

.tips-panel li::before {
  content: '';
  position: absolute;
  left: 0;
  top: 12px;
  width: 5px;
  height: 5px;
  background: var(--gold);
}

.tips-panel code {
  background: #f4f5f2;
  padding: 1px 5px;
  font-size: 12px;
  color: var(--primary);
}

@media (max-width: 1300px) {
  .stat-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 900px) {
  .stat-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .chart-grid {
    grid-template-columns: 1fr;
  }
  .panel.wide {
    grid-column: span 1;
  }
}
</style>
