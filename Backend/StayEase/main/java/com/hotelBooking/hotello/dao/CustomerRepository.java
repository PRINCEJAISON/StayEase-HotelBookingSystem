package com.hotelBooking.hotello.dao;

import com.hotelBooking.hotello.entity.Customer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;


@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long>
{
    @Query("select count(c)>0 from Customer c where c.email=?1 ")
    boolean existsByEmail(@NotBlank @Size(max = 150) @Email String email);

    @Query("select c from Customer c where c.email=?1")
    Optional<Customer> findByEmail(String email);
}
