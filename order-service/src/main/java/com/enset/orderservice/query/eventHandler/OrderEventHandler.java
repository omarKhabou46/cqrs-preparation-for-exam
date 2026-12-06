package com.enset.orderservice.query.eventHandler;

import com.enset.orderservice.command.commands.ConfiremedOrderCommand;
import com.enset.orderservice.enumiration.OrderStatus;
//import com.enset.orderservice.events.CreateOrderEvent;
//import com.enset.orderservice.events.ProductReservedEvent;
import com.enset.orderservice.events.ConfirmedOrderEvent;
import com.enset.orderservice.query.dao.ItemsRepo;
import com.enset.orderservice.query.dao.OrderRepo;
import com.enset.orderservice.query.entity.Items;
import com.enset.orderservice.query.entity.Order;
import com.enset.shared.CreateOrderEvent;
import com.enset.shared.ProductReservedEvent;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderEventHandler {

    private final ItemsRepo itemsRepo;
    private final OrderRepo orderRepo;
    private final CommandGateway commandGateway;

    @EventHandler
    @Transactional
    public void handleCreateOrder(CreateOrderEvent createOrderEvent) {
        Order order = Order.builder()
                .id(createOrderEvent.id())
                .clientId(createOrderEvent.clientId())
                .addressDelivery(createOrderEvent.addressDelivery())
                .deliveryDate(createOrderEvent.deleveryDate())
                .orderDate(createOrderEvent.orderDate())
                .statut(OrderStatus.PENDING)
                .itemsLength(createOrderEvent.itemsDTOS().size())
                .build();
        orderRepo.save(order);
    }

    @EventHandler
    @Transactional
    public void handleProductReservedEvent(ProductReservedEvent productReservedEvent) {
        Order order = orderRepo.findById(productReservedEvent.orderId()).get();
        Items item = Items.builder()
                .id(UUID.randomUUID().toString())
                .order(order)
                .productQuantity(productReservedEvent.quantity())
                .productId(productReservedEvent.productId())
                .unitPrice(productReservedEvent.unitPrice())
                .discount(productReservedEvent.discount())
                .build();
        itemsRepo.save(item);
        order.setItemsLength(order.getItemsLength() - 1);
        if (order.getItemsLength() == 0) {
            System.out.println("dsfdssdss");
            commandGateway.send(new ConfiremedOrderCommand(order.getId()));
        }
    }

    @EventHandler
    @Transactional
    public void handleOrderConfirmed(ConfirmedOrderEvent event) {

        Order order = orderRepo.findById(event.orderId())
                .orElseThrow(() ->
                        new RuntimeException("Order not found: " + event.orderId()));

        order.setStatut(OrderStatus.CONFIRMED);

        orderRepo.save(order);
    }

//    @EventHandler
//    @Transactional
//    public void handleOrderRejected(OrderRejectedEvent event) {
//
//        Order order = orderRepo.findById(event.orderId())
//                .orElseThrow(() ->
//                        new RuntimeException("Order not found: " + event.orderId()));
//
//        order.setStatut(OrderStatus.REJECTED);
//
//        orderRepo.save(order);
//    }

}
