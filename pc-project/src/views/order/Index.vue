<template>
  <div class="order-management">
    <div class="search-bar">
      <el-input v-model="searchQuery" placeholder="搜索订单号或客户名" class="search-input" />
      <el-select v-model="statusFilter" placeholder="选择状态">
        <el-option label="全部" value="" />
        <el-option label="待确认" value="待确认" />
        <el-option label="准备中" value="准备中" />
        <el-option label="配送中" value="配送中" />
        <el-option label="已完成" value="已完成" />
        <el-option label="已取消" value="已取消" />
      </el-select>
      <el-button type="primary" @click="searchOrders">
        <el-icon><Search /></el-icon>
        搜索
      </el-button>
    </div>

    <div class="order-stats">
      <div class="stat-item">
        <span class="stat-num">{{ orderStats.total }}</span>
        <span class="stat-label">总订单</span>
      </div>
      <div class="stat-item">
        <span class="stat-num pending">{{ orderStats.pending }}</span>
        <span class="stat-label">待确认</span>
      </div>
      <div class="stat-item">
        <span class="stat-num processing">{{ orderStats.processing }}</span>
        <span class="stat-label">处理中</span>
      </div>
      <div class="stat-item">
        <span class="stat-num completed">{{ orderStats.completed }}</span>
        <span class="stat-label">已完成</span>
      </div>
    </div>

    <div class="order-table">
      <el-table :data="orders" border stripe style="width: 100%">
        <el-table-column prop="orderNo" label="订单号" />
        <el-table-column prop="customer" label="客户" />
        <el-table-column prop="phone" label="电话" />
        <el-table-column prop="address" label="地址" width="200" />
        <el-table-column prop="items" label="菜品" width="180">
          <template #default="scope">
            <span class="items-text">{{ scope.row.items }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="amount" label="金额" />
        <el-table-column prop="status" label="状态">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button size="small" @click="viewOrder(scope.row)">查看</el-button>
            <el-button size="small" type="primary" v-if="scope.row.status === '待确认'" @click="confirmOrder(scope.row)">确认</el-button>
            <el-button size="small" type="danger" v-if="scope.row.status === '待确认'" @click="cancelOrder(scope.row)">取消</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="currentPage"
          :page-sizes="[10, 20, 30, 40]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="totalOrders">
        </el-pagination>
      </div>
    </div>

    <el-dialog title="订单详情" :visible.sync="showDetail" width="500px">
      <div v-if="selectedOrder" class="order-detail">
        <div class="detail-section">
          <h4>基本信息</h4>
          <div class="detail-row">
            <span class="detail-label">订单号：</span>
            <span>{{ selectedOrder.orderNo }}</span>
          </div>
          <div class="detail-row">
            <span class="detail-label">客户：</span>
            <span>{{ selectedOrder.customer }}</span>
          </div>
          <div class="detail-row">
            <span class="detail-label">电话：</span>
            <span>{{ selectedOrder.phone }}</span>
          </div>
          <div class="detail-row">
            <span class="detail-label">地址：</span>
            <span>{{ selectedOrder.address }}</span>
          </div>
        </div>
        <div class="detail-section">
          <h4>订单内容</h4>
          <div class="detail-row">
            <span class="detail-label">菜品：</span>
            <span>{{ selectedOrder.items }}</span>
          </div>
          <div class="detail-row">
            <span class="detail-label">金额：</span>
            <span class="amount">¥{{ selectedOrder.amount }}</span>
          </div>
        </div>
        <div class="detail-section">
          <h4>状态信息</h4>
          <div class="detail-row">
            <span class="detail-label">状态：</span>
            <el-tag :type="getStatusType(selectedOrder.status)">{{ selectedOrder.status }}</el-tag>
          </div>
          <div class="detail-row">
            <span class="detail-label">下单时间：</span>
            <span>{{ selectedOrder.createTime }}</span>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { Search } from '@element-plus/icons-vue'

const searchQuery = ref('')
const statusFilter = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const totalOrders = ref(50)
const showDetail = ref(false)
const selectedOrder = ref(null)

const orderStats = reactive({
  total: 50,
  pending: 8,
  processing: 12,
  completed: 30
})

const orders = ref([
  { orderNo: 'DD20260520001', customer: '张小明', phone: '138****1234', address: '北京市朝阳区望京SOHO T1 1208', items: '炸鸡套餐 x1, 可乐 x1', amount: 38, status: '已完成', createTime: '2026-05-20 10:30:25' },
  { orderNo: 'DD20260520002', customer: '李小红', phone: '139****5678', address: '北京市海淀区中关村大街1号', items: '红烧肉饭 x1, 雪碧 x1', amount: 45, status: '已完成', createTime: '2026-05-20 10:25:18' },
  { orderNo: 'DD20260520003', customer: '王大力', phone: '137****9012', address: '北京市西城区金融街8号', items: '酸菜鱼 x1, 米饭 x2', amount: 52, status: '配送中', createTime: '2026-05-20 10:20:42' },
  { orderNo: 'DD20260520004', customer: '赵小美', phone: '136****3456', address: '北京市东城区王府井大街', items: '麻辣香锅 x1', amount: 28, status: '准备中', createTime: '2026-05-20 10:15:33' },
  { orderNo: 'DD20260520005', customer: '刘大伟', phone: '135****7890', address: '北京市丰台区方庄小区', items: '牛肉拉面 x2', amount: 68, status: '待确认', createTime: '2026-05-20 10:10:15' },
  { orderNo: 'DD20260520006', customer: '陈小芳', phone: '134****2345', address: '北京市石景山区万达广场', items: '炸鸡套餐 x2, 薯条 x1', amount: 76, status: '待确认', createTime: '2026-05-20 10:05:58' },
  { orderNo: 'DD20260520007', customer: '周小强', phone: '133****6789', address: '北京市通州区北苑', items: '宫保鸡丁饭 x1, 冰红茶 x1', amount: 35, status: '准备中', createTime: '2026-05-20 09:58:42' },
  { orderNo: 'DD20260520008', customer: '吴小丽', phone: '132****0123', address: '北京市大兴区亦庄', items: '水煮鱼 x1, 米饭 x2', amount: 88, status: '已完成', createTime: '2026-05-20 09:45:10' }
])

const getStatusType = (status: string) => {
  const types: Record<string, string> = {
    '待确认': 'warning',
    '准备中': 'info',
    '配送中': 'primary',
    '已完成': 'success',
    '已取消': 'danger'
  }
  return types[status] || 'default'
}

const searchOrders = () => {
  console.log('搜索:', searchQuery.value, statusFilter.value)
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
}

const viewOrder = (order: any) => {
  selectedOrder.value = order
  showDetail.value = true
}

const confirmOrder = (order: any) => {
  order.status = '准备中'
  orderStats.pending--
  orderStats.processing++
}

const cancelOrder = (order: any) => {
  order.status = '已取消'
  orderStats.pending--
}
</script>

<style lang="scss" scoped>
.order-management {
  padding: 20px;
}

.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;

  .search-input {
    width: 300px;
  }
}

.order-stats {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.stat-item {
  flex: 1;
  background: #fff;
  border-radius: 8px;
  padding: 16px;
  text-align: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);

  .stat-num {
    display: block;
    font-size: 28px;
    font-weight: 700;
    color: #303133;
    margin-bottom: 4px;

    &.pending {
      color: #faad14;
    }

    &.processing {
      color: #4facfe;
    }

    &.completed {
      color: #52c41a;
    }
  }

  .stat-label {
    font-size: 14px;
    color: #909399;
  }
}

.order-table {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.items-text {
  font-size: 13px;
  color: #606266;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}

.order-detail {
  padding: 10px 0;
}

.detail-section {
  margin-bottom: 20px;

  h4 {
    font-size: 14px;
    font-weight: 600;
    color: #303133;
    margin: 0 0 12px;
    padding-bottom: 8px;
    border-bottom: 1px solid #f2f6fc;
  }
}

.detail-row {
  display: flex;
  padding: 8px 0;

  .detail-label {
    width: 80px;
    color: #909399;
    font-size: 14px;
  }

  .amount {
    font-size: 18px;
    font-weight: 600;
    color: #f5576c;
  }
}
</style>