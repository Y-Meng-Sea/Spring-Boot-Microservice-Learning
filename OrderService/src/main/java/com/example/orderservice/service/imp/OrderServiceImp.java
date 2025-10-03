package com.example.orderservice.service.imp;

import com.example.orderservice.entity.Order;
import com.example.orderservice.external.client.ProductService;
import com.example.orderservice.model.OrderRequest;
import com.example.orderservice.model.OrderStatus;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@AllArgsConstructor
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;

    @Override
    public Long placeOrder(OrderRequest orderRequest) {
        // call the product service to reduce the quantity
        productService.reduceQuantity(orderRequest.getProductId(), orderRequest.getQuantity());

        // save order to table
        Order order = Order.builder()
                .amount(orderRequest.getAmount())
                .productId(orderRequest.getProductId())
                .quantity(orderRequest.getQuantity())
                .orderDate(Instant.now())
                .orderStatus(OrderStatus.CREATED)
                .build();
        order = orderRepository.save(order);
        return order.getId();
    }
}
