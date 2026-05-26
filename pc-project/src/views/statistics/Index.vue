<template>
  <div class="statistics">
    <div class="stats-overview">
      <div class="overview-card">
        <div class="overview-icon revenue">
          <el-icon><TrendCharts /></el-icon>
        </div>
        <div class="overview-info">
          <p class="overview-value">¥{{ monthlyRevenue }}</p>
          <p class="overview-label">本月营收</p>
          <p class="overview-change positive">↑ 12.5%</p>
        </div>
      </div>
      <div class="overview-card">
        <div class="overview-icon orders">
          <el-icon><DataAnalysis /></el-icon>
        </div>
        <div class="overview-info">
          <p class="overview-value">{{ monthlyOrders }}</p>
          <p class="overview-label">本月订单</p>
          <p class="overview-change positive">↑ 8.3%</p>
        </div>
      </div>
      <div class="overview-card">
        <div class="overview-icon avg-order">
          <el-icon><Money /></el-icon>
        </div>
        <div class="overview-info">
          <p class="overview-value">¥{{ avgOrderValue }}</p>
          <p class="overview-label">客单价</p>
          <p class="overview-change negative">↓ 2.1%</p>
        </div>
      </div>
    </div>

    <div class="charts-row">
      <div class="chart-card large">
        <h3 class="card-title">营收趋势</h3>
        <div class="line-chart">
          <svg viewBox="0 0 600 200" class="chart-svg">
            <defs>
              <linearGradient id="lineGradient" x1="0%" y1="0%" x2="0%" y2="100%">
                <stop offset="0%" style="stop-color:#4facfe;stop-opacity:0.3" />
                <stop offset="100%" style="stop-color:#4facfe;stop-opacity:0" />
              </linearGradient>
            </defs>
            <path :d="areaPath" fill="url(#lineGradient)" />
            <path :d="linePath" fill="none" stroke="#4facfe" stroke-width="3" />
            <circle v-for="(point, index) in linePoints" :key="index"
              :cx="point.x" :cy="point.y" r="5" fill="#fff" stroke="#4facfe" stroke-width="2" />
          </svg>
          <div class="chart-labels">
            <span v-for="month in months" :key="month">{{ month }}</span>
          </div>
        </div>
      </div>

      <div class="chart-card">
        <h3 class="card-title">销售占比</h3>
        <div class="pie-chart">
          <svg viewBox="0 0 200 200" class="pie-svg">
            <circle v-for="(segment, index) in pieSegments" :key="index"
              :cx="100" :cy="100" :r="70"
              :fill="segment.color"
              :stroke="segment.color"
              stroke-width="2"
              :stroke-dasharray="segment.dashArray"
              :stroke-dashoffset="segment.dashOffset"
              transform="rotate(-90 100 100)" />
          </svg>
          <div class="pie-center">
            <span class="pie-total">{{ totalSales }}</span>
            <span class="pie-label">总销售额</span>
          </div>
        </div>
        <div class="pie-legend">
          <div v-for="(item, index) in salesCategories" :key="index" class="legend-item">
            <span class="legend-color" :style="{ background: item.color }"></span>
            <span class="legend-name">{{ item.name }}</span>
            <span class="legend-value">{{ item.value }}%</span>
          </div>
        </div>
      </div>
    </div>

    <div class="bottom-row">
      <div class="chart-card">
        <h3 class="card-title">时段订单分布</h3>
        <div class="time-distribution">
          <div v-for="(item, index) in timeDistribution" :key="index" class="time-bar-item">
            <div class="time-bar-container">
              <div class="time-bar-fill" :style="{ height: item.value + '%', background: item.color }"></div>
            </div>
            <span class="time-label">{{ item.time }}</span>
          </div>
        </div>
      </div>

      <div class="chart-card">
        <h3 class="card-title">客户评价统计</h3>
        <div class="rating-stats">
          <div class="rating-circle">
            <div class="rating-score">{{ avgRating }}</div>
            <div class="rating-label">平均评分</div>
          </div>
          <div class="rating-breakdown">
            <div v-for="(item, index) in ratingBreakdown" :key="index" class="rating-item">
              <span class="rating-stars">{{ '★'.repeat(item.stars) }}</span>
              <div class="rating-bar">
                <div class="rating-fill" :style="{ width: item.percent + '%' }"></div>
              </div>
              <span class="rating-percent">{{ item.percent }}%</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { TrendCharts, DataAnalysis, Money } from '@element-plus/icons-vue'

const monthlyRevenue = ref(126800)
const monthlyOrders = ref(3520)
const avgOrderValue = ref(36)

const months = ['1月', '2月', '3月', '4月', '5月', '6月']
const revenueData = [65, 78, 82, 75, 90, 100]

const linePoints = computed(() => {
  const width = 600
  const height = 180
  const padding = 40
  const stepX = (width - padding * 2) / (revenueData.length - 1)
  const maxValue = Math.max(...revenueData)
  
  return revenueData.map((value, index) => ({
    x: padding + index * stepX,
    y: height - padding - (value / maxValue) * (height - padding * 2)
  }))
})

const linePath = computed(() => {
  if (linePoints.value.length === 0) return ''
  return linePoints.value.map((point, index) => 
    `${index === 0 ? 'M' : 'L'} ${point.x} ${point.y}`
  ).join(' ')
})

