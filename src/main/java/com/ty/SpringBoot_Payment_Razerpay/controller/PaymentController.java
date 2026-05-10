package com.ty.SpringBoot_Payment_Razerpay.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.RazorpayException;
import com.ty.SpringBoot_Payment_Razerpay.service.RazorpayService;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {
	
	@Autowired
	private RazorpayService razorpayservice;
	
	@PostMapping("/create-order")
	public String createOrder(@RequestParam int ammount,@RequestParam String Currency) {
			try {
				return razorpayservice.createOrder(ammount, Currency, "recipid");
			} catch (RazorpayException e) {
				throw new RuntimeException();
			}
	}

}
