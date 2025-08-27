package com.ezybuy.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ezybuy.project.entities.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Integer>{

}
