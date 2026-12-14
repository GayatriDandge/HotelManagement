package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Customers;

@Repository
public interface customerRepo extends JpaRepository<Customers, Integer> {
    // Custom query methods can be defined here if needed

}
