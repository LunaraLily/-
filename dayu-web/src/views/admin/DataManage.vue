<template>
  <div class="data-manage">
    <div class="panel-toolbar">
      <div class="left">
        <el-input v-model="keyword" :placeholder="`搜索${config.title}...`" clearable class="search"
          :prefix-icon="Search" @keyup.enter="search" @clear="search" />
        <span class="total-text">共 {{ total }} 条记录</span>
      </div>
      <div class="right">
        <el-button type="primary" :icon="Plus" @click="openCreate">新增</el-button>
        <el-button :icon="Delete" :disabled="selection.length === 0" @click="removeBatch">批量删除</el-button>
        <el-button :icon="Refresh" @click="load">刷新</el-button>
      </div>
    </div>

    <div class="table-card">
      <el-table v-loading="loading" :data="list" border stripe row-key="id" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="46" />
        <el-table-column v-for="col in config.columns" :key="col.prop" :prop="col.prop" :label="col.label"
          :width="col.width" :min-width="col.minWidth" :show-overflow-tooltip="col.type !== 'image'">
          <template #default="{ row }">
            <el-image v-if="col.type === 'image' && row[col.prop]" :src="row[col.prop]"
              :preview-src-list="[row[col.prop]]" fit="cover" class="thumb" preview-teleported />
            <span v-else-if="col.type === 'image'" class="muted">暂无</span>
            <el-tag v-else-if="col.type === 'status'" :type="statusType(row[col.prop])" effect="plain" size="small">
              {{ statusText(row[col.prop], col) }}
            </el-tag>
            <span v-else>{{ row[col.prop] ?? '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
            <el-button link type="danger" @click="remove(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination background layout="total, prev, pager, next" :total="total" :page-size="query.size"
        :current-page="query.page" @current-change="handlePageChange" />
    </div>

    <el-dialog v-model="dialogVisible" :title="editingId ? `编辑${config.title}` : `新增${config.title}`" width="720px"
      top="5vh" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="140px" class="edit-form">
        <el-form-item v-for="field in config.fields" :key="field.prop" :label="field.label" :prop="field.prop">
          <el-input v-if="field.type === 'input'" v-model="form[field.prop]" :placeholder="field.placeholder || `请输入${field.label}`" />
          <el-input v-else-if="field.type === 'password'" v-model="form[field.prop]" type="password" show-password
            :placeholder="field.placeholder || '请输入密码'" />
          <el-input v-else-if="field.type === 'textarea'" v-model="form[field.prop]" type="textarea"
            :rows="field.rows || 3" :placeholder="field.placeholder || `请输入${field.label}`" />
          <el-input-number v-else-if="field.type === 'number'" v-model="form[field.prop]" :step="field.step || 1"
            :min="0" controls-position="right" />
          <el-switch v-else-if="field.type === 'switch'" v-model="form[field.prop]" :active-value="1"
            :inactive-value="0" />
          <el-select v-else-if="field.type === 'select'" v-model="form[field.prop]" :placeholder="`请选择${field.label}`"
            clearable style="width: 100%">
            <el-option v-for="option in field.options" :key="option" :label="option" :value="option" />
          </el-select>
          <ImageUpload v-else-if="field.type === 'image'" v-model="form[field.prop]" />
          <el-date-picker v-else-if="field.type === 'datetime'" v-model="form[field.prop]" type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss" placeholder="选择时间" style="width: 100%" />
          <el-input v-else v-model="form[field.prop]" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, watch, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Delete, Refresh, Search } from '@element-plus/icons-vue'
import ImageUpload from '../../components/ImageUpload.vue'
import { resources } from '../../admin/resources'
import { adminApi } from '../../api'

const route = useRoute()

const config = computed(() => resources[route.params.resource] || { title: '未知资源', columns: [], fields: [] })

const list = ref([])
const total = ref(0)
const loading = ref(false)
const selection = ref([])

const query = reactive({ page: 1, size: 10 })
const keyword = ref('')

const dialogVisible = ref(false)
const saving = ref(false)
const editingId = ref(null)
const formRef = ref()
const form = reactive({})

const rules = computed(() => {
  const result = {}
  config.value.fields.forEach((field) => {
    if (field.required) {
      result[field.prop] = [{
        required: true,
        message: `请填写${field.label}`,
        trigger: field.type === 'input' || field.type === 'textarea' ? 'blur' : 'change'
      }]
    }
  })
  return result
})

function resetForm() {
  Object.keys(form).forEach((key) => delete form[key])
  config.value.fields.forEach((field) => {
    if (field.default !== undefined) {
      form[field.prop] = field.default
    } else if (field.type === 'switch') {
      form[field.prop] = 0
    } else if (field.type === 'number') {
      form[field.prop] = 0
    } else {
      form[field.prop] = ''
    }
  })
}

async function load() {
  if (!resources[route.params.resource]) return
  loading.value = true
  try {
    const res = await adminApi.page(route.params.resource, {
      page: query.page,
      size: query.size,
      keyword: keyword.value || undefined
    })
    list.value = res.data.records || []
    total.value = res.data.total || 0
  } finally {
    loading.value = false
  }
}

function search() {
  query.page = 1
  load()
}

function handlePageChange(page) {
  query.page = page
  load()
}

function handleSelectionChange(rows) {
  selection.value = rows
}

function openCreate() {
  editingId.value = null
  resetForm()
  dialogVisible.value = true
}

async function openEdit(row) {
  editingId.value = row.id
  resetForm()
  try {
    const res = await adminApi.detail(route.params.resource, row.id)
    Object.assign(form, res.data)
  } catch (e) {
    Object.assign(form, row)
  }
  dialogVisible.value = true
}

async function save() {
  await formRef.value.validate()
  saving.value = true
  try {
    if (editingId.value) {
      await adminApi.update(route.params.resource, editingId.value, { ...form })
      ElMessage.success('修改成功')
    } else {
      await adminApi.create(route.params.resource, { ...form })
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

async function remove(row) {
  await ElMessageBox.confirm(`确定删除「${row.title || row.name || row.nickname || row.id}」吗？`, '删除确认', {
    type: 'warning',
    confirmButtonText: '确定删除',
    cancelButtonText: '取消'
  })
  await adminApi.remove(route.params.resource, row.id)
  ElMessage.success('删除成功')
  load()
}

async function removeBatch() {
  await ElMessageBox.confirm(`确定删除选中的 ${selection.value.length} 条记录吗？`, '批量删除确认', {
    type: 'warning',
    confirmButtonText: '确定删除',
    cancelButtonText: '取消'
  })
  await adminApi.removeBatch(route.params.resource, selection.value.map((item) => item.id))
  ElMessage.success('批量删除成功')
  load()
}

function statusText(value, col) {
  if (col?.statusMap) return col.statusMap[value] || '未知'
  return Number(value) === 1 ? '显示' : '隐藏'
}

function statusType(value) {
  return Number(value) === 1 ? 'success' : 'info'
}

watch(() => route.params.resource, () => {
  query.page = 1
  keyword.value = ''
  selection.value = []
  load()
})

onMounted(load)
</script>

<style scoped>
.panel-toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 18px;
  flex-wrap: wrap;
  margin-bottom: 16px;
}

.left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.search {
  width: 260px;
}

.total-text {
  font-size: 12px;
  color: var(--ink-3);
}

.table-card {
  background: #fff;
  border: 1px solid var(--line);
  padding: 16px;
}

.thumb {
  width: 96px;
  height: 58px;
  border: 1px solid var(--line);
}

.muted {
  color: var(--ink-3);
  font-size: 12px;
}

:deep(.el-table th.el-table__cell) {
  background: #f6f8f5;
  color: var(--ink);
  font-weight: 600;
}

:deep(.el-table .cell) {
  font-size: 13px;
  line-height: 1.6;
}

:deep(.el-pagination) {
  margin-top: 18px;
  justify-content: flex-end;
}

.edit-form {
  max-height: 62vh;
  overflow-y: auto;
  padding-right: 12px;
}

.edit-form :deep(.el-form-item__label) {
  font-size: 13px;
  color: var(--ink-2);
}

@media (max-width: 768px) {
  .search {
    width: 100%;
  }
  .left {
    width: 100%;
    flex-direction: column;
    align-items: flex-start;
  }
}
</style>
