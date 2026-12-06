package com.enset.orderservice.query.queryHandler;

import com.enset.orderservice.query.dao.OrderRepo;
import com.enset.orderservice.query.dtos.ItemDTOResponse;
import com.enset.orderservice.query.dtos.OrderResponseDTO;
import com.enset.orderservice.query.dtos.OrdersDTOResponse;
import com.enset.orderservice.query.entity.Order;
import com.enset.orderservice.query.queries.GetAllOrders;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderQueryHandler {
    private final OrderRepo orderRepo;

    @QueryHandler
    public OrdersDTOResponse getAllOrders(GetAllOrders getAllOrders) {
        List<Order> orderList = orderRepo.findAll();
        List<OrderResponseDTO> list = orderList.stream().map(order -> {
            return new OrderResponseDTO(order.getId(),
                    order.getClientId(),
                    order.getOrderDate(),
                    order.getDeliveryDate(),
                    order.getAddressDelivery(),
                    order.getStatut(),
                    new HashSet<>(order.getItemsSet().stream().map(item -> {
                        return new ItemDTOResponse(item.getProductId(), item.getUnitPrice(), item.getProductQuantity(), item.getDiscount());
                    }).toList())
            );
        }).toList();

        return new OrdersDTOResponse(list);

    }
}
