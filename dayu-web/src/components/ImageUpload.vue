<template>
  <div class="image-upload">
    <div class="upload-row">
      <div v-if="modelValue" class="preview">
        <img :src="modelValue" alt="预览" />
        <button type="button" class="remove" @click="clear">
          <el-icon><Delete /></el-icon>
        </button>
      </div>
      <el-upload :show-file-list="false" :before-upload="beforeUpload" :http-request="doUpload" accept="image/*">
        <div class="upload-box" :class="{ loading }">
          <el-icon v-if="!loading"><Plus /></el-icon>
          <el-icon v-else class="is-loading"><Loading /></el-icon>
          <span>{{ loading ? '上传中' : '上传图片' }}</span>
        </div>
      </el-upload>
    </div>
    <el-input :model-value="modelValue" placeholder="也可以直接粘贴图片地址，例如 /images/food-1.svg"
      size="small" @update:model-value="handleInput" />
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus, Delete, Loading } from '@element-plus/icons-vue'
import { adminApi } from '../api'

const props = defineProps({
  modelValue: { type: String, default: '' }
})
const emit = defineEmits(['update:modelValue'])
const loading = ref(false)

function handleInput(value) {
  emit('update:modelValue', value)
}

function clear() {
  emit('update:modelValue', '')
}

function beforeUpload(file) {
  if (!file.type.startsWith('image/')) {
    ElMessage.error('请选择图片文件')
    return false
  }
  if (file.size > 10 * 1024 * 1024) {
    ElMessage.error('图片大小不能超过 10MB')
    return false
  }
  return true
}

async function doUpload(options) {
  loading.value = true
  try {
    const res = await adminApi.upload(options.file)
    emit('update:modelValue', res.data.url)
    ElMessage.success('上传成功')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.image-upload {
  width: 100%;
}

.upload-row {
  display: flex;
  gap: 12px;
  align-items: center;
  margin-bottom: 8px;
}

.preview {
  position: relative;
  width: 110px;
  height: 74px;
  border: 1px solid var(--line);
  overflow: hidden;
}

.preview img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.remove {
  position: absolute;
  right: 0;
  top: 0;
  border: none;
  background: rgba(0, 0, 0, 0.55);
  color: #fff;
  width: 22px;
  height: 22px;
  display: grid;
  place-items: center;
  cursor: pointer;
}

.upload-box {
  width: 110px;
  height: 74px;
  border: 1px dashed var(--line);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 4px;
  font-size: 12px;
  color: var(--ink-3);
  cursor: pointer;
  transition: border-color 0.25s ease;
}

.upload-box:hover {
  border-color: var(--primary);
  color: var(--primary);
}
</style>