const areaPath = computed(() => {
  if (linePoints.value.length === 0) return ''
  const points = linePoints.value
  const lastPoint = points[points.length - 1]
  const firstPoint = points[0]
  return `${linePath.value} L ${lastPoint.x} 180 L ${firstPoint.x} 180 Z`
})

const salesCategories = ref([
  { name: '炸鸡套餐', value: 35, color: '#4facfe' },
  { name: '米饭套餐', value: 28, color: '#667eea' },
  { name: '特色菜品', value: 22, color: '#f093fb' },
  { name: '饮品甜点', value: 15, color: '#43e97b' }
])

const totalSales = computed(() => salesCategories.value.reduce((sum, item) => sum + item.value, 0))

const pieSegments = computed(() => {
  const circumference = 2 * Math.PI * 70
  let offset = 0
  
  return salesCategories.value.map(item => {
    const dashArray = `${(item.value / totalSales.value) * circumference} ${circumference}`
    const dashOffset = -offset
    offset += (item.value / totalSales.value) * circumference
    return {
      color: item.color,
      dashArray,
      dashOffset
    }
  })
})

const timeDistribution = ref([
  { time: '09:00', value: 15, color: '#4facfe' },
  { time: '12:00', value: 85, color: '#667eea' },
  { time: '15:00', value: 35, color: '#f093fb' },
  { time: '18:00', value: 95, color: '#43e97b' },
  { time: '21:00', value: 60, color: '#fa709a' },
  { time: '24:00', value: 20, color: '#fee140' }
])

const avgRating = ref(4.8)
const ratingBreakdown = ref([
  { stars: 5, percent: 72 },
  { stars: 4, percent: 20 },
  { stars: 3, percent: 6 },
  { stars: 2, percent: 1 },
  { stars: 1, percent: 1 }
])
</script>

<style lang="scss" scoped>
.statistics {
  padding: 20px;
}

.stats-overview {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.overview-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.overview-icon {
  width: 60px;
  height: 60px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
  font-size: 28px;
  color: #fff;

  &.revenue {
    background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  }

  &.orders {
    background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  }

  &.avg-order {
    background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  }
}

.overview-info {
  .overview-value {
    font-size: 32px;
    font-weight: 700;
    color: #303133;
    margin: 0;
  }

  .overview-label {
    font-size: 14px;
    color: #909399;
    margin: 4px 0;
  }

  .overview-change {
    font-size: 12px;
    font-weight: 500;

    &.positive {
      color: #52c41a;
    }

    &.negative {
      color: #f5576c;
    }
  }
}

.charts-row {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 20px;
  margin-bottom: 20px;
}

.bottom-row {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.chart-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);

  &.large {
    grid-column: span 2;
  }
}

.card-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin: 0 0 20px;
}

.line-chart {
  position: relative;
  height: 220px;
}

.chart-svg {
  width: 100%;
  height: 200px;
}

.chart-labels {
  display: flex;
  justify-content: space-between;
  padding: 0 20px;
  margin-top: 8px;

  span {
    font-size: 12px;
    color: #909399;
  }
}

.pie-chart {
  position: relative;
  width: 200px;
  height: 200px;
  margin: 0 auto;
}

.pie-svg {
  width: 100%;
  height: 100%;
}

.pie-center {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  text-align: center;

  .pie-total {
    display: block;
    font-size: 24px;
    font-weight: 700;
    color: #303133;
  }

  .pie-label {
    font-size: 12px;
    color: #909399;
  }
}

.pie-legend {
  margin-top: 20px;
}

.legend-item {
  display: flex;
  align-items: center;
  padding: 8px 0;

  .legend-color {
    width: 12px;
    height: 12px;
    border-radius: 3px;
    margin-right: 8px;
  }

  .legend-name {
    flex: 1;
    font-size: 13px;
    color: #606266;
  }

  .legend-value {
    font-size: 13px;
    font-weight: 500;
    color: #303133;
  }
}

.time-distribution {
  display: flex;
  justify-content: space-around;
  align-items: flex-end;
  height: 160px;
  padding-top: 20px;
}

.time-bar-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 60px;
}

.time-bar-container {
  width: 40px;
  height: 120px;
  background: #f5f7fa;
  border-radius: 8px;
  display: flex;
  align-items: flex-end;
  overflow: hidden;
}

.time-bar-fill {
  width: 100%;
  border-radius: 8px;
  transition: height 0.3s ease;
}

.time-label {
  font-size: 12px;
  color: #909399;
  margin-top: 8px;
}

.rating-stats {
  display: flex;
  align-items: center;
  gap: 40px;
}

.rating-circle {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #fff;

  .rating-score {
    font-size: 36px;
    font-weight: 700;
  }

  .rating-label {
    font-size: 12px;
    opacity: 0.9;
  }
}

.rating-breakdown {
  flex: 1;
}

.rating-item {
  display: flex;
  align-items: center;
  padding: 8px 0;

  .rating-stars {
    width: 60px;
    font-size: 14px;
    color: #ffd700;
  }

  .rating-bar {
    flex: 1;
    height: 8px;
    background: #f0f0f0;
    border-radius: 4px;
    margin: 0 12px;
    overflow: hidden;

    .rating-fill {
      height: 100%;
      background: linear-gradient(90deg, #4facfe 0%, #00f2fe 100%);
      border-radius: 4px;
    }
  }

  .rating-percent {
    font-size: 12px;
    color: #606266;
    width: 30px;
    text-align: right;
  }
}
</style>