<template>
  <div class="container py-5">
    <div class="row justify-content-center">
      <div class="col-md-6 text-center">
        <div class="card shadow-sm">
          <div class="card-body p-5">
            <!-- 成功图标 -->
            <div class="mb-4">
              <svg width="80" height="80" viewBox="0 0 80 80" fill="none" xmlns="http://www.w3.org/2000/svg">
                <circle cx="40" cy="40" r="38" stroke="#28a745" stroke-width="4" fill="#d4edda" />
                <path d="M25 42L35 52L55 30" stroke="#28a745" stroke-width="4" stroke-linecap="round" stroke-linejoin="round" />
              </svg>
            </div>

            <h3 class="text-success mb-3">下单成功！</h3>
            <p class="text-muted">感谢您的购买，订单已提交处理。</p>

            <div v-if="orderId" class="alert alert-light border my-4">
              <small class="text-muted">订单编号</small>
              <h5 class="mb-0 font-weight-bold">{{ orderId }}</h5>
            </div>

            <div class="mt-4 d-flex justify-content-center flex-wrap" style="gap: 10px;">
              <router-link to="/" class="btn btn-primary">继续购物</router-link>
              <router-link to="/orders" class="btn btn-outline-primary">查看订单</router-link>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const orderId = computed(() => route.query.orderId || '')
</script>
