package com.bank.customerservice.services;

import com.bank.customerservice.dto.CustomerRequest;
import com.bank.customerservice.dto.CustomerResponse;
import com.bank.customerservice.entitys.Customer;
import com.bank.customerservice.enums.CustomerStatus;
import com.bank.customerservice.exceptions.ResourceNotFoundException;
import com.bank.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public Map<String,Object> createCustomer(CustomerRequest request){
        Customer customer=customerRepository.save(Customer.builder().email(request.getEmail())
                .name(request.getName())
                .phoneNumber(request.getPhoneNumber())
                .status(CustomerStatus.PENDING).build());
        CustomerResponse customerResponse=CustomerResponse.builder().id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .status(customer.getStatus())
                .phoneNumber(customer.getPhoneNumber()).build();


        return Map.of("data",customerResponse);
    }

    public CustomerResponse getCustomerById(Long id){
        Customer customer=customerRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer Not Exist"));
        return CustomerResponse.builder().id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .status(customer.getStatus())
                .phoneNumber(customer.getPhoneNumber()).build();
    }

}
