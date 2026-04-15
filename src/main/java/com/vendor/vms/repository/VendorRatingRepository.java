package com.vendor.vms.repository;

import com.vendor.vms.model.VendorRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorRatingRepository extends JpaRepository<VendorRating, Integer> {
}
