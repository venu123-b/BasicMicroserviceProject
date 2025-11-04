package com.example.upskilling.order_service.service;

import com.example.inventory_service.inventory_service.dto.InventoryResponse;
import com.example.upskilling.order_service.dto.OrderLineItemsDto;
import com.example.upskilling.order_service.dto.OrderPlaced;
import com.example.upskilling.order_service.dto.OrderRequest;
import com.example.upskilling.order_service.model.Order;
import com.example.upskilling.order_service.model.OrderLineItems;
import com.example.upskilling.order_service.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
//@RequiredArgsConstructor
@Transactional
public class OrderService {
    private  final OrderRepository orderRepository;
    private final KafkaTemplate<String, OrderPlaced> kafkaTemplate;
    private final WebClient webClient;
    public OrderService(OrderRepository orderRepository, KafkaTemplate<String, OrderPlaced> kafkaTemplate, WebClient.Builder webClientBuilder) {
        this.orderRepository = orderRepository;
        this.kafkaTemplate = kafkaTemplate;

        this.webClient = webClientBuilder.build();
    }

    public void placeOrder(OrderRequest orderRequest){

       List<OrderLineItems> orderLineItemsList= orderRequest.getOrderLineItemsDtoList().stream().map(this::mapToDto).toList();
        Order order=Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .orderLineItemsList(orderLineItemsList)
                .build();
        List<String> skuCodes=order.getOrderLineItemsList().stream().map(OrderLineItems::getSkuCode).toList();

        //We need to make a call a endpoint from the inventory service
        //we can do by using Rest template or webclient here we are using webclient4
        try{
            InventoryResponse[] inventoryResponses=webClient.get()
                    .uri("http://inventory-service/api/inventory/get-inventory",
                            uriBuilder -> uriBuilder.queryParam("skuCode",skuCodes).build())
                    .retrieve()
                    .bodyToMono(InventoryResponse[].class)
                    .block();
            boolean allProductInstock =Arrays.stream(inventoryResponses).allMatch(InventoryResponse::isInStock);
            if(allProductInstock){
                kafkaTemplate.send("NotificationTopic",new OrderPlaced(order.getOrderNumber()));
                orderRepository.save(order);
            }
            else {
                throw new IllegalArgumentException("product not in the inventory");
            }

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }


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
