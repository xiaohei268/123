<template>
  <div class="category-management">
    <div class="toolbar">
      <div class="search-area">
        <el-input v-model="searchQuery" placeholder="搜索分类名称" class="search-input" />
        <el-button type="primary" @click="searchCategory">
          <el-icon><Search /></el-icon>
          搜索
        </el-button>
      </div>
      <el-button type="success" @click="openAddModal">
        <el-icon><Plus /></el-icon>
        添加分类
      </el-button>
    </div>

    <el-table :data="categories" border style="width: 100%;" :header-cell-style="{ background: '#f5f7fa', color: '#606266' }">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column label="图标" width="100">
        <template #default="scope">
          <div class="category-icon" :style="{ background: categoryColors[scope.row.id % categoryColors.length] }">
            <el-icon class="icon"><KnifeFork /></el-icon>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="name" label="分类名称" width="150" />
      <el-table-column label="分类类型" width="120">
        <template #default="scope">
          <span class="type-badge">{{ scope.row.type === 1 ? '菜品分类' : '套餐分类' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="sort" label="排序" width="80" />
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <span :class="['status-badge', scope.row.status === 1 ? 'active' : 'inactive']">
            {{ scope.row.status === 1 ? '启用' : '禁用' }}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="180" />
      <el-table-column label="操作" width="220">
        <template #default="scope">
          <div class="action-buttons">
            <el-button size="small" type="primary" plain @click="editCategory(scope.row)">编辑</el-button>
            <el-button size="small" :type="scope.row.status === 1 ? 'warning' : 'success'" plain @click="toggleStatus(scope.row)">
              {{ scope.row.status === 1 ? '禁用' : '启用' }}
            </el-button>
            <el-button size="small" type="danger" plain @click="deleteCategory(scope.row)">删除</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination">
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="currentPage"
        :page-sizes="[10, 20, 50]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="totalCategories">
      </el-pagination>
    </div>

    <el-dialog :title="isEdit ? '编辑分类' : '添加分类'" v-model="showModal" width="500px">
      <div class="form-container">
        <el-form :model="formData" label-width="100px">
          <el-form-item label="分类名称">
            <el-input v-model="formData.name" placeholder="请输入分类名称" />
          </el-form-item>
          <el-form-item label="分类类型">
            <el-select v-model="formData.type">
              <el-option label="菜品分类" value="1" />
              <el-option label="套餐分类" value="2" />
            </el-select>
          </el-form-item>
          <el-form-item label="排序">
            <el-input v-model.number="formData.sort" placeholder="排序数字越小越靠前" />
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <el-button @click="closeModal">取消</el-button>
        <el-button type="primary" @click="saveCategory">{{ isEdit ? '确认修改' : '确认添加' }}</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Plus, KnifeFork } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const totalCategories = ref(0)
const showModal = ref(false)
const isEdit = ref(false)

const categoryColors = ['#f5576c', '#4facfe', '#667eea', '#43e97b', '#fa709a', '#fee140', '#a8edea', '#fed6e3']

const formData = reactive({
  id: null,
  name: '',
  type: 1,
  sort: 0
})

const categories = ref([])

const request = axios.create({
  baseURL: '/api',
  timeout: 5000
})

const loadCategories = async () => {
  try {
    const res = await request.get('/admin/category/list')
    if (res.data && res.data.code === 200) {
      let data = res.data.data
      if (searchQuery.value) {
        data = data.filter(c => c.name.includes(searchQuery.value))
      }
      categories.value = data
      totalCategories.value = data.length
    }
  } catch (err) {
    console.error('加载分类列表失败:', err)
  }
}

const searchCategory = () => {
  loadCategories()
}

const handleSizeChange = (val) => {
  pageSize.value = val
}

const handleCurrentChange = (val) => {
  currentPage.value = val
}

const openAddModal = () => {
  isEdit.value = false
  formData.id = null
  formData.name = ''
  formData.type = 1
  formData.sort = 0
  showModal.value = true
}

const closeModal = () => {
  showModal.value = false
}

const editCategory = (category) => {
  isEdit.value = true
  formData.id = category.id
  formData.name = category.name
  formData.type = category.type
  formData.sort = category.sort
  showModal.value = true
}

const toggleStatus = async (category) => {
  const newStatus = category.status === 1 ? 0 : 1
  try {
    const res = await request.post(`/admin/category/status/${newStatus}`, null, {
      params: { id: category.id }
    })
    if (res.data) {
      if (res.data.code === 200) {
        category.status = newStatus
        ElMessage.success('状态修改成功')
      } else {
        ElMessage.error(res.data.msg || '修改失败')
      }
    }
  } catch (err) {
    console.error('修改状态失败:', err)
    ElMessage.error('修改状态失败')
  }
}

const deleteCategory = (category) => {
  ElMessageBox.confirm(
    `确定要删除分类 "${category.name}" 吗？`,
    '确认删除',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      const res = await request.delete(`/admin/category/${category.id}`)
      if (res.data) {
        if (res.data.code === 200) {
          ElMessage.success('删除成功')
          loadCategories()
        } else {
          ElMessage.error(res.data.msg || '删除失败')
        }
      }
    } catch (err) {
      console.error('删除失败:', err)
      ElMessage.error('删除失败')
    }
  }).catch(() => {
    // 取消删除
  })
}

const saveCategory = async () => {
  try {
    let res
    if (isEdit.value) {
      res = await request.put('/admin/category', formData)
    } else {
      res = await request.post('/admin/category', formData)
    }
    if (res.data) {
      if (res.data.code === 200) {
        ElMessage.success(isEdit.value ? '修改成功' : '添加成功')
        showModal.value = false
        loadCategories()
      } else {
        ElMessage.error(res.data.msg || '操作失败')
      }
    }
  } catch (err) {
    console.error('保存失败:', err)
    ElMessage.error('保存失败')
  }
}

onMounted(() => {
  loadCategories()
})
</script>

<style lang="scss" scoped>
.category-management {
  padding: 20px;
}

.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.search-area {
  display: flex;
  gap: 12px;

  .search-input {
    width: 250px;
  }
}

.category-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;

  .icon {
    font-size: 18px;
    color: #fff;
  }
}

.type-badge {
  font-size: 12px;
  padding: 2px 10px;
  border-radius: 4px;
  background: #e8f5e9;
  color: #4caf50;
}

.status-badge {
  font-size: 12px;
  padding: 2px 10px;
  border-radius: 4px;

  &.active {
    background: #e8f5e9;
    color: #4caf50;
  }

  &.inactive {
    background: #fff3e0;
    color: #ff9800;
  }
}

.action-buttons {
  display: flex;
  gap: 8px;
}

.pagination {
  text-align: right;
  margin-top: 20px;
}

.form-container {
  padding: 10px 0;
}
</style>