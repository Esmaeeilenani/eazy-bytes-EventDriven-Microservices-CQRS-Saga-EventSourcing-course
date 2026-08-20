package com.eazybytes.customer.cqrs.command;

import com.eazybytes.customer.cqrs.command.event.CustomerCreatedEvent;
import com.eazybytes.customer.cqrs.command.event.CustomerDeletedEvent;
import com.eazybytes.customer.cqrs.command.event.CustomerUpdatedEvent;
import com.eazybytes.customer.service.ICustomerService;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Setter
@Getter
@Aggregate
@NoArgsConstructor
public class CustomerAggregate {

    @AggregateIdentifier
    private String customerId;

    private String name;

    private String email;

    private String mobileNumber;

    private boolean activeSw;


    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand createCustomerCommand, ICustomerService iCustomerService) {
        if (iCustomerService.isMobileNumberActive(createCustomerCommand.getMobileNumber())) {
            throw new RuntimeException("Customer already registered with mobile number: " + createCustomerCommand.getMobileNumber());
        }
        CustomerCreatedEvent customerCreatedEvent = new CustomerCreatedEvent();
        customerCreatedEvent.setCustomerId(createCustomerCommand.getCustomerId());
        customerCreatedEvent.setName(createCustomerCommand.getName());
        customerCreatedEvent.setEmail(createCustomerCommand.getEmail());
        customerCreatedEvent.setMobileNumber(createCustomerCommand.getMobileNumber());
        customerCreatedEvent.setActiveSw(createCustomerCommand.isActiveSw());

        // sending the event to event bus "message queue"
        AggregateLifecycle.apply(customerCreatedEvent);

    }

    @CommandHandler
    public void handel(UpdateCustomerCommand updateCustomerCommand) {
        CustomerUpdatedEvent customerUpdatedEvent = new CustomerUpdatedEvent();
        customerUpdatedEvent.setCustomerId(updateCustomerCommand.getCustomerId());
        customerUpdatedEvent.setName(updateCustomerCommand.getName());
        customerUpdatedEvent.setEmail(updateCustomerCommand.getEmail());
        customerUpdatedEvent.setMobileNumber(updateCustomerCommand.getMobileNumber());
        customerUpdatedEvent.setActiveSw(updateCustomerCommand.isActiveSw());
        AggregateLifecycle.apply(customerUpdatedEvent);
    }

    @CommandHandler
    public void handel(DeleteCustomerCommand deleteCustomerCommand) {
        CustomerDeletedEvent  customerDeletedEvent = new CustomerDeletedEvent();
        customerDeletedEvent.setCustomerId(deleteCustomerCommand.getCustomerId());
        customerDeletedEvent.setActiveSw(deleteCustomerCommand.isActiveSw());

        AggregateLifecycle.apply(customerDeletedEvent);
    }

    //*** The aggregate class attributes only init or updated during event handling, command handlers only fire events ***

    // this method will store the event as event log, in the query part usually we will read the last event
    @EventSourcingHandler
    public void on(CustomerCreatedEvent customerCreatedEvent) {
        this.customerId = customerCreatedEvent.getCustomerId();
        this.name = customerCreatedEvent.getName();
        this.email = customerCreatedEvent.getEmail();
        this.mobileNumber = customerCreatedEvent.getMobileNumber();
        this.activeSw = customerCreatedEvent.isActiveSw();


    }

    /*
     in the update, the framework will leverage this class "annotated with @Aggregate" along with @AggregateIdentifier
     to identify the record need to be updated and only update the value we set in the method
     */

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent customerUpdatedEvent) {
        this.name = customerUpdatedEvent.getName();
        this.email = customerUpdatedEvent.getEmail();

    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent customerDeletedEvent) {
        this.activeSw = customerDeletedEvent.isActiveSw();
    }



}
