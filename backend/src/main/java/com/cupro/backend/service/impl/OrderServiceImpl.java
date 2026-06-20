package com.cupro.backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cupro.backend.entity.Order;
import com.cupro.backend.entity.OrderItem;
import com.cupro.backend.mapper.OrderMapper;
import com.cupro.backend.service.OrderItemService;
import com.cupro.backend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private OrderItemService orderItemService;

    @Override
    @Transactional
    public Order createOrder(Order order, List<OrderItem> items) {
        // 生成订单编号：yyyyMMddHHmmss + 6位随机数
        String orderNo = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date())
                + String.format("%06d", new Random().nextInt(1000000));
        order.setOrderNo(orderNo);
        order.setCreateTime(new Date());
        order.setUpdateTime(new Date());

        // 保存订单
        this.save(order);

        // 保存订单项并计算总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        if (items != null && !items.isEmpty()) {
            for (OrderItem item : items) {
                item.setOrderId(order.getId());
                item.setCreateTime(new Date());
                // 计算小计
                BigDecimal price = item.getProductPrice() != null ? item.getProductPrice() : BigDecimal.ZERO;
                int quantity = item.getQuantity() != null ? item.getQuantity() : 0;
                BigDecimal subtotal = price.multiply(BigDecimal.valueOf(quantity));
                item.setSubtotal(subtotal);
                orderItemService.save(item);
                totalAmount = totalAmount.add(subtotal);
            }
        }

        // 更新订单总金额
        order.setTotalAmount(totalAmount);
        this.updateById(order);

        return order;
    }

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        return this.baseMapper.selectByUserId(userId);
    }

    @Override
    public void cancelOrder(Long id) {
        Order order = this.getById(id);
        if (order != null) {
            order.setStatus("已取消");
            this.updateById(order);
        }
    }

    @Override
    public void updateOrderStatus(Long id, String status) {
        Order order = this.getById(id);
        if (order != null) {
            order.setStatus(status);
            this.updateById(order);
        }
    }
}
