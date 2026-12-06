package com.enset.inventoryservice.command.commands;

import com.enset.inventoryservice.command.dto.ProduitDTO;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateProductCommand(@TargetAggregateIdentifier String id, ProduitDTO produitDTO) {
}
