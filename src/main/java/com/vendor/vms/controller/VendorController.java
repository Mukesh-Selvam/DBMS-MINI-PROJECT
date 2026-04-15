package com.vendor.vms.controller;

import com.vendor.vms.model.Vendor;
import com.vendor.vms.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {

    @Autowired
    private VendorRepository vendorRepository;

    @GetMapping
    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    @PostMapping
    public Vendor createVendor(@RequestBody Vendor vendor) {
        return vendorRepository.save(vendor);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vendor> getVendorById(@PathVariable Integer id) {
        return vendorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vendor> updateVendor(@PathVariable Integer id, @RequestBody Vendor vendorDetails) {
        return vendorRepository.findById(id).map(vendor -> {
            vendor.setName(vendorDetails.getName());
            vendor.setCompanyName(vendorDetails.getCompanyName());
            vendor.setEmail(vendorDetails.getEmail());
            vendor.setPhone(vendorDetails.getPhone());
            vendor.setAddress(vendorDetails.getAddress());
            vendor.setGstNumber(vendorDetails.getGstNumber());
            Vendor updatedVendor = vendorRepository.save(vendor);
            return ResponseEntity.ok(updatedVendor);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVendor(@PathVariable Integer id) {
        return vendorRepository.findById(id).map(vendor -> {
            vendorRepository.delete(vendor);
            return ResponseEntity.ok().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
