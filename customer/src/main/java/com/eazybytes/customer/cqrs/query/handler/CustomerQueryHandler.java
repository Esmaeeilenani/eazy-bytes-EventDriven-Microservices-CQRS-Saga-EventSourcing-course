package com.eazybytes.customer.cqrs.query.handler;

import com.eazybytes.customer.cqrs.query.FindCustomerQuery;
import com.eazybytes.customer.dto.CustomerDto;
import com.eazybytes.customer.service.ICustomerService;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerQueryHandler {

    private final ICustomerService customerService;



    @QueryHandler
    public CustomerDto findCustomerQuery(FindCustomerQuery findCustomerQuery) {
        return customerService.fetchCustomer(findCustomerQuery.getMobileNumber());
    }


}
