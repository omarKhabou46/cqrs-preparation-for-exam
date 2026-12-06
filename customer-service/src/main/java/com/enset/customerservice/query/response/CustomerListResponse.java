package com.enset.customerservice.query.response;

import com.enset.customerservice.query.entite.Customer;

import java.util.List;

public record CustomerListResponse(List<Customer> customers) {
}
