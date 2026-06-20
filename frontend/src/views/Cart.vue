<template>
  <div class="container py-4">
    <h3 class="mb-4">🛒 我的购物车</h3>

    <!-- 空购物车 -->
    <div v-if="cartStore.items.length === 0" class="text-center py-5">
      <div style="font-size: 5rem;">🛒</div>
      <h4 class="mt-3 text-muted">购物车是空的</h4>
      <p class="text-muted">快去挑选心仪的商品吧！</p>
      <router-link to="/" class="btn btn-primary mt-2">去购物</router-link>
    </div>

    <!-- 购物车列表 -->
    <div v-else>
      <div class="card shadow-sm">
        <div class="card-body p-0">
          <div class="table-responsive">
            <table class="table table-hover mb-0">
              <thead class="thead-light">
                <tr>
                  <th style="width: 80px;">图片</th>
                  <th>商品名称</th>
                  <th>单价</th>
                  <th style="width: 140px;">数量</th>
                  <th>小计</th>
                  <th style="width: 80px;">操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="item in cartStore.items" :key="item.id">
                  <td class="text-center align-middle">
                    <span style="font-size: 2rem;">{{ item.image }}</span>
                  </td>
                  <td class="align-middle font-weight-bold">{{ item.name }}</td>
                  <td class="align-middle text-danger">¥{{ item.price.toFixed(2) }}</td>
                  <td class="align-middle">
                    <div class="input-group input-group-sm">
                      <div class="input-group-prepend">
                        <button
                          class="btn btn-outline-secondary"
                          @click="decreaseQty(item)"
                          :disabled="item.quantity <= 1"
                        >-</button>
                      </div>
                      <input
                        type="text"
                        class="form-control text-center"
                        :value="item.quantity"
                        readonly
                        style="max-width: 50px;"
                      />
                      <div class="input-group-append">
                        <button
                          class="btn btn-outline-secondary"
                          @click="increaseQty(item)"
                        >+</button>
                      </div>
                    </div>
                  </td>
                  <td class="align-middle text-danger font-weight-bold">
                    ¥{{ (item.price * item.quantity).toFixed(2) }}
                  </td>
                  <td class="align-middle text-center">
                    <button class="btn btn-outline-danger btn-sm" @click="removeItem(item.id)">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- 底部操作栏 -->
      <div class="card shadow-sm mt-3">
        <div class="card-body">
          <div class="d-flex justify-content-between align-items-center flex-wrap">
            <div>
              <button class="btn btn-outline-warning mr-2" @click="handleClear">清空购物车</button>
            </div>
            <div class="text-right">
              <p class="mb-1">
                共 <strong>{{ cartStore.totalCount }}</strong> 件商品
              </p>
              <h4 class="text-danger mb-2">
                合计：¥{{ cartStore.totalPrice.toFixed(2) }}
              </h4>
              <button class="btn btn-danger btn-lg" @click="handleCheckout" :disabled="checkingOut">
                <span v-if="checkingOut" class="spinner-border spinner-border-sm mr-2"></span>
                {{ checkingOut ? '提交中...' : '去结算' }}
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useCartStore } from '../stores/cart'
import { createOrder } from '../api/orders'

const router = useRouter()
const cartStore = useCartStore()
const checkingOut = ref(false)

function increaseQty(item) {
  cartStore.updateQuantity(item.id, item.quantity + 1)
}

function decreaseQty(item) {
  if (item.quantity > 1) {
    cartStore.updateQuantity(item.id, item.quantity - 1)
  }
}

function removeItem(id) {
  cartStore.removeFromCart(id)
}

function handleClear() {
  if (confirm('确定要清空购物车吗？')) {
    cartStore.clearCart()
  }
}

async function handleCheckout() {
  checkingOut.value = true
  try {
    const orderData = {
      items: cartStore.items.map(item => ({
        id: item.id,
        name: item.name,
        price: item.price,
        quantity: item.quantity
      })),
      total: cartStore.totalPrice
    }
    const res = await createOrder(orderData)
    cartStore.clearCart()
    router.push({
      path: '/order-success',
      query: { orderId: res.data?.orderId || res.data?.id || 'ORD' + Date.now() }
    })
  } catch (e) {
    alert('下单失败：' + (e?.message || '请稍后重试'))
  } finally {
    checkingOut.value = false
  }
}
</script>
