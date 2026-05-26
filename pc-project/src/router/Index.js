import { createRouter, createWebHistory } from "vue-router";
// import Layout from '@/components/HelloWorld.vue'
import Layout from "@/layout/Index.vue";
// 路由配置

const routes = [
  {
    path: "/",
    component: Layout,
    redirect: "/dashboard",
    children: [
      {
        path: "/dashboard",
        component: () => import("@/views/dashboard/Index.vue"),
        name: "dashboard",
        meta: {
          title: "系统首页",
          icon: "HomeFilled",
        },
      },
      {
        path: "/workbench",
        component: () => import("@/views/workbench/Index.vue"),
        meta: {
          title: "工作平台",
          icon: "Operation",
        },
      },
      {
        path: "/statistics",
        component: () => import("@/views/statistics/Index.vue"),
        meta: {
          title: "数据统计",
          icon: "Histogram",
        },
      },
      {
        path: "/order",
        component: () => import("@/views/order/Index.vue"),
        meta: {
          title: "订单管理",
          icon: "DocumentCopy",
        },
      },
      {
        path: "/setmeal",
        component: () => import("@/views/setmeal/Index.vue"),
        meta: {
          title: "套餐管理",
          icon: "Handbag",
        },
      },
      {
        path: "/dish",
        component: () => import("@/views/dish/Index.vue"),
        meta: {
          title: "菜品管理",
          icon: "KnifeFork",
        },
      },
      {
        path: "/category",
        component: () => import("@/views/category/Index.vue"),
        meta: {
          title: "分类管理",
          icon: "Menu",
        },
      },
      {
        path: "/employee",
        component: () => import("@/views/employee/Index.vue"),
        meta: {
          title: "员工管理",
          icon: "User",
        },
      },
    ],
  },
];
// 创建路由实例
const router = createRouter({
  history: createWebHistory(),
  routes,
});
// 导出路由实例
export default router;