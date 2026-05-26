<template>
    <div class="logo-wrapper">
        <div class="logo">
            <img :src="MenuLogo" class="logo-png" alt="logo" />
            <span class="logo-title">{{ title }}</span>
        </div>
    </div>
</template>
<script setup lang="ts">
import MenuLogo from '@/assets/logo.png'
import { ref } from "vue";

const title = ref("小鸡外卖");

</script>
<style lang="scss" scoped>
.logo-wrapper {
    width: 100%;
    height: 60px;
    background-color: #304156;
    display: flex;
    align-items: center;
    justify-content: flex-start;
    padding: 8px 15px;
    box-sizing: border-box;
}

.logo {
    display: flex;
    align-items: center;
    justify-content: center;
    max-height: 100%;
}

.logo-png {
    max-width: 100%;
    max-height: 44px;
    object-fit: contain;
    border-radius: 4px;
    margin-right: 8px;
}

.logo-title {
    color: #fff;
    font-weight: bold;
    font-size: 16px;
    letter-spacing: 2px;
    white-space: nowrap;
}
</style>