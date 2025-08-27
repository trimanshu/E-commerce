package com.ezybuy.project.service;

import com.ezybuy.project.entities.Payment;

public interface PaymentService {

	Payment savePayment(Payment payment);
	
	Payment findPaymentById(int id);
}
