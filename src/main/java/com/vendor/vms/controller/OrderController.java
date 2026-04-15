package com.vendor.vms.controller;

import com.vendor.vms.model.Order;
import com.vendor.vms.model.OrderDetail;
import com.vendor.vms.repository.OrderRepository;
import com.vendor.vms.repository.OrderDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        if(order.getOrderDate() == null) {
            order.setOrderDate(LocalDate.now());
        }
        return orderRepository.save(order);
    }

    @GetMapping("/{id}/details")
    public List<OrderDetail> getOrderDetails(@PathVariable Integer id) {
        return orderDetailRepository.findByOrderOrderId(id);
    }

    @PostMapping("/{id}/details")
    public OrderDetail addOrderDetail(@PathVariable Integer id, @RequestBody OrderDetail detail) {
        Order order = orderRepository.findById(id).orElseThrow();
        detail.setOrder(order);
        // Assuming price trigger handles total_price calculation in database
        return orderDetailRepository.save(detail);
    }

}
