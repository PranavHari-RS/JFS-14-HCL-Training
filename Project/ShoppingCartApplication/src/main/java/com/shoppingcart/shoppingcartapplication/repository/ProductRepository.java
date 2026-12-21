
package com.shoppingcart.shoppingcartapplication.repository;

import com.shoppingcart.shoppingcartapplication.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
