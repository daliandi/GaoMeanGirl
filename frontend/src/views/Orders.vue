<template>
  <div class="container py-4">
    <h3 class="mb-4">📋 我的订单</h3>

    <!-- 加载状态 -->
    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status">
        <span class="sr-only">加载中...</span>
      </div>
      <p class="mt-2 text-muted">正在加载订单...</p>
    </div>

    <!-- 空状态 -->
    <div v-else-if="orders.length === 0" class="text-center py-5">
      <div style="font-size: 5rem;">📭</div>
      <h4 class="mt-3 text-muted">暂无订单</h4>
      <p class="text-muted">快去下单吧！</p>
      <router-link to="/" class="btn btn-primary mt-2">去购物</router-link>
    </div>

    <!-- 订单列表 -->
    <div v-else class="card shadow-sm">
      <div class="card-body p-0">
        <div class="table-responsive">
          <table class="table table-hover mb-0">
            <thead class="thead-light">
              <tr>
                <th>订单号</th>
                <th>商品</th>
                <th>总金额</th>
                <th>状态</th>
                <th>时间</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="order in orders" :key="order.id">
                <td class="align-middle font-weight-bold">{{ order.orderNo || order.id }}</td>
                <td class="align-middle">
                  <span v-if="order.items && order.items.length > 0">
                    <span v-for="(item, idx) in order.items.slice(0, 2)" :key="idx">
                      {{ item.name }}<span v-if="idx < Math.min(order.items.length, 2) - 1">、</span>
                    </span>
                    <span v-if="order.items.length > 2" class="text-muted"> 等{{ order.items.length }}件</span>
                  </span>
                  <span v-else class="text-muted">-</span>
                </td>
                <td class="align-middle text-danger font-weight-bold">
                  ¥{{ (order.total || 0).toFixed(2) }}
                </td>
                <td class="align-middle">
                  <span
                    class="badge"
                    :class="statusClass(order.status)"
                  >{{ order.status || '待处理' }}</span>
                </td>
                <td class="align-middle text-muted">
                  {{ formatTime(order.createTime || order.createdAt || order.time) }}
                </td>
                <td class="align-middle">
                  <button class="btn btn-outline-primary btn-sm">查看详情</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getOrders } from '../api/orders'

const orders = ref([])
const loading = ref(false)

async function fetchOrders() {
  loading.value = true
  try {
    const res = await getOrders()
    if (res.code === 200) {
      orders.value = res.data || []
    } else if (Array.isArray(res.data)) {
      orders.value = res.data
    } else if (Array.isArray(res)) {
      orders.value = res
    } else {
      orders.value = []
    }
  } catch (e) {
    console.error('Failed to fetch orders:', e)
    orders.value = []
  } finally {
    loading.value = false
  }
}

function statusClass(status) {
  if (!status) return 'badge-secondary'
  const s = status.toString()
  if (s.includes('已发货') || s.includes('shipped')) return 'badge-info'
  if (s.includes('已完成') || s.includes('completed') || s.includes('done')) return 'badge-success'
  if (s.includes('已取消') || s.includes('cancelled')) return 'badge-secondary'
  if (s.includes('待支付') || s.includes('pending')) return 'badge-warning'
  return 'badge-primary'
}

function formatTime(time) {
  if (!time) return '-'
  try {
    const d = new Date(time)
    if (isNaN(d.getTime())) return time
    return d.toLocaleString('zh-CN')
  } catch {
    return time
  }
}

onMounted(() => {
  fetchOrders()
})
</script>
