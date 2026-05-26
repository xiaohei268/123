<template>
  <div class="dashboard">
    <div class="carousel-section">
      <el-carousel height="400px" indicator-position="outside" trigger="click">
        <el-carousel-item v-for="(banner, index) in banners" :key="index">
          <div class="banner" :style="{ background: banner.bg }">
            <div class="banner-content">
              <h2 class="banner-title">{{ banner.title }}</h2>
              <p class="banner-subtitle">{{ banner.subtitle }}</p>
              <el-button type="primary" size="large" round>{{ banner.btnText }}</el-button>
            </div>
            <div class="banner-image">
              <img :src="banner.image" :alt="banner.title" />
            </div>
          </div>
        </el-carousel-item>
      </el-carousel>
    </div>

    <div class="ranking-section">
      <div class="section-header">
        <h2 class="section-title">
          <el-icon class="title-icon"><KnifeFork /></el-icon>
          菜品销量排行榜
        </h2>
        <span class="section-desc">根据本月销量统计</span>
      </div>
      <div class="ranking-grid">
        <div v-for="(item, index) in topDishes" :key="index" class="ranking-card" :class="'rank-' + (index + 1)">
          <div class="rank-badge">
            <span class="rank-number">{{ index + 1 }}</span>
          </div>
          <div class="dish-info">
            <h4 class="dish-name">{{ item.name }}</h4>
            <p class="dish-sales">已售 {{ item.count }} 份</p>
          </div>
          <div class="dish-price">¥{{ item.price }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { KnifeFork } from '@element-plus/icons-vue'

const banners = ref([
  {
    title: '新品上市',
    subtitle: '招牌炸鸡套餐限时优惠中',
    btnText: '立即抢购',
    bg: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
    image: 'https://images.unsplash.com/photo-1626645738196-c2a7c87a8f58?w=400&h=300&fit=crop'
  },
  {
    title: '满减活动',
    subtitle: '订单满50元减10元',
    btnText: '查看详情',
    bg: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)',
    image: 'https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=400&h=300&fit=crop'
  },
  {
    title: '会员专享',
    subtitle: '新用户注册即送优惠券',
    btnText: '加入我们',
    bg: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)',
    image: 'https://images.unsplash.com/photo-1567620905732-2d1ec7ab7445?w=400&h=300&fit=crop'
  }
])

const topDishes = ref([
  { name: '招牌炸鸡套餐', count: 328, price: 38 },
  { name: '红烧肉盖饭', count: 286, price: 32 },
  { name: '酸菜鱼', count: 245, price: 45 },
  { name: '麻辣香锅', count: 218, price: 42 },
  { name: '牛肉拉面', count: 196, price: 28 }
])
</script>

<style lang="scss" scoped>
.dashboard {
  padding: 20px;
  background: #f5f7fa;
  min-height: calc(100vh - 60px);
}

.carousel-section {
  margin-bottom: 30px;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);

  :deep(.el-carousel__button) {
    width: 10px;
    height: 10px;
    border-radius: 50%;
  }
}

.banner {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 60px;
  color: #fff;
}

.banner-content {
  flex: 1;

  .banner-title {
    font-size: 42px;
    font-weight: 700;
    margin: 0 0 16px;
    text-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
  }

  .banner-subtitle {
    font-size: 18px;
    margin: 0 0 24px;
    opacity: 0.9;
  }
}

.banner-image {
  flex: 1;
  display: flex;
  justify-content: flex-end;

  img {
    width: 320px;
    height: 280px;
    object-fit: cover;
    border-radius: 16px;
    box-shadow: 0 8px 32px rgba(0, 0, 0, 0.3);
  }
}

.ranking-section {
  background: #fff;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 2px solid #f2f6fc;

  .section-title {
    display: flex;
    align-items: center;
    font-size: 20px;
    font-weight: 600;
    color: #303133;
    margin: 0;

    .title-icon {
      margin-right: 10px;
      color: #4facfe;
      font-size: 24px;
    }
  }

  .section-desc {
    font-size: 14px;
    color: #909399;
  }
}

.ranking-grid {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 16px;
}

.ranking-card {
  position: relative;
  background: #f8f9fb;
  border-radius: 12px;
  padding: 20px 16px;
  text-align: center;
  transition: all 0.3s ease;
  cursor: pointer;

  &:hover {
    transform: translateY(-4px);
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
  }

  &.rank-1 {
    background: linear-gradient(135deg, #fff9e6 0%, #fff3cc 100%);
    border: 2px solid #ffd700;
  }

  &.rank-2 {
    background: linear-gradient(135deg, #f5f5f5 0%, #e8e8e8 100%);
    border: 2px solid #c0c0c0;
  }

  &.rank-3 {
    background: linear-gradient(135deg, #fff5e6 0%, #ffebcc 100%);
    border: 2px solid #cd7f32;
  }
}

.rank-badge {
  width: 40px;
  height: 40px;
  margin: 0 auto 12px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  box-shadow: 0 4px 12px rgba(79, 172, 254, 0.4);

  .rank-1 & {
    background: linear-gradient(135deg, #ffd700 0%, #ff8c00 100%);
    box-shadow: 0 4px 12px rgba(255, 215, 0, 0.5);
  }

  .rank-2 & {
    background: linear-gradient(135deg, #c0c0c0 0%, #a8a8a8 100%);
  }

  .rank-3 & {
    background: linear-gradient(135deg, #cd7f32 0%, #b87333 100%);
  }

  .rank-number {
    font-size: 18px;
    font-weight: 700;
    color: #fff;
  }
}

.dish-info {
  margin-bottom: 8px;

  .dish-name {
    font-size: 15px;
    font-weight: 600;
    color: #303133;
    margin: 0 0 4px;
  }

  .dish-sales {
    font-size: 12px;
    color: #909399;
    margin: 0;
  }
}

.dish-price {
  font-size: 20px;
  font-weight: 700;
  color: #f5576c;
}
</style>