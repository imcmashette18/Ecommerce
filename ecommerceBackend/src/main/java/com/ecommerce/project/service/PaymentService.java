package com.ecommerce.project.service;

import com.ecommerce.project.entities.Payment;

public interface PaymentService {

	Payment savePayment(Payment payment);
	
	Payment findPaymentById(int id);
}
