package com.enset.inventoryservice.command.controller;

import com.enset.inventoryservice.command.commands.CreateProductCommand;
import com.enset.inventoryservice.command.dto.ProduitDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/inventory-service/product/command")
@RequiredArgsConstructor
public class ProductCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping
    public CompletableFuture<String> createProduct(@RequestBody ProduitDTO produitDTO) {
        CompletableFuture<String> send = commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                produitDTO
        ));
        return send;
    }

    @GetMapping("/events/{productId}")
    public Stream<?> eventsStream(@PathVariable String productId) {
        return eventStore.readEvents(productId).asStream();
    }


}
