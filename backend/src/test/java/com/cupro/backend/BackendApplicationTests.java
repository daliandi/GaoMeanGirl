package com.cupro.backend;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cupro.backend.entity.Order;
import com.cupro.backend.entity.OrderItem;
import com.cupro.backend.mapper.OrderMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.MethodName.class)
class BackendApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private OrderMapper orderMapper;

    private static Long createdOrderId;
    private static final Long TEST_USER_ID = 1001L;

    private String getBaseUrl() {
        return "http://localhost:" + port + "/api/orders";
    }

    @Test
    void test01_createOrder() {
        Order order = new Order();
        order.setUserId(TEST_USER_ID);
        order.setStatus("待付款");
        order.setRemark("测试订单");

        OrderItem item1 = new OrderItem();
        item1.setProductId(1L);
        item1.setProductName("测试商品A");
        item1.setProductPrice(new BigDecimal("99.99"));
        item1.setQuantity(2);

        OrderItem item2 = new OrderItem();
        item2.setProductId(2L);
        item2.setProductName("测试商品B");
        item2.setProductPrice(new BigDecimal("199.99"));
        item2.setQuantity(1);

        Map<String, Object> request = new HashMap<>();
        request.put("order", order);
        request.put("items", Arrays.asList(item1, item2));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "/create",
                HttpMethod.POST,
                entity,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(200, body.get("code"));

        Map<String, Object> data = (Map<String, Object>) body.get("data");
        assertNotNull(data);
        createdOrderId = ((Number) data.get("id")).longValue();
        assertNotNull(createdOrderId);
        System.out.println("Created order ID: " + createdOrderId);
    }

    @Test
    void test02_getOrderById() {
        assertNotNull(createdOrderId, "Order ID must be created first");

        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "/" + createdOrderId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(200, body.get("code"));
    }

    @Test
    void test03_getOrdersByUserId() {
        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "/user/" + TEST_USER_ID,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(200, body.get("code"));
        assertNotNull(body.get("data"));
    }

    @Test
    void test04_updateOrder() {
        assertNotNull(createdOrderId, "Order ID must be created first");

        Order updateOrder = new Order();
        updateOrder.setRemark("更新后的备注");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Order> entity = new HttpEntity<>(updateOrder, headers);

        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "/" + createdOrderId,
                HttpMethod.PUT,
                entity,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(200, body.get("code"));
    }

    @Test
    void test05_updateOrderStatus() {
        assertNotNull(createdOrderId, "Order ID must be created first");

        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "/" + createdOrderId + "/status?status=已付款",
                HttpMethod.PUT,
                null,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(200, body.get("code"));
    }

    @Test
    void test06_pageQuery() {
        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "?pageNum=1&pageSize=5",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(200, body.get("code"));
        assertNotNull(body.get("data"));
    }

    @Test
    void test07_deleteOrder() {
        assertNotNull(createdOrderId, "Order ID must be created first");

        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "/" + createdOrderId,
                HttpMethod.DELETE,
                null,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(200, body.get("code"));
    }

    @Test
    void test08_getNotFoundOrder() {
        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                getBaseUrl() + "/999999",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        // 返回 404 业务状态码表示订单不存在
        assertEquals(404, body.get("code"));
    }
}
