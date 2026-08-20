package com.eazybytes.customer.cqrs.command.controller;

import com.eazybytes.customer.constants.CustomerConstants;
import com.eazybytes.customer.cqrs.command.CreateCustomerCommand;
import com.eazybytes.customer.cqrs.command.DeleteCustomerCommand;
import com.eazybytes.customer.cqrs.command.UpdateCustomerCommand;
import com.eazybytes.customer.dto.CustomerDto;
import com.eazybytes.customer.dto.ResponseDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
public class CustomerCommandController {

    private final CommandGateway commandGateway;


    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCustomer(@Valid @RequestBody CustomerDto customerDto) {
        CreateCustomerCommand createCustomerCommand = new CreateCustomerCommand(UUID.randomUUID().toString(),
                customerDto.getName(), customerDto.getEmail(), customerDto.getMobileNumber(), CustomerConstants.ACTIVE_SW);
        commandGateway.sendAndWait(createCustomerCommand);
        return ResponseEntity
                .status(org.springframework.http.HttpStatus.CREATED)
                .body(new ResponseDto(CustomerConstants.STATUS_201, CustomerConstants.MESSAGE_201));
    }


    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateCustomerDetails(@Valid @RequestBody CustomerDto customerDto) {
        UpdateCustomerCommand updateCustomerCommand = new UpdateCustomerCommand(customerDto.getCustomerId(),
                customerDto.getName(), customerDto.getEmail(), customerDto.getMobileNumber(), CustomerConstants.ACTIVE_SW);
        commandGateway.sendAndWait(updateCustomerCommand);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto(CustomerConstants.STATUS_200, CustomerConstants.MESSAGE_200));
    }


    @PatchMapping("/delete")
    public ResponseEntity<ResponseDto> deleteCustomer(@RequestParam("customerId")
                                                      @Pattern(regexp = "(^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[1-5][0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$)",
                                                              message = "CustomerId is invalid") String customerId) {
        DeleteCustomerCommand deleteCustomerCommand = new DeleteCustomerCommand(customerId,false);
        commandGateway.sendAndWait(deleteCustomerCommand);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto(CustomerConstants.STATUS_200, CustomerConstants.MESSAGE_200));
    }


}
