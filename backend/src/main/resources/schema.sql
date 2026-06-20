-- t_order 订单表
CREATE TABLE IF NOT EXISTS t_order (
    id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    order_no    VARCHAR(32)  NOT NULL COMMENT '订单编号',
    user_id     BIGINT       NOT NULL COMMENT '用户ID',
    total_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '订单总金额',
    status      VARCHAR(20)  NOT NULL DEFAULT '待付款' COMMENT '订单状态：待付款/已付款/已发货/已完成/已取消',
    remark      VARCHAR(255) DEFAULT NULL COMMENT '备注',
    create_time DATETIME     DEFAULT NULL COMMENT '创建时间',
    update_time DATETIME     DEFAULT NULL COMMENT '更新时间',
    deleted     INT          NOT NULL DEFAULT 0 COMMENT '逻辑删除：0未删除/1已删除',
    PRIMARY KEY (id),
    UNIQUE KEY uk_order_no (order_no),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- t_order_item 订单项表
CREATE TABLE IF NOT EXISTS t_order_item (
    id            BIGINT         NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    order_id      BIGINT         NOT NULL COMMENT '订单ID',
    product_id    BIGINT         NOT NULL COMMENT '商品ID',
    product_name  VARCHAR(100)   NOT NULL COMMENT '商品名称',
    product_price DECIMAL(10,2)  NOT NULL COMMENT '商品单价',
    quantity      INT            NOT NULL DEFAULT 1 COMMENT '购买数量',
    subtotal      DECIMAL(10,2)  NOT NULL COMMENT '小计金额',
    create_time   DATETIME       DEFAULT NULL COMMENT '创建时间',
    deleted       INT            NOT NULL DEFAULT 0 COMMENT '逻辑删除：0未删除/1已删除',
    PRIMARY KEY (id),
    KEY idx_order_id (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单项表';
