package com.enset.customerservice.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteCustomerCommand(@TargetAggregateIdentifier String id) {
}
