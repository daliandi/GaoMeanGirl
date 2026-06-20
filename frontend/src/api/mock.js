const mockProducts = [
  // 手机数码
  { id: 1, name: 'iPhone 15 Pro Max', category: '手机数码', price: 8999, image: '📱', description: 'Apple最新旗舰手机，A17 Pro芯片，钛金属设计，4800万像素主摄', promotion: { discount: 200, flash: true, limited: '最后50件' } },
  { id: 2, name: '华为 Mate 60 Pro', category: '手机数码', price: 6999, image: '📲', description: '麒麟9000S芯片，卫星通话，超强影像系统', promotion: { new: true, discount: 300 } },
  { id: 3, name: '小米14 Ultra', category: '手机数码', price: 5999, image: '🤳', description: '徕卡光学镜头，骁龙8 Gen 3，120W快充', promotion: { flash: true, discount: 450 } },
  { id: 4, name: 'OPPO Find X7', category: '手机数码', price: 4599, image: '💻', description: '哈苏影像，天玑9300，超光影引擎', promotion: { discount: 10 } },

  // 电脑办公
  { id: 5, name: 'MacBook Pro 16"', category: '电脑办公', price: 14999, image: '💻', description: 'M3 Pro芯片，18GB内存，Liquid Retina XDR显示屏', promotion: { discount: 10 } },
  { id: 6, name: 'ThinkPad X1 Carbon', category: '电脑办公', price: 9999, image: '⌨️', description: '第13代酷睿i7，14英寸2.8K OLED，轻薄商务本', promotion: { limited: '限量抢购', discount: 50 } },
  { id: 7, name: 'iPad Pro M4', category: '电脑办公', price: 6799, image: '📋', description: 'M4芯片，超XDR显示屏，Apple Pencil Pro支持', promotion: { discount: 10 } },
  { id: 8, name: '华为 MatePad Pro', category: '电脑办公', price: 4299, image: '🖊️', description: '13.2英寸OLED柔性屏，天生会画，鸿蒙生产力', promotion: { discount: 10 } },

  // 家用电器
  { id: 9, name: '戴森V15吸尘器', category: '家用电器', price: 4990, image: '🧹', description: '激光探测微尘，LCD屏实时显示，整机HEPA过滤', promotion: { discount: 10 } },
  { id: 10, name: '美的变频空调', category: '家用电器', price: 3299, image: '❄️', description: '1.5匹新一级能效，自清洁，智能WiFi控制', promotion: { discount: 10 } },
  { id: 11, name: '海尔冰箱 500L', category: '家用电器', price: 4599, image: '🧊', description: '风冷无霜，干湿分储，T·ABT杀菌净味', promotion: { discount: 10 } },
  { id: 12, name: '小米扫地机器人', category: '家用电器', price: 1999, image: '🤖', description: 'LDS激光导航，5000Pa大吸力，自动集尘', promotion: { discount: 10 } },

  // 服饰鞋包
  { id: 13, name: 'Nike Air Max 270', category: '服饰鞋包', price: 1099, image: '👟', description: '经典气垫跑鞋，舒适缓震，百搭潮流', promotion: { discount: 10 } },
  { id: 14, name: 'Adidas 运动套装', category: '服饰鞋包', price: 799, image: '👕', description: '速干面料，三件套运动装备，透气排汗', promotion: { discount: 10 } },
  { id: 15, name: 'Coach 手袋', category: '服饰鞋包', price: 2800, image: '👜', description: '经典C标印花，牛皮材质，优雅百搭', promotion: { discount: 10 } },
  { id: 16, name: '优衣库羽绒服', category: '服饰鞋包', price: 599, image: '🧥', description: '90%白鹅绒填充，轻薄保暖，防水面料', promotion: { discount: 10 } },

  // 食品生鲜
  { id: 17, name: '智利车厘子 5斤', category: '食品生鲜', price: 299, image: '🍒', description: 'JJ级大果，空运直达，新鲜甜脆', promotion: { discount: 10 } },
  { id: 18, name: '澳洲牛排礼盒', category: '食品生鲜', price: 399, image: '🥩', description: 'M5和牛，10片装，原切谷饲', promotion: { discount: 10 } },
  { id: 19, name: '阳澄湖大闸蟹', category: '食品生鲜', price: 499, image: '🦀', description: '正宗阳澄湖，8只装，母蟹2.5两以上', promotion: { discount: 10 } },
  { id: 20, name: '三只松鼠坚果礼盒', category: '食品生鲜', price: 169, image: '🥜', description: '每日坚果30包装，混合果仁，健康零食', promotion: { discount: 10 } },

  // 游戏娱乐
  { id: 21, name: 'PS5 光驱版', category: '游戏娱乐', price: 3899, image: '🎮', description: '次世代游戏主机，4K 120Hz，DualSense手柄', promotion: { discount: 10 } },
  { id: 22, name: 'Switch OLED', category: '游戏娱乐', price: 1999, image: '🕹️', description: '7英寸OLED屏，掌机主机随意切换', promotion: { discount: 10 } },
  { id: 23, name: 'Xbox Series X', category: '游戏娱乐', price: 3699, image: '🎯', description: '12TFLOPS性能，1TB SSD，Game Pass畅玩', promotion: { discount: 10 } },
  { id: 24, name: 'Steam Deck OLED', category: '游戏娱乐', price: 3499, image: '🎰', description: '7.4英寸HDR OLED，90Hz，PC游戏掌机', promotion: { discount: 10 } }
]

export function getMockProducts(params = {}) {
  return new Promise(resolve => {
    setTimeout(() => {
      let filtered = [...mockProducts]

      if (params.category) {
        filtered = filtered.filter(p => p.category === params.category)
      }

      if (params.keyword) {
        const kw = params.keyword.toLowerCase()
        filtered = filtered.filter(p =>
          p.name.toLowerCase().includes(kw) ||
          p.description.toLowerCase().includes(kw) ||
          p.category.toLowerCase().includes(kw)
        )
      }

      const pageNum = params.pageNum || 1
      const pageSize = params.pageSize || 8
      const total = filtered.length
      const start = (pageNum - 1) * pageSize
      const list = filtered.slice(start, start + pageSize)

      resolve({
        code: 200,
        data: {
          list,
          total,
          pageNum,
          pageSize,
          pages: Math.ceil(total / pageSize)
        }
      })
    }, 200)
  })
}

export function getMockProductById(id) {
  return new Promise(resolve => {
    setTimeout(() => {
      const product = mockProducts.find(p => p.id === Number(id))
      if (product) {
        resolve({ code: 200, data: product })
      } else {
        resolve({ code: 404, message: 'Product not found' })
      }
    }, 200)
  })
}

export { mockProducts }
