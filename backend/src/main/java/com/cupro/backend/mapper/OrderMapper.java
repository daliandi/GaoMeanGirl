package com.cupro.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cupro.backend.entity.Order;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderMapper extends BaseMapper<Order> {

    List<Order> selectByUserId(@Param("userId") Long userId);
}
