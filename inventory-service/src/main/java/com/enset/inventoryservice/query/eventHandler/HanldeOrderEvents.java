package com.enset.inventoryservice.query.eventHandler;

import com.enset.inventoryservice.command.commands.ReserveProductCommand;
//import com.enset.inventoryservice.events.order.CreateOrderEvent;
//import com.enset.inventoryservice.events.order.ItemsDTO;
import com.enset.shared.CreateOrderEvent;
import com.enset.shared.ItemsDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class HanldeOrderEvents {

    private final CommandGateway commandGateway;

    @EventHandler
    public void handleCreateOrderEvent(CreateOrderEvent createOrderEvent) {
        System.out.println("========== EVENT RECU DANS INVENTORY ==========");
        System.out.println("Order ID: " + createOrderEvent.id());
        Set<ItemsDTO> itemsDTOS = createOrderEvent.itemsDTOS();

        for (ItemsDTO item: itemsDTOS) {
            ReserveProductCommand command =
                    new ReserveProductCommand(
                            item.productId(),
                            createOrderEvent.id(),
                            item.quantity()
                    );
            commandGateway.send(command);
        }


    }
}
