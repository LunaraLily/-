<template>
  <div class="message-page">
    <PageHero title="留言板" subtitle="路过的朋友，留下你的足迹吧" en="GUEST BOOK" image="/images/banner-3.jpg" />

    <section class="section">
      <div class="container message-layout">
        <div class="form-card">
          <h3>写下留言</h3>
          <p class="form-tip">你的每一条留言，都是我继续更新网站的动力。</p>
          <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
            <el-form-item label="昵称" prop="nickname">
              <el-input v-model="form.nickname" placeholder="怎么称呼你？" maxlength="20" show-word-limit />
            </el-form-item>
            <el-form-item label="邮箱（选填）" prop="email">
              <el-input v-model="form.email" placeholder="方便我回复你" />
            </el-form-item>
            <el-form-item label="留言内容" prop="content">
              <el-input v-model="form.content" type="textarea" :rows="5" maxlength="1000" show-word-limit
                placeholder="想说的话都可以写在这里～" />
            </el-form-item>
            <el-button type="primary" class="submit-btn" :loading="submitting" @click="submit">
              提交留言
            </el-button>
          </el-form>
        </div>

        <div class="list-card">
          <div class="list-head">
            <h3>大家的留言</h3>
            <span>共 {{ total }} 条</span>
          </div>

          <div v-loading="loading" class="message-list">
            <div v-for="item in messages" :key="item.id" class="message-item">
              <div class="avatar">{{ (item.nickname || '访')[0] }}</div>
              <div class="message-body">
                <div class="message-head">
                  <strong>{{ item.nickname }}</strong>
                  <span>{{ (item.createdAt || '').slice(0, 16) }}</span>
                </div>
                <p class="message-content">{{ item.content }}</p>
                <div v-if="item.reply" class="reply">
                  <span class="reply-label">站长回复</span>
                  <p>{{ item.reply }}</p>
                </div>
              </div>
            </div>
            <el-empty v-if="!loading && messages.length === 0" description="还没有留言，来抢沙发吧～" />
          </div>

          <el-pagination v-if="total > query.size" background layout="prev, pager, next" :total="total"
            :page-size="query.size" :current-page="query.page" @current-change="handlePageChange" />
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import PageHero from '../../components/PageHero.vue'
import { publicApi } from '../../api'

const formRef = ref()
const submitting = ref(false)
const loading = ref(false)
const messages = ref([])
const total = ref(0)

const form = reactive({
  nickname: '',
  email: '',
  content: ''
})

const query = reactive({ page: 1, size: 6 })

const rules = {
  nickname: [{ required: true, message: '请填写昵称', trigger: 'blur' }],
  content: [
    { required: true, message: '请填写留言内容', trigger: 'blur' },
    { min: 2, message: '留言至少 2 个字', trigger: 'blur' }
  ],
  email: [{ type: 'email', message: '邮箱格式不正确', trigger: 'blur' }]
}

async function loadMessages() {
  loading.value = true
  try {
    const res = await publicApi.messages(query)
    messages.value = res.data.records || []
    total.value = res.data.total || 0
  } finally {
    loading.value = false
  }
}

async function submit() {
  await formRef.value.validate()
  submitting.value = true
  try {
    await publicApi.createMessage(form)
    ElMessage.success('留言成功，感谢你的到访！')
    form.nickname = ''
    form.email = ''
    form.content = ''
    query.page = 1
    loadMessages()
  } finally {
    submitting.value = false
  }
}

function handlePageChange(page) {
  query.page = page
  loadMessages()
}

onMounted(loadMessages)
</script>

<style scoped>
.message-layout {
  display: grid;
  grid-template-columns: 380px 1fr;
  gap: 40px;
  align-items: start;
}

.form-card {
  background: var(--white);
  border: 1px solid var(--line);
  padding: 30px;
  position: sticky;
  top: 100px;
}

.form-card h3 {
  font-size: 22px;
  letter-spacing: 0.08em;
}

.form-tip {
  font-size: 12px;
  color: var(--ink-3);
  margin: 6px 0 20px;
}

.submit-btn {
  width: 100%;
  height: 42px;
  letter-spacing: 0.16em;
}

.list-card {
  background: var(--white);
  border: 1px solid var(--line);
  padding: 30px 34px;
}

.list-head {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
  padding-bottom: 16px;
  border-bottom: 1px solid var(--line);
}

.list-head h3 {
  font-size: 22px;
  letter-spacing: 0.08em;
}

.list-head span {
  font-size: 12px;
  color: var(--ink-3);
}

.message-list {
  min-height: 200px;
}

.message-item {
  display: flex;
  gap: 18px;
  padding: 24px 0;
  border-bottom: 1px dashed var(--line);
}

.message-item:last-child {
  border-bottom: none;
}

.avatar {
  width: 46px;
  height: 46px;
  flex-shrink: 0;
  display: grid;
  place-items: center;
  background: var(--primary);
  color: var(--gold-light);
  font-family: var(--serif);
  font-size: 20px;
}

.message-body {
  flex: 1;
}

.message-head {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
  gap: 12px;
}

.message-head strong {
  font-size: 15px;
  color: var(--ink);
}

.message-head span {
  font-size: 11px;
  color: var(--ink-3);
}

.message-content {
  margin: 8px 0 0;
  font-size: 14px;
  color: var(--ink-2);
  line-height: 1.9;
  white-space: pre-wrap;
  word-break: break-word;
}

.reply {
  margin-top: 14px;
  background: rgba(31, 95, 79, 0.06);
  border-left: 2px solid var(--gold);
  padding: 12px 16px;
}

.reply-label {
  font-size: 11px;
  color: var(--gold);
  letter-spacing: 0.12em;
}

.reply p {
  margin: 4px 0 0;
  font-size: 13px;
  color: var(--ink-2);
  line-height: 1.8;
}

:deep(.el-pagination) {
  margin-top: 24px;
}

@media (max-width: 1024px) {
  .message-layout {
    grid-template-columns: 1fr;
  }
  .form-card {
    position: static;
  }
}
</style>
