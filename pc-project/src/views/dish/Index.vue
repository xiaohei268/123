<template>
  <div class="dish-management">
    <div class="toolbar">
      <div class="search-area">
        <el-input v-model="searchQuery" placeholder="搜索菜品名称" class="search-input" />
        <el-select v-model="categoryFilter" placeholder="选择分类">
          <el-option label="全部" value="" />
          <el-option label="炸鸡类" value="炸鸡类" />
          <el-option label="米饭类" value="米饭类" />
          <el-option label="汤品类" value="汤品类" />
          <el-option label="素菜类" value="素菜类" />
          <el-option label="饮品类" value="饮品类" />
        </el-select>
        <el-button type="primary" @click="searchDish">
          <el-icon><Search /></el-icon>
          搜索
        </el-button>
      </div>
      <el-button type="success" @click="showAddModal = true">
        <el-icon><Plus /></el-icon>
        添加菜品
      </el-button>
    </div>

    <div class="dish-table">
      <el-table :data="dishes" border stripe style="width: 100%">
        <el-table-column prop="name" label="菜品名称" />
        <el-table-column prop="category" label="分类" />
        <el-table-column prop="price" label="价格">
          <template #default="scope">
            <span class="price">¥{{ scope.row.price }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" />
        <el-table-column prop="sales" label="月售" />
        <el-table-column prop="status" label="状态">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'warning'">
              {{ scope.row.status === 1 ? '在售' : '停售' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" />
        <el-table-column label="操作" width="220">
          <template #default="scope">
            <div class="action-buttons">
              <el-button size="small" type="primary" plain @click="editDish(scope.row)">编辑</el-button>
              <el-button size="small" :type="scope.row.status === 1 ? 'warning' : 'success'" plain @click="toggleStatus(scope.row)">
                {{ scope.row.status === 1 ? '停售' : '上架' }}
              </el-button>
              <el-button size="small" type="danger" plain @click="deleteDish(scope.row)">删除</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="currentPage"
          :page-sizes="[10, 20, 30]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="totalDishes">
        </el-pagination>
      </div>
    </div>

    <el-dialog title="添加菜品" :visible.sync="showAddModal" width="600px">
      <div class="form-container">
        <el-form :model="formData" label-width="100px">
          <el-form-item label="菜品名称">
            <el-input v-model="formData.name" />
          </el-form-item>
          <el-form-item label="菜品分类">
            <el-select v-model="formData.category">
              <el-option label="炸鸡类" value="炸鸡类" />
              <el-option label="米饭类" value="米饭类" />
              <el-option label="汤品类" value="汤品类" />
              <el-option label="素菜类" value="素菜类" />
              <el-option label="饮品类" value="饮品类" />
            </el-select>
          </el-form-item>
          <el-form-item label="菜品价格">
            <el-input v-model="formData.price" type="number" />
          </el-form-item>
          <el-form-item label="菜品描述">
            <el-textarea v-model="formData.description" rows="3" />
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <el-button @click="showAddModal = false">取消</el-button>
        <el-button type="primary" @click="addDish">确认添加</el-button>
      </template>
    </el-dialog>

    <el-dialog title="编辑菜品" :visible.sync="showEditModal" width="600px">
      <div class="form-container">
        <el-form :model="editFormData" label-width="100px">
          <el-form-item label="菜品名称">
            <el-input v-model="editFormData.name" />
          </el-form-item>
          <el-form-item label="菜品分类">
            <el-select v-model="editFormData.category">
              <el-option label="炸鸡类" value="炸鸡类" />
              <el-option label="米饭类" value="米饭类" />
              <el-option label="汤品类" value="汤品类" />
              <el-option label="素菜类" value="素菜类" />
              <el-option label="饮品类" value="饮品类" />
            </el-select>
          </el-form-item>
          <el-form-item label="菜品价格">
            <el-input v-model="editFormData.price" type="number" />
          </el-form-item>
          <el-form-item label="菜品描述">
            <el-textarea v-model="editFormData.description" rows="3" />
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <el-button @click="showEditModal = false">取消</el-button>
        <el-button type="primary" @click="updateDish">确认修改</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { Search, Plus } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const searchQuery = ref('')
const categoryFilter = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const totalDishes = ref(0)
const showAddModal = ref(false)
const showEditModal = ref(false)

const formData = reactive({
  name: '',
  category: '',
  price: '',
  description: ''
})

const editFormData = reactive({
  id: '',
  name: '',
  category: '',
  price: '',
  description: ''
})

const dishes = ref<any[]>([])

const loadDishes = async () => {
  try {
    const res = await request.get('/admin/dish/page', {
      params: {
        curPage: currentPage.value,
        pageSize: pageSize.value,
        name: searchQuery.value
      }
    })
    if (res && res.code === 200) {
      dishes.value = res.data.records || []
      totalDishes.value = res.data.total || 0
    }
  } catch (err) {
    console.error('加载菜品失败:', err)
  }
}

onMounted(() => {
  loadDishes()
})

const searchDish = () => {
  currentPage.value = 1
  loadDishes()
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
  loadDishes()
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
  loadDishes()
}

const editDish = (dish: any) => {
  editFormData.id = dish.id
  editFormData.name = dish.name || ''
  editFormData.category = dish.category || '炸鸡类'
  editFormData.price = dish.price || 0
  editFormData.description = dish.description || ''
  showEditModal.value = true
}

const updateDish = async () => {
  try {
    const res = await request.put('/admin/dish', {
      id: editFormData.id,
      name: editFormData.name,
      category: editFormData.category,
      price: editFormData.price,
      description: editFormData.description
    })
    if (res && res.code === 200) {
      ElMessage.success('修改成功')
      showEditModal.value = false
      loadDishes()
    } else {
      ElMessage.error(res.msg || '修改失败')
    }
  } catch (err) {
    console.error('修改菜品失败:', err)
    ElMessage.error('修改失败')
  }
}

const toggleStatus = async (dish: any) => {
  const newStatus = dish.status === 1 ? 0 : 1
  try {
    const res = await request.post(`/admin/dish/status/${newStatus}`, null, {
      params: { id: dish.id }
    })
    if (res && res.code === 200) {
      dish.status = newStatus
      ElMessage.success('状态修改成功')
    } else {
      ElMessage.error(res.msg || '修改失败')
    }
  } catch (err) {
    console.error('修改状态失败:', err)
    ElMessage.error('修改失败')
  }
}

const deleteDish = async (dish: any) => {
  try {
    const res = await request.delete(`/admin/dish/${dish.id}`)
    if (res && res.code === 200) {
      ElMessage.success('删除成功')
      loadDishes()
    } else {
      ElMessage.error(res.msg || '删除失败')
    }
  } catch (err) {
    console.error('删除菜品失败:', err)
    ElMessage.error('删除失败')
  }
}

const addDish = async () => {
  try {
    const res = await request.post('/admin/dish', {
      name: formData.name,
      category: formData.category,
      price: formData.price,
      description: formData.description
    })
    if (res && res.code === 200) {
      ElMessage.success('添加成功')
      showAddModal.value = false
      formData.name = ''
      formData.category = ''
      formData.price = ''
      formData.description = ''
      loadDishes()
    } else {
      ElMessage.error(res.msg || '添加失败')
    }
  } catch (err) {
    console.error('添加菜品失败:', err)
    ElMessage.error('添加失败')
  }
}
</script>

<style lang="scss" scoped>
.dish-management {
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

.dish-table {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.price {
  font-size: 16px;
  font-weight: 600;
  color: #f5576c;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}

.form-container {
  padding: 20px;
}
</style>