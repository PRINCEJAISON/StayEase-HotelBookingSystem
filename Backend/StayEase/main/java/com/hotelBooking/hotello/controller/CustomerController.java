package com.hotelBooking.hotello.controller;

import com.hotelBooking.hotello.dto.CustomerRequest;
import com.hotelBooking.hotello.dto.CustomerResponse;
import com.hotelBooking.hotello.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/customer")
@CrossOrigin
@RequiredArgsConstructor
public class CustomerController
{
    private final CustomerService customerService;

    @PostMapping("register")
    public ResponseEntity<CustomerResponse> registerCustomer(@Valid @RequestBody CustomerRequest customerRequest)
    {
        CustomerResponse response = customerService.registerCustomer(customerRequest);
        return  ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("findall")
    public ResponseEntity<List<CustomerResponse>> findAllCustomers()
    {
        List<CustomerResponse> responses = customerService.findAllCustomers();
        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }

    @GetMapping("find/{id}")
    public ResponseEntity<CustomerResponse> findCustomerById(@PathVariable Long id)
    {
        CustomerResponse customerResponse = customerService.findByCustomerId(id);
        return ResponseEntity.status(HttpStatus.OK).body(customerResponse);
    }

    @GetMapping("find/email/{email}")
    public ResponseEntity<CustomerResponse> findCustomerById(@PathVariable String email)
    {
        CustomerResponse customerResponse = customerService.findByCustomerByEmail(email);
        return ResponseEntity.status(HttpStatus.OK).body(customerResponse);
    }


    @PutMapping("update/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id,@Valid @RequestBody CustomerRequest customerRequest)
    {
        CustomerResponse customerResponse = customerService.updateCustomer(id,customerRequest);
        return ResponseEntity.status(HttpStatus.OK).body(customerResponse);
    }


}
