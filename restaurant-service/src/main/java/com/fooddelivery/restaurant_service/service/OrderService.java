package com.fooddelivery.restaurant_service.service;

import com.fooddelivery.restaurant_service.dto.OrderDTO;
import java.util.List;

public interface OrderService {

    OrderDTO createOrder(OrderDTO orderDTO);

    OrderDTO getOrderById(Long id);

    List<OrderDTO> getOrdersByCustomer(Long customerId);

    OrderDTO updateOrderStatus(Long id, String status);
}
