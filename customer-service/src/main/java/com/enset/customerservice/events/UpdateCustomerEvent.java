package com.enset.customerservice.events;

import com.enset.customerservice.command.dto.CreateCustomerDTO;

public record UpdateCustomerEvent(String id, CreateCustomerDTO updateDTO) {
}
