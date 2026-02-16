package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Payments;

@Repository
public interface PaymentsRepositery extends JpaRepository<Payments, Integer>{

}
