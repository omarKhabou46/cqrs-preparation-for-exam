package com.enset.inventoryservice.command.controller;

import com.enset.inventoryservice.command.commands.CreateCategoryCommand;
import com.enset.inventoryservice.command.dto.CategoryDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/inventory-service/category/command")
@RequiredArgsConstructor
public class CategoryCommandController {
    private final CommandGateway commandGateway;


    @PostMapping
    public CompletableFuture<String> createCategory(@RequestBody CategoryDTO categoryDTO) {
        CompletableFuture<String> res = commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                categoryDTO
        ));

        return res;
    }


}
