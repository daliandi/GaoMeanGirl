<template>
  <div class="container py-4">
    <!-- 搜索栏 -->
    <div class="row mb-4">
      <div class="col-md-6 mx-auto">
        <div class="input-group">
          <input
            v-model="keyword"
            type="text"
            class="form-control"
            placeholder="搜索商品名称、描述或分类..."
            @keyup.enter="search"
          />
          <div class="input-group-append">
            <button class="btn btn-primary" @click="search">搜索</button>
          </div>
        </div>
      </div>
    </div>

    <!-- 分类筛选 -->
    <div class="d-flex flex-wrap justify-content-center mb-4">
      <button
        class="btn btn-sm m-1"
        :class="activeCategory === '' ? 'btn-primary' : 'btn-outline-primary'"
        @click="filterByCategory('')"
      >全部</button>
      <button
        v-for="cat in categories"
        :key="cat"
        class="btn btn-sm m-1"
        :class="activeCategory === cat ? 'btn-primary' : 'btn-outline-primary'"
        @click="filterByCategory(cat)"
      >{{ cat }}</button>
    </div>

    <!-- 加载状态 -->
    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status">
        <span class="sr-only">加载中...</span>
      </div>
      <p class="mt-2 text-muted">正在加载商品...</p>
    </div>

    <!-- 空状态 -->
    <div v-else-if="products.length === 0" class="text-center py-5">
      <div style="font-size: 4rem;">📦</div>
      <h5 class="mt-3 text-muted">没有找到相关商品</h5>
      <p class="text-muted">试试更换搜索关键词或分类筛选</p>
    </div>

    <!-- 商品列表 -->
    <div v-else>
      <div class="row">
        <div v-for="product in products" :key="product.id" class="col-md-4 mb-4">
          <div class="card h-100 shadow-sm product-card" @click="goToDetail(product.id)">
            <!-- 促销标签 -->
            <div class="position-absolute" style="top: 10px; left: 10px; z-index: 2;">
              <span v-if="product.promotion?.flash" class="badge badge-danger mr-1">限时抢购</span>
              <span v-if="product.promotion?.limited" class="badge badge-warning mr-1">{{ product.promotion.limited }}</span>
              <span v-if="product.promotion?.new" class="badge badge-success mr-1">新品</span>
            </div>
            <!-- 商品图片 -->
            <div class="card-img-top product-image d-flex align-items-center justify-content-center">
              <span style="font-size: 4rem;">{{ product.image }}</span>
            </div>
            <div class="card-body">
              <h6 class="card-title text-truncate" :title="product.name">{{ product.name }}</h6>
              <p class="card-text">
                <span class="badge badge-secondary">{{ product.category }}</span>
              </p>
              <div class="d-flex justify-content-between align-items-center">
                <span class="text-danger font-weight-bold" style="font-size: 1.2rem;">
                  ¥{{ product.price.toFixed(2) }}
                </span>
                <span v-if="product.promotion?.discount" class="badge badge-light text-danger">
                  {{ typeof product.promotion.discount === 'number' ? product.promotion.discount + '%' : product.promotion.discount }}
                </span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 分页 -->
      <nav v-if="totalPages > 1" class="d-flex justify-content-center mt-3">
        <ul class="pagination">
          <li class="page-item" :class="{ disabled: currentPage === 1 }">
            <a class="page-link" href="#" @click.prevent="changePage(currentPage - 1)">上一页</a>
          </li>
          <li
            v-for="p in totalPages"
            :key="p"
            class="page-item"
            :class="{ active: p === currentPage }"
          >
            <a class="page-link" href="#" @click.prevent="changePage(p)">{{ p }}</a>
          </li>
          <li class="page-item" :class="{ disabled: currentPage === totalPages }">
            <a class="page-link" href="#" @click.prevent="changePage(currentPage + 1)">下一页</a>
          </li>
        </ul>
      </nav>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getMockProducts } from '../api/mock'

const router = useRouter()

const categories = ['手机数码', '电脑办公', '家用电器', '服饰鞋包', '食品生鲜', '游戏娱乐']

const products = ref([])
const loading = ref(false)
const keyword = ref('')
const activeCategory = ref('')
const currentPage = ref(1)
const totalPages = ref(1)
const pageSize = 8

async function fetchProducts() {
  loading.value = true
  try {
    const res = await getMockProducts({
      keyword: keyword.value,
      category: activeCategory.value,
      pageNum: currentPage.value,
      pageSize
    })
    if (res.code === 200) {
      products.value = res.data.list
      totalPages.value = res.data.pages
    }
  } catch (e) {
    console.error('Failed to fetch products:', e)
  } finally {
    loading.value = false
  }
}

function search() {
  currentPage.value = 1
  fetchProducts()
}

function filterByCategory(cat) {
  activeCategory.value = cat
  currentPage.value = 1
  fetchProducts()
}

function changePage(page) {
  if (page < 1 || page > totalPages.value) return
  currentPage.value = page
  fetchProducts()
}

function goToDetail(id) {
  router.push(`/product/${id}`)
}

onMounted(() => {
  fetchProducts()
})
</script>

<style scoped>
.product-card {
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
  border: none;
  border-radius: 12px;
  overflow: hidden;
}
.product-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15) !important;
}
.product-image {
  height: 200px;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
}
</style>
