<template>
  <div class="employee-management">
    <div class="toolbar">
      <div class="search-area">
        <el-input v-model="searchQuery" placeholder="搜索员工姓名" class="search-input" />
        <el-button type="primary" @click="searchEmployee">搜索</el-button>
      </div>
      <el-button type="success" @click="openAddModal">
        <el-icon><Plus /></el-icon>
        添加员工
      </el-button>
    </div>

    <div class="employee-table">
      <el-table :data="employees" border stripe style="width: 100%">
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="phone" label="电话" />
        <el-table-column prop="sex" label="性别">
          <template #default="scope">
            <span>{{ scope.row.sex === '1' ? '男' : '女' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="idNumber" label="身份证号" />
        <el-table-column prop="status" label="状态">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'warning'">
              {{ scope.row.status === 1 ? '正常' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" />
        <el-table-column label="操作" width="220">
          <template #default="scope">
            <div class="action-buttons">
              <el-button size="small" type="primary" plain @click="editEmployee(scope.row)">编辑</el-button>
              <el-button size="small" type="warning" plain @click="toggleStatus(scope.row)">
                {{ scope.row.status === 1 ? '禁用' : '启用' }}
              </el-button>
              <el-button size="small" type="danger" plain @click="deleteEmployee(scope.row)">删除</el-button>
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
          :total="totalEmployees">
        </el-pagination>
      </div>
    </div>

    <el-dialog :title="isEdit ? '编辑员工' : '添加员工'" v-model="showModal" width="600px">
      <div class="form-container">
        <el-form :model="formData" label-width="100px">
          <el-form-item label="员工姓名" prop="name">
            <el-input v-model="formData.name" placeholder="请输入员工姓名" />
          </el-form-item>
          <el-form-item label="用户名" prop="username">
            <el-input v-model="formData.username" placeholder="请输入用户名" />
          </el-form-item>
          <el-form-item label="联系电话" prop="phone">
            <el-input v-model="formData.phone" placeholder="请输入联系电话" />
          </el-form-item>
          <el-form-item label="性别" prop="sex">
            <el-select v-model="formData.sex">
              <el-option label="男" value="1" />
              <el-option label="女" value="0" />
            </el-select>
          </el-form-item>
          <el-form-item label="身份证号" prop="idNumber">
            <el-input v-model="formData.idNumber" placeholder="请输入身份证号" />
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <el-button @click="closeModal">取消</el-button>
        <el-button type="primary" @click="saveEmployee">{{ isEdit ? '确认修改' : '确认添加' }}</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Plus } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const totalEmployees = ref(0)
const showModal = ref(false)
const isEdit = ref(false)

const formData = reactive({
  id: null,
  name: '',
  username: '',
  phone: '',
  sex: '1',
  idNumber: ''
})

const employees = ref([])

const request = axios.create({
  baseURL: '/api',
  timeout: 5000
})

const loadEmployees = async () => {
  try {
    const res = await request.get('/admin/employee/page', {
      params: {
        curPage: currentPage.value,
        pageSize: pageSize.value,
        name: searchQuery.value
      }
    })
    if (res.data && res.data.code === 200) {
      employees.value = res.data.data.records || []
      totalEmployees.value = res.data.data.total || 0
    }
  } catch (err) {
    console.error('加载员工列表失败:', err)
  }
}

const searchEmployee = () => {
  currentPage.value = 1
  loadEmployees()
}

const handleSizeChange = (val) => {
  pageSize.value = val
  loadEmployees()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  loadEmployees()
}

const openAddModal = () => {
  isEdit.value = false
  formData.id = null
  formData.name = ''
  formData.username = ''
  formData.phone = ''
  formData.sex = '1'
  formData.idNumber = ''
  showModal.value = true
}

const closeModal = () => {
  showModal.value = false
}

const editEmployee = (employee) => {
  isEdit.value = true
  formData.id = employee.id
  formData.name = employee.name
  formData.username = employee.username
  formData.phone = employee.phone
  formData.sex = employee.sex
  formData.idNumber = employee.idNumber
  showModal.value = true
}

const toggleStatus = async (employee) => {
  const newStatus = employee.status === 1 ? 0 : 1
  try {
    const res = await request.post(`/admin/employee/status/${newStatus}`, null, {
      params: { id: employee.id }
    })
    if (res.data) {
      if (res.data.code === 200) {
        employee.status = newStatus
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

const deleteEmployee = (employee) => {
  ElMessageBox.confirm(
    `确定要删除员工 "${employee.name}" 吗？`,
    '确认删除',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      const res = await request.delete(`/admin/employee/${employee.id}`)
      if (res.data) {
        if (res.data.code === 200) {
          ElMessage.success('删除成功')
          loadEmployees()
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

const saveEmployee = async () => {
  try {
    let res
    if (isEdit.value) {
      res = await request.put('/admin/employee', formData)
    } else {
      res = await request.post('/admin/employee', formData)
    }
    if (res.data) {
      if (res.data.code === 200) {
        ElMessage.success(isEdit.value ? '修改成功' : '添加成功')
        showModal.value = false
        loadEmployees()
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
  loadEmployees()
})
</script>

<style lang="scss" scoped>
.employee-management {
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

.employee-table {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.pagination {
  margin-top: 20px;
  text-align: right;
}

.action-buttons {
  display: flex;
  gap: 8px;
}

.form-container {
  padding: 10px 0;
}
</style>
