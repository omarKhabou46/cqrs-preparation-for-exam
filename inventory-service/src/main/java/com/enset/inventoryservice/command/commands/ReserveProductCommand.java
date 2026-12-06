package com.enset.inventoryservice.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ReserveProductCommand(@TargetAggregateIdentifier String productId, String orderId, long quantity) {
}
