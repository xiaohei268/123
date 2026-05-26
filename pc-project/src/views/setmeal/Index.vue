<template>
  <div class="setmeal-management">
    <div class="toolbar">
      <div class="search-area">
        <el-input v-model="searchQuery" placeholder="搜索套餐名称" class="search-input" />
        <el-button type="primary" @click="searchSetmeal">
          <el-icon><Search /></el-icon>
          搜索
        </el-button>
      </div>
      <el-button type="success" @click="showAddModal = true">
        <el-icon><Plus /></el-icon>
        添加套餐
      </el-button>
    </div>

    <div class="setmeal-grid">
      <div v-for="setmeal in setmeals" :key="setmeal.id" class="setmeal-card">
        <div class="setmeal-image">
          <img :src="setmeal.image" :alt="setmeal.name" />
          <el-tag v-if="setmeal.hot" class="hot-tag">热卖</el-tag>
          <el-tag v-if="setmeal.discount" class="discount-tag">{{ setmeal.discount }}</el-tag>
        </div>
        <div class="setmeal-info">
          <h3 class="setmeal-name">{{ setmeal.name }}</h3>
          <p class="setmeal-desc">{{ setmeal.description }}</p>
          <div class="setmeal-meta">
            <span class="setmeal-items">{{ setmeal.items.length }} 道菜</span>
            <span class="setmeal-sales">月售 {{ setmeal.sales }}</span>
          </div>
          <div class="setmeal-price">
            <span class="current-price">¥{{ setmeal.price }}</span>
            <span v-if="setmeal.originalPrice" class="original-price">¥{{ setmeal.originalPrice }}</span>
          </div>
          <div class="setmeal-actions">
            <el-button size="small" @click="editSetmeal(setmeal)">编辑</el-button>
            <el-button size="small" :type="setmeal.status ? 'success' : 'warning'" @click="toggleStatus(setmeal)">
              {{ setmeal.status ? '上架' : '下架' }}
            </el-button>
          </div>
        </div>
      </div>
    </div>

    <div class="pagination">
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="currentPage"
        :page-sizes="[6, 12, 18]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="totalSetmeals">
      </el-pagination>
    </div>

    <el-dialog title="添加套餐" :visible.sync="showAddModal" width="600px">
      <div class="form-container">
        <el-form :model="formData" label-width="100px">
          <el-form-item label="套餐名称">
            <el-input v-model="formData.name" />
          </el-form-item>
          <el-form-item label="套餐描述">
            <el-textarea v-model="formData.description" rows="3" />
          </el-form-item>
          <el-form-item label="套餐价格">
            <el-input v-model="formData.price" type="number" />
          </el-form-item>
          <el-form-item label="原价">
            <el-input v-model="formData.originalPrice" type="number" />
          </el-form-item>
          <el-form-item label="是否热卖">
            <el-switch v-model="formData.hot" />
          </el-form-item>
          <el-form-item label="折扣标签">
            <el-input v-model="formData.discount" placeholder="如：8折优惠" />
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <el-button @click="showAddModal = false">取消</el-button>
        <el-button type="primary" @click="addSetmeal">确认添加</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { Search, Plus } from '@element-plus/icons-vue'

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(6)
const totalSetmeals = ref(18)
const showAddModal = ref(false)

const formData = reactive({
  name: '',
  description: '',
  price: '',
  originalPrice: '',
  hot: false,
  discount: ''
})

