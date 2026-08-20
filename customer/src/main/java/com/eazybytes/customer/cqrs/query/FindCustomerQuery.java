package com.eazybytes.customer.cqrs.query;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class FindCustomerQuery {
   private String mobileNumber;



}
