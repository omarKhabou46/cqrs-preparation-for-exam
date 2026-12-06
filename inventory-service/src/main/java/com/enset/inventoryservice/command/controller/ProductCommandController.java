package com.enset.inventoryservice.command.controller;

import com.enset.inventoryservice.command.commands.CreateProductCommand;
import com.enset.inventoryservice.command.dto.ProduitDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/inventory-service/product/command")
@RequiredArgsConstructor
public class ProductCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createProduct(@RequestBody ProduitDTO produitDTO) {
        CompletableFuture<String> send = commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                produitDTO
        ));
        return send;
    }


}
