package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customers;
import com.example.demo.service.HotelService;


@RestController
public class customerController {

    @Autowired
    HotelService hotelService;

    @PostMapping("path")
    public String save(@RequestBody Customers entity) {
        
        hotelService.saveCustomer(entity);
        return "Customer saved successfully";
    }
    
}
