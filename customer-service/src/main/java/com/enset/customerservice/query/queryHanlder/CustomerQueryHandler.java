package com.enset.customerservice.query.queryHanlder;

import com.enset.customerservice.query.dao.CustomerRepo;
import com.enset.customerservice.query.entite.Customer;
import com.enset.customerservice.query.queries.GetAllCustomerQuery;
import com.enset.customerservice.query.queries.GetCustomerQuery;
import com.enset.customerservice.query.response.CustomerListResponse;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomerQueryHandler {
    private final CustomerRepo customerRepo;


    @QueryHandler
    public CustomerListResponse handleGetAllCustomer(GetAllCustomerQuery getAllCustomerQuery) {
        return new CustomerListResponse(customerRepo.findAll());
    }

    @QueryHandler
    public Customer handleGetCustomerById(GetCustomerQuery getCustomerQuery) {
        return customerRepo.findById(getCustomerQuery.id()).get();
    }
}
