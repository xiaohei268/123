import { createApp } from "vue";
import "./style.css";
import App from "./App.vue";

//引入路由
import router from "./router/Index";
//引入ElementPlus
import ElementPlus from "element-plus";
//引入ElementPlus样式
import "element-plus/dist/index.css";
//引入ElementPlus图标
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
//引入axios配置
import request from "./utils/request"

//创建Vue实例
const app = createApp(App);
//挂载路由
app.use(router).use(ElementPlus);
//挂载axios
app.config.globalProperties.$request = request;

//将request和ElMessage挂载到window对象，方便组件中使用
window.$request = request;

app.mount("#app");

//全局注册图标组件
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component);
}