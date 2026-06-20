import request from '../utils/request'

export function getOrders() {
  return request.get('/orders/list')
}

export function createOrder(orderData) {
  return request.post('/orders/create', orderData)
}
