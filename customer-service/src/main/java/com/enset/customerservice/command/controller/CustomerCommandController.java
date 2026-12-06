package com.enset.customerservice.command.controller;

import com.enset.customerservice.command.commands.DeleteCustomerCommand;
import com.enset.customerservice.command.commands.UpdateCustomerCommande;
import com.enset.customerservice.command.dto.CreateCustomerDTO;
import com.enset.customerservice.command.commands.CreateCustomerCommand;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/customer-command-service")
@RequiredArgsConstructor
public class CustomerCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createCustomerCommand(@RequestBody CreateCustomerDTO customerDTO) {
        CompletableFuture<String> res = commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(),
                customerDTO.name(),
                customerDTO.adresse(),
                customerDTO.email(),
                customerDTO.tel()
        ));
        return res;
    }

    @PutMapping("/update")
    public CompletableFuture<String> updateCustomerCommand(@RequestBody CreateCustomerDTO updateDTO, @RequestParam String id) {
        CompletableFuture<String> res = commandGateway.send(new UpdateCustomerCommande(
                id,
                updateDTO
        ));
        return res;
    }

    @DeleteMapping("/delete/{id}")
    public CompletableFuture<String> deleteCustomerCommand(@PathVariable String id) {
        CompletableFuture<String> send = commandGateway.send(new DeleteCustomerCommand(id));
        return send;
    }

    @GetMapping("/events/{customerId}")
    public Stream<?> eventsStream(@PathVariable String customerId) {
        return eventStore.readEvents(customerId).asStream();
    }

}
