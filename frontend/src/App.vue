<template>
  <div id="app-wrapper" class="d-flex flex-column min-vh-100">
    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <div class="container">
        <router-link class="navbar-brand" to="/">🛒 电商购物平台</router-link>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav">
          <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
          <ul class="navbar-nav mr-auto">
            <li class="nav-item">
              <router-link class="nav-link" to="/">首页</router-link>
            </li>
            <li class="nav-item">
              <router-link class="nav-link" to="/cart">
                购物车
                <span v-if="cartStore.totalCount > 0" class="badge badge-pill badge-warning ml-1">{{ cartStore.totalCount }}</span>
              </router-link>
            </li>
            <li class="nav-item">
              <router-link class="nav-link" to="/orders">我的订单</router-link>
            </li>
          </ul>
          <ul class="navbar-nav">
            <li v-if="!userStore.isLoggedIn" class="nav-item">
              <router-link class="nav-link" to="/login">登录</router-link>
            </li>
            <li v-else class="nav-item dropdown">
              <span class="nav-link dropdown-toggle" data-toggle="dropdown" style="cursor:pointer">
                👤 {{ userStore.user?.username }}
              </span>
              <div class="dropdown-menu dropdown-menu-right">
                <a class="dropdown-item" href="#" @click.prevent="handleLogout">退出登录</a>
              </div>
            </li>
          </ul>
        </div>
      </div>
    </nav>

    <!-- Main Content -->
    <main class="flex-fill">
      <router-view />
    </main>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center py-3 mt-4">
      <p class="mb-0">&copy; 2024 电商购物平台 - Vue 3 电商项目</p>
    </footer>
  </div>
</template>

<script setup>
import { useUserStore } from './stores/user'
import { useCartStore } from './stores/cart'
import { useRouter } from 'vue-router'

const userStore = useUserStore()
const cartStore = useCartStore()
const router = useRouter()

userStore.restoreSession()

function handleLogout() {
  userStore.logout()
  router.push('/')
}
</script>

<style>
body {
  background-color: #f5f5f5;
}
#app-wrapper {
  font-family: 'Helvetica Neue', Helvetica, Arial, 'Microsoft YaHei', sans-serif;
}
.navbar-brand {
  font-weight: bold;
  font-size: 1.3rem;
}
footer p {
  font-size: 0.85rem;
  opacity: 0.8;
}
</style>
