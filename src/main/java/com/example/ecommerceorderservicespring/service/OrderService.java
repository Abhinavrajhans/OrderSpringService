package com.example.ecommerceorderservicespring.service;

import com.example.ecommerceorderservicespring.clients.ProductServiceClient;
import com.example.ecommerceorderservicespring.dto.CreateOrderResponseDTO;
import com.example.ecommerceorderservicespring.dto.OrderItemRequestDTO;
import com.example.ecommerceorderservicespring.dto.OrderRequestDTO;
import com.example.ecommerceorderservicespring.dto.ProductDTO;
import com.example.ecommerceorderservicespring.entity.Order;
import com.example.ecommerceorderservicespring.entity.OrderItem;
import com.example.ecommerceorderservicespring.mapper.OrderItemRequestMapper;
import com.example.ecommerceorderservicespring.mapper.OrderMapper;
import com.example.ecommerceorderservicespring.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository;
    private final ProductServiceClient productServiceClient;

    public OrderService(OrderRepository orderRepository, ProductServiceClient productServiceClient) {
        this.orderRepository = orderRepository;
        this.productServiceClient = productServiceClient;
    }

    @Override
    public CreateOrderResponseDTO createOrder(OrderRequestDTO orderRequestDTO) {
        //First we need to Persist the order in the order table > OrderRequestDTO > Order Entity
        Order order=OrderMapper.toEntity(orderRequestDTO);

        List<OrderItem> items=new ArrayList<>();
        for(OrderItemRequestDTO itemDTO:orderRequestDTO.getItems()){
            //fetch the product details for every items
            ProductDTO product = productServiceClient.getProductById(itemDTO.getProductId());
            double pricePerUnit= product.getPrice();
            double totalPrice=pricePerUnit *  itemDTO.getQuantity();
            OrderItem item= OrderItemRequestMapper.orderItemRequestDTOtoOrderItemEntity(
                    itemDTO,
                    order,
                    pricePerUnit,
                    totalPrice
            );
            items.add(item);
        }
        order.setItems(items);
        Order createdOrder=orderRepository.save(order);
        return OrderMapper.toCreateOrderResponseDTO(createdOrder);
    }
}