const setmeals = ref([
  {
    id: 1,
    name: '超值炸鸡套餐',
    description: '脆皮炸鸡配薯条和可乐，超值享受',
    image: 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=crispy%20fried%20chicken%20combo%20meal%20with%20fries%20and%20cola%20on%20wooden%20table&image_size=landscape_4_3',
    price: 38,
    originalPrice: 48,
    items: ['脆皮炸鸡', '薯条', '可乐'],
    sales: 1256,
    hot: true,
    discount: '8折',
    status: true
  },
  {
    id: 2,
    name: '红烧肉套餐',
    description: '精选五花肉，肥而不腻，入口即化',
    image: 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=braised%20pork%20belly%20chinese%20style%20with%20rice%20on%20plate&image_size=landscape_4_3',
    price: 45,
    originalPrice: null,
    items: ['红烧肉', '米饭', '青菜'],
    sales: 892,
    hot: false,
    discount: null,
    status: true
  },
  {
    id: 3,
    name: '酸菜鱼套餐',
    description: '鲜嫩鱼片配酸爽汤汁，开胃下饭',
    image: 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=sour%20soup%20fish%20chinese%20cuisine%20with%20pickled%20vegetables&image_size=landscape_4_3',
    price: 52,
    originalPrice: 68,
    items: ['酸菜鱼', '米饭'],
    sales: 654,
    hot: true,
    discount: '7.6折',
    status: true
  },
  {
    id: 4,
    name: '麻辣香锅套餐',
    description: '多种食材一锅烩，麻辣鲜香',
    image: 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=spicy%20dry%20pot%20chinese%20mala%20xiang%20guo%20with%20vegetables%20and%20meat&image_size=landscape_4_3',
    price: 28,
    originalPrice: null,
    items: ['麻辣香锅', '米饭'],
    sales: 1532,
    hot: true,
    discount: null,
    status: true
  },
  {
    id: 5,
    name: '牛肉拉面套餐',
    description: '手工拉面配红烧牛肉，劲道爽滑',
    image: 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=beef%20noodle%20soup%20chinese%20style%20with%20braised%20beef&image_size=landscape_4_3',
    price: 32,
    originalPrice: null,
    items: ['牛肉拉面', '卤蛋'],
    sales: 2156,
    hot: false,
    discount: null,
    status: true
  },
  {
    id: 6,
    name: '宫保鸡丁套餐',
    description: '鸡肉嫩滑，花生酥脆，酸甜微辣',
    image: 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=kung%20pao%20chicken%20with%20peanuts%20and%20vegetables%20chinese%20food&image_size=landscape_4_3',
    price: 35,
    originalPrice: 42,
    items: ['宫保鸡丁', '米饭'],
    sales: 987,
    hot: false,
    discount: '8.3折',
    status: false
  }
])

const searchSetmeal = () => {
  console.log('搜索:', searchQuery.value)
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
}

const editSetmeal = (setmeal: any) => {
  console.log('编辑套餐:', setmeal)
}

const toggleStatus = (setmeal: any) => {
  setmeal.status = !setmeal.status
}

const addSetmeal = () => {
  console.log('添加套餐:', formData)
  showAddModal.value = false
}
</script>

<style lang="scss" scoped>
.setmeal-management {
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

.setmeal-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.setmeal-card {
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;

  &:hover {
    transform: translateY(-4px);
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
  }
}

.setmeal-image {
  position: relative;
  height: 180px;
  overflow: hidden;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }

  .hot-tag {
    position: absolute;
    top: 10px;
    left: 10px;
    background: linear-gradient(135deg, #f5576c 0%, #f093fb 100%);
    color: #fff;
    border: none;
  }

  .discount-tag {
    position: absolute;
    top: 10px;
    right: 10px;
    background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
    color: #fff;
    border: none;
  }
}

.setmeal-info {
  padding: 16px;
}

.setmeal-name {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin: 0 0 8px;
}

.setmeal-desc {
  font-size: 13px;
  color: #909399;
  margin: 0 0 12px;
  line-height: 1.4;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.setmeal-meta {
  display: flex;
  gap: 16px;
  margin-bottom: 12px;

  span {
    font-size: 12px;
    color: #909399;
  }
}

.setmeal-price {
  margin-bottom: 12px;

  .current-price {
    font-size: 24px;
    font-weight: 700;
    color: #f5576c;
  }

  .original-price {
    font-size: 14px;
    color: #c0c4cc;
    text-decoration: line-through;
    margin-left: 8px;
  }
}

.setmeal-actions {
  display: flex;
  gap: 8px;
}

.pagination {
  text-align: right;
}

.form-container {
  padding: 10px 0;
}
</style>