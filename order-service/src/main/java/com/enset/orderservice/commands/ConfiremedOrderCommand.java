package com.enset.orderservice.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ConfiremedOrderCommand(@TargetAggregateIdentifier String id) {
}
