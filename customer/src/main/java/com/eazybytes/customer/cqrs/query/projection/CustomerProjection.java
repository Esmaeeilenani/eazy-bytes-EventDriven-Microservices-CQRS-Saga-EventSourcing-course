package com.eazybytes.customer.cqrs.query.projection;

import com.eazybytes.customer.cqrs.command.event.CustomerCreatedEvent;
import com.eazybytes.customer.cqrs.command.event.CustomerDeletedEvent;
import com.eazybytes.customer.cqrs.command.event.CustomerUpdatedEvent;
import com.eazybytes.customer.dto.CustomerDto;
import com.eazybytes.customer.entity.Customer;
import com.eazybytes.customer.service.ICustomerService;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CustomerProjection {

    private final ICustomerService iCustomerService;

    /*
    * @EventHandler VS @EventSourcingHandler
    * the @EventHandler listing to the event and get processed by the query side to save in the query database
    * the @EventSourcingHandler listing to the event and save it in the event log
    * */
    @EventHandler
    public void on(CustomerCreatedEvent customerCreatedEvent){
        Customer customer = new Customer();
        customer.setCustomerId(customerCreatedEvent.getCustomerId());
        customer.setName(customerCreatedEvent.getName());
        customer.setEmail(customerCreatedEvent.getEmail());
        customer.setMobileNumber(customerCreatedEvent.getMobileNumber());
        customer.setActiveSw(customerCreatedEvent.isActiveSw());

        iCustomerService.createCustomer(customer);
    }

    @EventHandler
    public void on(CustomerUpdatedEvent customerUpdatedEvent){
        CustomerDto customer = new CustomerDto();
        customer.setCustomerId(customerUpdatedEvent.getCustomerId());
        customer.setEmail(customerUpdatedEvent.getEmail());
        customer.setMobileNumber(customerUpdatedEvent.getMobileNumber());

        iCustomerService.updateCustomer(customer);
    }

    @EventHandler
    public void on(CustomerDeletedEvent customerDeletedEvent){
        iCustomerService.deleteCustomer(customerDeletedEvent.getCustomerId());
    }



}
