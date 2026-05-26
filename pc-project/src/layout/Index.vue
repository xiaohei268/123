<template>
    <el-container class="container">
        <el-aside width="220px" class="aside">
            <Menu></Menu>
        </el-aside>
        <el-container>
            <el-header class="header">
                <div class="header-left">
                    <el-breadcrumb separator="/">
                        <el-breadcrumb-item :to="{ path: '/dashboard' }">首页</el-breadcrumb-item>
                        <el-breadcrumb-item>{{ currentPageName }}</el-breadcrumb-item>
                    </el-breadcrumb>
                </div>
                <div class="header-right">
                    <el-button class="notice-btn" circle>
                        <el-badge :value="3" :max="99" class="badge">
                            <el-icon :size="20"><Bell /></el-icon>
                        </el-badge>
                    </el-button>
                    <el-dropdown @command="handleCommand">
                        <div class="user-info">
                            <el-avatar :size="32" class="avatar">
                                <el-icon :size="20"><User /></el-icon>
                            </el-avatar>
                            <span class="username">管理员</span>
                            <el-icon class="arrow"><ArrowDown /></el-icon>
                        </div>
                        <template #dropdown>
                            <el-dropdown-menu>
                                <el-dropdown-item command="profile">
                                    <el-icon><User /></el-icon>个人中心
                                </el-dropdown-item>
                                <el-dropdown-item command="settings">
                                    <el-icon><Setting /></el-icon>系统设置
                                </el-dropdown-item>
                                <el-dropdown-item divided command="logout">
                                    <el-icon><SwitchButton /></el-icon>退出登录
                                </el-dropdown-item>
                            </el-dropdown-menu>
                        </template>
                    </el-dropdown>
                </div>
            </el-header>
            <el-main class="main"><router-view></router-view></el-main>
        </el-container>
    </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { Bell, User, ArrowDown, Setting, SwitchButton } from '@element-plus/icons-vue'
import Menu from './Menu.vue'

const route = useRoute()

const currentPageName = computed(() => {
    const routeMap: Record<string, string> = {
        '/dashboard': '系统首页',
        '/workbench': '工作平台',
        '/statistics': '数据统计',
        '/order': '订单管理',
        '/setmeal': '套餐管理',
        '/dish': '菜品管理',
        '/category': '分类管理',
        '/employee': '员工管理'
    }
    return routeMap[route.path] || ''
})

const handleCommand = (command: string) => {
    console.log('command:', command)
}
</script>

<style lang="scss" scoped>
.container {
    height: 100%;

    .aside {
        background-color: #304156;
    }

    .header {
        background-color: #fff;
        display: flex;
        align-items: center;
        justify-content: space-between;
        padding: 0 20px;
        box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
    }

    .main {
        background-color: #f5f7fa;
        padding: 0;
    }
}

.header-left {
    display: flex;
    align-items: center;
}

.header-right {
    display: flex;
    align-items: center;
    gap: 16px;
}

.notice-btn {
    border: none;
    background: transparent;

    &:hover {
        background: #f5f7fa;
    }

    .badge {
        margin-top: -4px;
    }
}

.user-info {
    display: flex;
    align-items: center;
    gap: 8px;
    cursor: pointer;
    padding: 4px 8px;
    border-radius: 8px;
    transition: background 0.3s;

    &:hover {
        background: #f5f7fa;
    }

    .avatar {
        background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
    }

    .username {
        font-size: 14px;
        color: #303133;
    }

    .arrow {
        font-size: 12px;
        color: #909399;
    }
}
</style>