package com.enset.orderservice.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ConfiremedOrderCommand(@TargetAggregateIdentifier String id) {
}
