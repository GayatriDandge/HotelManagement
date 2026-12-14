package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.entity.Customers;
import com.example.demo.repository.customerRepo;

@Service
public class HotelService {

  @Autowired
  customerRepo customerRepository;
    

   @PostMapping("path")
    public Customers saveCustomer(@RequestBody Customers customer) {
        Customers savedCustomer = customerRepository.save(customer);
        return savedCustomer;
    }
}
