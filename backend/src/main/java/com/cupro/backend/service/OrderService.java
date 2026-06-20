package com.cupro.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cupro.backend.entity.Order;
import com.cupro.backend.entity.OrderItem;

import java.util.List;

public interface OrderService extends IService<Order> {

    Order createOrder(Order order, List<OrderItem> items);

    List<Order> getOrdersByUserId(Long userId);

    void cancelOrder(Long id);

    void updateOrderStatus(Long id, String status);
}
