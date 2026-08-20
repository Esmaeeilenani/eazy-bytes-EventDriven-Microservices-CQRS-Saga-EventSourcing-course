package com.eazybytes.customer.cqrs.command;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;


@RequiredArgsConstructor
@Getter
@Builder
public class CreateCustomerCommand {

    @TargetAggregateIdentifier //telling axon to use it as PK
    private final String customerId;

    private final String name;

    private final String email;

    private final String mobileNumber;

    private final boolean activeSw;
}
