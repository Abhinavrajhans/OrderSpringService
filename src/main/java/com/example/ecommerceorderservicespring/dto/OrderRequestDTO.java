package com.example.ecommerceorderservicespring.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDTO {
    private Long userId; //we will remove this in future after having authorization
    private List<OrderItemRequestDTO> items;
}
