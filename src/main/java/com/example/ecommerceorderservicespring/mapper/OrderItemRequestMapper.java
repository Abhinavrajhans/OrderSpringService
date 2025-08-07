package com.example.ecommerceorderservicespring.mapper;

import com.example.ecommerceorderservicespring.dto.OrderItemRequestDTO;
import com.example.ecommerceorderservicespring.entity.Order;
import com.example.ecommerceorderservicespring.entity.OrderItem;

public class OrderItemRequestMapper {
    public static OrderItem orderItemRequestDTOtoOrderItemEntity(OrderItemRequestDTO itemDTO, Order order, double pricePerUnit, double totalPrice)
    {
        return OrderItem.builder()
                .productId(itemDTO.getProductId())
                .quantity(itemDTO.getQuantity())
                .pricePerUnit(pricePerUnit)
                .totalPrice(totalPrice)
                .order(order)
                .build();
    }
}
