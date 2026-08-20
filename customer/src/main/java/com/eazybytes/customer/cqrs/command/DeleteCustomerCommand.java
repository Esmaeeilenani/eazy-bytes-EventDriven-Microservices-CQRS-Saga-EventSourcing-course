package com.eazybytes.customer.cqrs.command;


import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@RequiredArgsConstructor
@Getter
@Builder
public class DeleteCustomerCommand {
    @TargetAggregateIdentifier //telling axon to use it as PK
    private final String customerId;
    private final boolean activeSw;

}
