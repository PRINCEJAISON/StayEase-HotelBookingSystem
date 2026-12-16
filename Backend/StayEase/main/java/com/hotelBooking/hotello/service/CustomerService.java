package com.hotelBooking.hotello.service;

import com.hotelBooking.hotello.dao.CustomerRepository;
import com.hotelBooking.hotello.dto.CustomerRequest;
import com.hotelBooking.hotello.dto.CustomerResponse;
import com.hotelBooking.hotello.entity.Customer;
import com.hotelBooking.hotello.exception.DataAlreadyExist;
import com.hotelBooking.hotello.exception.DataNotFound;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService
{
    private final CustomerRepository customerRepository;


    public CustomerResponse registerCustomer(CustomerRequest customerRequest)
    {
        if (customerRepository.existsByEmail(customerRequest.getEmail()))
            throw new DataAlreadyExist("There is another user registered with this email id!");

        Customer customer = new Customer();
        customer.setEmail(customerRequest.getEmail());
        customer.setName(customerRequest.getName());
        customer.setPhone(customerRequest.getPhone());

        Customer savedCustomer=customerRepository.save(customer);

        return new CustomerResponse(savedCustomer);

    }

    public List<CustomerResponse> findAllCustomers()
    {
        List<Customer> customers = customerRepository.findAll();

        List<CustomerResponse> response = new ArrayList<>();

        for(Customer customer:customers)
        {
            CustomerResponse cr = new CustomerResponse(customer);
            response.add(cr);
        }
        return response;
    }

    public CustomerResponse findByCustomerId(Long id)
    {
        Customer customer = customerRepository.findById(id).orElseThrow(()->new DataNotFound("the customer with this id doesnot exist!!"));

        return new CustomerResponse(customer);
    }

    public CustomerResponse findByCustomerByEmail(String email)
    {
        Customer customer = customerRepository.findByEmail(email).orElseThrow(()->new DataNotFound("The person with this email does not exist"));

        return new CustomerResponse(customer);
    }

    public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest)
    {
        Customer customer = customerRepository.findById(id).orElseThrow(()->new DataNotFound("No customer with this id exist!!"));

        Optional<Customer> op = customerRepository.findByEmail(customerRequest.getEmail());

        if(op.isPresent() && !(op.get().getId().equals(id)))
            throw new DataAlreadyExist("the customer with this email already exist");


        customer.setName(customerRequest.getName());
        customer.setPhone(customerRequest.getPhone());
        customer.setEmail(customerRequest.getEmail());

        customerRepository.save(customer);

        return new CustomerResponse(customer);
    }
}
