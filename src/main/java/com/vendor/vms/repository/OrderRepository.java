package com.vendor.vms.repository;

import com.vendor.vms.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByVendorVendorId(Integer vendorId);
    
    // Calling the Stored Procedure using Query annotation (though technically SP is GetVendorOrders, JPA can just call it through native query if preferred, but Spring Data JPA can just use interface methods to get the same. Let's use native query to invoke the SP for demonstration of 'Advanced Features' requirement).
    @Query(value = "CALL GetVendorOrders(:vid)", nativeQuery = true)
    List<Order> callGetVendorOrders(@Param("vid") Integer vid);
}
