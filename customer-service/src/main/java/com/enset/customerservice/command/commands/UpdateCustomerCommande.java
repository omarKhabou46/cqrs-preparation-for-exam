package com.enset.customerservice.command.commands;

import com.enset.customerservice.command.dto.CreateCustomerDTO;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateCustomerCommande(@TargetAggregateIdentifier String id, CreateCustomerDTO updateDTO) {
}
