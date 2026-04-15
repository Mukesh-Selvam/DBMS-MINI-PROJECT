package com.vendor.vms.controller;

import com.vendor.vms.repository.OrderRepository;
import com.vendor.vms.repository.PaymentRepository;
import com.vendor.vms.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @GetMapping("/stats")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalVendors", vendorRepository.count());
        stats.put("totalOrders", orderRepository.count());
        stats.put("pendingPayments", paymentRepository.findByPaymentStatus("Pending").size());
        return stats;
    }
}
