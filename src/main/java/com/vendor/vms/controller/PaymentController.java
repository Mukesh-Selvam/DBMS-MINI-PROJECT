package com.vendor.vms.controller;

import com.vendor.vms.model.Payment;
import com.vendor.vms.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @GetMapping("/pending")
    public List<Payment> getPendingPayments() {
        return paymentRepository.findByPaymentStatus("Pending");
    }

    @PostMapping
    public Payment makePayment(@RequestBody Payment payment) {
        return paymentRepository.save(payment);
    }
}
