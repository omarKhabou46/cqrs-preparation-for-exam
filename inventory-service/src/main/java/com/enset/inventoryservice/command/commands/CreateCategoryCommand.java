package com.enset.inventoryservice.command.commands;

import com.enset.inventoryservice.command.dto.CategoryDTO;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateCategoryCommand(@TargetAggregateIdentifier String id, CategoryDTO categoryDTO) {
}
