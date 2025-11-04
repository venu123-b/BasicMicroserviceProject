package com.example.upskilling.order_service.service;

import com.example.upskilling.order_service.dto.OrderLineItemsDto;
import com.example.upskilling.order_service.dto.OrderRequest;
import com.example.upskilling.order_service.model.Order;
import com.example.upskilling.order_service.model.OrderLineItems;
import com.example.upskilling.order_service.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private  final OrderRepository orderRepository;

    public void placeOrder(OrderRequest orderRequest){

       List<OrderLineItems> orderLineItemsList= orderRequest.getOrderLineItemsDtoList().stream().map(this::mapToDto).toList();
        Order order=Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .orderLineItemsList(orderLineItemsList)
                .build();
        orderRepository.save(order);
    }

    private OrderLineItems mapToDto(OrderLineItemsDto orderLineItemsDto) {
        OrderLineItems orderLineItems=new OrderLineItems();
//        orderLineItems.setId(orderLineItemsDto.getId());
        orderLineItems.setQuantity(orderLineItemsDto.getQuantity());
        orderLineItems.setPrice(orderLineItemsDto.getPrice());
        orderLineItems.setSkuCode(orderLineItemsDto.getSkuCode());
        return orderLineItems;

    }
}
