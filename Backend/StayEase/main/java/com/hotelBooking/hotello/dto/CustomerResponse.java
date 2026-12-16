package com.hotelBooking.hotello.dto;

import com.hotelBooking.hotello.entity.Customer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
public class CustomerResponse
{
        private Long id;
        private String name;
        private String email;
        private String phone;

        public CustomerResponse(Customer customer)
        {
            this.id=customer.getId();
            this.name=customer.getName();
            this.email= customer.getEmail();
            this.phone=customer.getPhone();
        }
}
