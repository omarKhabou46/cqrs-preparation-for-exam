package com.enset.customerservice.query.eventHandler;

import com.enset.customerservice.events.CreateCustmerEvent;
import com.enset.customerservice.events.DeleteCustomerEvent;
import com.enset.customerservice.events.UpdateCustomerEvent;
import com.enset.customerservice.query.dao.CustomerRepo;
import com.enset.customerservice.query.entite.Customer;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerEventHandler {

    private final CustomerRepo customerRepo;

    @EventHandler
    public void handleCreateCustomerEvent(CreateCustmerEvent createCustmerEvent) {
        Customer customer = Customer.builder()
                .id(createCustmerEvent.id())
                .name(createCustmerEvent.name())
                .adresse(createCustmerEvent.adresse())
                .email(createCustmerEvent.email())
                .tel(createCustmerEvent.tel())
                .build();
        customerRepo.save(customer);
    }

    @EventHandler
    public void handleUpdateCustomer(UpdateCustomerEvent updateCustomerEvent) {
        Customer customer = customerRepo.findById(updateCustomerEvent.id()).get();
        customer.setAdresse(updateCustomerEvent.updateDTO().adresse());
        customer.setEmail(updateCustomerEvent.updateDTO().email());
        customer.setName(updateCustomerEvent.updateDTO().name());
        customer.setTel(updateCustomerEvent.updateDTO().tel());
        customerRepo.save(customer);
    }

    @EventHandler
    public void handleDeleteCustomer(DeleteCustomerEvent deleteCustomerEvent) {
        customerRepo.deleteById(deleteCustomerEvent.id());
    }
}
