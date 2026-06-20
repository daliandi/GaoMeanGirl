package com.cupro.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cupro.backend.common.R;
import com.cupro.backend.entity.Order;
import com.cupro.backend.entity.OrderItem;
import com.cupro.backend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public R<Order> createOrder(@RequestBody CreateOrderRequest request) {
        Order order = request.getOrder();
        if (order == null) {
            order = new Order();
            order.setUserId(request.getUserId());
            order.setStatus(request.getStatus() != null ? request.getStatus() : "待付款");
            order.setRemark(request.getRemark());
        }
        List<OrderItem> items = request.getItems();
        Order createdOrder = orderService.createOrder(order, items);
        return R.ok("订单创建成功", createdOrder);
    }

    @GetMapping("/{id}")
    public R<Order> getOrderById(@PathVariable Long id) {
        Order order = orderService.getById(id);
        if (order == null) {
            return R.fail(404, "订单不存在");
        }
        return R.ok(order);
    }

    @GetMapping("/user/{userId}")
    public R<List<Order>> getOrdersByUserId(@PathVariable Long userId) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        return R.ok(orders);
    }

    @PutMapping("/{id}")
    public R<Order> updateOrder(@PathVariable Long id, @RequestBody Order order) {
        order.setId(id);
        orderService.updateById(order);
        return R.ok("更新成功", order);
    }

    @DeleteMapping("/{id}")
    public R<?> deleteOrder(@PathVariable Long id) {
        orderService.removeById(id);
        return R.ok("删除成功", null);
    }

    @PutMapping("/{id}/status")
    public R<?> updateOrderStatus(@PathVariable Long id, @RequestParam String status) {
        orderService.updateOrderStatus(id, status);
        return R.ok("状态更新成功", null);
    }

    @GetMapping
    public R<Page<Order>> pageQuery(@RequestParam(defaultValue = "1") Integer pageNum,
                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Order> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("create_time");
        Page<Order> result = orderService.page(page, wrapper);
        return R.ok(result);
    }

    /**
     * 创建订单的请求封装类
     */
    @lombok.Data
    public static class CreateOrderRequest {
        private Long userId;
        private String status;
        private String remark;
        private Order order;
        private List<OrderItem> items;
    }
}
