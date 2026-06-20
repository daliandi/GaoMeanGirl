<template>
  <div class="container py-4">
    <!-- 返回按钮 -->
    <button class="btn btn-outline-secondary mb-3" @click="$router.back()">&larr; 返回</button>

    <!-- 加载状态 -->
    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status">
        <span class="sr-only">加载中...</span>
      </div>
      <p class="mt-2 text-muted">正在加载商品详情...</p>
    </div>

    <!-- 商品不存在 -->
    <div v-else-if="!product" class="text-center py-5">
      <div style="font-size: 4rem;">🔍</div>
      <h4 class="mt-3 text-muted">商品不存在</h4>
      <router-link to="/" class="btn btn-primary mt-2">返回首页</router-link>
    </div>

    <!-- 商品详情 -->
    <div v-else class="card shadow-sm">
      <div class="card-body p-4">
        <div class="row">
          <!-- 左侧图片 -->
          <div class="col-md-5 text-center">
            <div class="detail-image d-flex align-items-center justify-content-center rounded">
              <span style="font-size: 8rem;">{{ product.image }}</span>
            </div>
          </div>
          <!-- 右侧信息 -->
          <div class="col-md-7">
            <h2 class="mb-2">{{ product.name }}</h2>
            <span class="badge badge-secondary mb-3">{{ product.category }}</span>

            <!-- 促销标签 -->
            <div class="mb-3">
              <span v-if="product.promotion?.flash" class="badge badge-danger mr-1">限时抢购</span>
              <span v-if="product.promotion?.limited" class="badge badge-warning mr-1">{{ product.promotion.limited }}</span>
              <span v-if="product.promotion?.new" class="badge badge-success mr-1">新品</span>
            </div>

            <h3 class="text-danger mb-3">
              ¥{{ product.price.toFixed(2) }}
              <small v-if="product.promotion?.discount" class="text-muted ml-2">
                <span class="badge badge-light text-danger border">
                  {{ typeof product.promotion.discount === 'number' ? '立减' + product.promotion.discount + '%' : product.promotion.discount }}
                </span>
              </small>
            </h3>

            <hr />

            <h6>商品描述</h6>
            <p class="text-muted">{{ product.description }}</p>

            <div class="mt-4 d-flex flex-wrap" style="gap: 10px;">
              <button class="btn btn-danger btn-lg" @click="buyNow">
                🛒 立即购买
              </button>
              <button class="btn btn-outline-primary btn-lg" @click="addToCartHandler">
                + 加入购物车
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getMockProductById } from '../api/mock'
import { useCartStore } from '../stores/cart'

const route = useRoute()
const router = useRouter()
const cartStore = useCartStore()

const product = ref(null)
const loading = ref(false)

async function fetchProduct() {
  loading.value = true
  try {
    const res = await getMockProductById(route.params.id)
    if (res.code === 200) {
      product.value = res.data
    } else {
      product.value = null
    }
  } catch (e) {
    console.error('Failed to fetch product:', e)
    product.value = null
  } finally {
    loading.value = false
  }
}

function addToCartHandler() {
  cartStore.addToCart({
    id: product.value.id,
    name: product.value.name,
    price: product.value.price,
    image: product.value.image
  })
  alert('已加入购物车！')
}

function buyNow() {
  cartStore.addToCart({
    id: product.value.id,
    name: product.value.name,
    price: product.value.price,
    image: product.value.image
  })
  router.push('/cart')
}

onMounted(() => {
  fetchProduct()
})
</script>

<style scoped>
.detail-image {
  height: 350px;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  border-radius: 16px;
}
</style>
