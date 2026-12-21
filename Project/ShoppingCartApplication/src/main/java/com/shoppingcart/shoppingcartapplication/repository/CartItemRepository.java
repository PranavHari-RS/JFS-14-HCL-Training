
package com.shoppingcart.shoppingcartapplication.repository;

import com.shoppingcart.shoppingcartapplication.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByCartId(Long cartId);

    Optional<CartItem> findByIdAndCartId(Long id, Long cartId);

    Optional<CartItem> findByCart_IdAndProduct_Id(
            Long cartId, Long productId
    );
}
