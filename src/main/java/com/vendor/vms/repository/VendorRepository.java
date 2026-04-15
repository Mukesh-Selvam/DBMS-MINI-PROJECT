package com.vendor.vms.repository;

import com.vendor.vms.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Integer> {
    // Custom query methods can be added here if needed
}
