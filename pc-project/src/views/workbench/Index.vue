<template>
  <div class="workbench">
    <div class="task-board">
      <div class="column">
        <div class="column-header todo">
          <el-icon class="column-icon"><CirclePlus /></el-icon>
          <span class="column-title">待办事项</span>
          <span class="column-count">{{ todoTasks.length }}</span>
        </div>
        <div class="task-list">
          <div v-for="task in todoTasks" :key="task.id" class="task-card">
            <div class="task-header">
              <el-checkbox v-model="task.completed" @change="toggleTask(task)" />
              <span class="task-title">{{ task.title }}</span>
            </div>
            <p class="task-desc">{{ task.desc }}</p>
            <div class="task-footer">
              <span class="task-priority" :class="task.priority">{{ task.priority }}</span>
              <span class="task-time">{{ task.time }}</span>
            </div>
          </div>
        </div>
      </div>

      <div class="column">
        <div class="column-header progress">
          <el-icon class="column-icon"><Timer /></el-icon>
          <span class="column-title">进行中</span>
          <span class="column-count">{{ progressTasks.length }}</span>
        </div>
        <div class="task-list">
          <div v-for="task in progressTasks" :key="task.id" class="task-card">
            <div class="task-header">
              <el-checkbox v-model="task.completed" @change="toggleTask(task)" />
              <span class="task-title">{{ task.title }}</span>
            </div>
            <div class="progress-bar">
              <div class="progress-fill" :style="{ width: task.progress + '%' }"></div>
            </div>
            <span class="progress-text">{{ task.progress }}%</span>
            <div class="task-footer">
              <span class="task-priority" :class="task.priority">{{ task.priority }}</span>
              <span class="task-time">{{ task.time }}</span>
            </div>
          </div>
        </div>
      </div>

      <div class="column">
        <div class="column-header done">
          <el-icon class="column-icon"><CircleCheckFilled /></el-icon>
          <span class="column-title">已完成</span>
          <span class="column-count">{{ doneTasks.length }}</span>
        </div>
        <div class="task-list">
          <div v-for="task in doneTasks" :key="task.id" class="task-card done-card">
            <div class="task-header">
              <el-checkbox v-model="task.completed" checked disabled />
              <span class="task-title">{{ task.title }}</span>
            </div>
            <p class="task-desc">{{ task.desc }}</p>
            <div class="task-footer">
              <span class="task-time">{{ task.time }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { CirclePlus, Timer, CircleCheckFilled } from '@element-plus/icons-vue'

interface Task {
  id: number
  title: string
  desc: string
  priority: string
  time: string
  completed: boolean
  progress?: number
}

const allTasks = ref<Task[]>([
  { id: 1, title: '审核新菜品', desc: '审核厨房提交的5道新菜品', priority: 'high', time: '今天', completed: false },
  { id: 2, title: '更新菜单价格', desc: '根据原材料价格调整菜品售价', priority: 'medium', time: '今天', completed: false },
  { id: 3, title: '员工排班表', desc: '制作下周员工排班表', priority: 'high', time: '明天', completed: false },
  { id: 4, title: '盘点库存', desc: '核对仓库原材料库存', priority: 'low', time: '本周', completed: false },
  { id: 5, title: '客户反馈整理', desc: '整理本周客户好评和建议', priority: 'medium', time: '今天', completed: false, progress: 60 },
  { id: 6, title: '营销活动策划', desc: '策划端午节促销活动', priority: 'high', time: '本周', completed: false, progress: 30 },
  { id: 7, title: '设备维护', desc: '安排厨房设备定期维护', priority: 'medium', time: '今天', completed: false, progress: 80 },
  { id: 8, title: '清洁检查', desc: '完成餐厅卫生检查', priority: 'low', time: '昨天', completed: true },
  { id: 9, title: '员工培训', desc: '完成新员工入职培训', priority: 'high', time: '昨天', completed: true },
  { id: 10, title: '供应商对账', desc: '完成本月供应商对账', priority: 'medium', time: '前天', completed: true }
])

const todoTasks = computed(() => allTasks.value.filter(t => !t.completed && !t.progress))
const progressTasks = computed(() => allTasks.value.filter(t => !t.completed && t.progress))
const doneTasks = computed(() => allTasks.value.filter(t => t.completed))

const toggleTask = (task: Task) => {
  task.completed = !task.completed
}
</script>

<style lang="scss" scoped>
.workbench {
  padding: 20px;
}

.task-board {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.column {
  background: #f5f7fa;
  border-radius: 12px;
  padding: 16px;
}

.column-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 2px solid;

  &.todo {
    border-color: #4facfe;
    .column-icon {
      color: #4facfe;
    }
  }

  &.progress {
    border-color: #ff9800;
    .column-icon {
      color: #ff9800;
    }
  }

  &.done {
    border-color: #4caf50;
    .column-icon {
      color: #4caf50;
    }
  }

  .column-icon {
    font-size: 18px;
    margin-right: 8px;
  }

  .column-title {
    flex: 1;
    font-size: 16px;
    font-weight: 600;
    color: #303133;
  }

  .column-count {
    background: rgba(0, 0, 0, 0.1);
    color: #606266;
    font-size: 12px;
    padding: 2px 8px;
    border-radius: 10px;
  }
}

.task-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.task-card {
  background: #fff;
  border-radius: 8px;
  padding: 14px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  transition: all 0.2s ease;

  &:hover {
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    transform: translateY(-2px);
  }

  &.done-card {
    opacity: 0.7;
  }
}

.task-header {
  display: flex;
  align-items: center;
  margin-bottom: 8px;

  .task-title {
    flex: 1;
    font-size: 14px;
    font-weight: 500;
    color: #303133;
    margin-left: 8px;
  }
}

.task-desc {
  font-size: 13px;
  color: #909399;
  margin: 0 0 10px;
  line-height: 1.4;
}

.progress-bar {
  height: 6px;
  background: #f0f0f0;
  border-radius: 3px;
  margin-bottom: 8px;
  overflow: hidden;

  .progress-fill {
    height: 100%;
    background: linear-gradient(90deg, #ff9800 0%, #ffc107 100%);
    border-radius: 3px;
    transition: width 0.3s ease;
  }
}

.progress-text {
  font-size: 12px;
  color: #ff9800;
  font-weight: 500;
}

.task-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.task-priority {
  font-size: 11px;
  padding: 2px 6px;
  border-radius: 4px;

  &.high {
    background: #fff2e8;
    color: #ff6b35;
  }

  &.medium {
    background: #fffbe6;
    color: #faad14;
  }

  &.low {
    background: #f6ffed;
    color: #52c41a;
  }
}

.task-time {
  font-size: 12px;
  color: #c0c4cc;
}
</style>