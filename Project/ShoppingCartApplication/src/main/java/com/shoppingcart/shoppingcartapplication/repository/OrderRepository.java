
package com.shoppingcart.shoppingcartapplication.repository;

import com.shoppingcart.shoppingcartapplication.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {

    @Query("SELECT DISTINCT o FROM CustomerOrder o " +
            "LEFT JOIN FETCH o.orderItems WHERE o.id = :orderId")
    Optional<CustomerOrder> findOrderWithItems(
            @Param("orderId") Long orderId
    );
}
