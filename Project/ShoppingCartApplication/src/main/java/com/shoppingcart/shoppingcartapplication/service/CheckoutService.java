
package com.shoppingcart.shoppingcartapplication.service;

import com.shoppingcart.shoppingcartapplication.dto.CartItemResponse;
import com.shoppingcart.shoppingcartapplication.dto.OrderResponse;
import com.shoppingcart.shoppingcartapplication.model.Cart;
import com.shoppingcart.shoppingcartapplication.model.CartItem;
import com.shoppingcart.shoppingcartapplication.model.CustomerOrder;
import com.shoppingcart.shoppingcartapplication.model.OrderItem;
import com.shoppingcart.shoppingcartapplication.model.Product;
import com.shoppingcart.shoppingcartapplication.repository.CartItemRepository;
import com.shoppingcart.shoppingcartapplication.repository.CartRepository;
import com.shoppingcart.shoppingcartapplication.repository.OrderRepository;
import com.shoppingcart.shoppingcartapplication.repository.ProductRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CheckoutService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public CheckoutService(CartRepository cartRepository,
                           CartItemRepository cartItemRepository,
                           ProductRepository productRepository,
                           OrderRepository orderRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    // Final checkout
    @Transactional
    public OrderResponse checkout() {

        // Find the existing cart
        Cart cart = cartRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Shopping cart does not exist"
                ));

        // Get all cart items
        List<CartItem> cartItems =
                cartItemRepository.findByCartId(cart.getId());

        // Validate empty cart
        if (cartItems.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot checkout an empty cart"
            );
        }

        BigDecimal totalAmount = BigDecimal.ZERO;

        // Validate stock and calculate total
        for (CartItem cartItem : cartItems) {

            Product product = productRepository.findById(
                    cartItem.getProduct().getId()
            ).orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            ));

            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Insufficient stock for product: "
                                + product.getName()
                );
            }

            BigDecimal subtotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            totalAmount = totalAmount.add(subtotal);
        }

        // Create order
        CustomerOrder order = new CustomerOrder();
        order.setTotalAmount(totalAmount);
        order.setStatus("PLACED");

        // Create order items and reduce stock
        for (CartItem cartItem : cartItems) {

            Product product = productRepository.findById(
                    cartItem.getProduct().getId()
            ).orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            ));

            BigDecimal subtotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            OrderItem orderItem = new OrderItem(
                    product.getId(),
                    product.getName(),
                    cartItem.getQuantity(),
                    product.getPrice(),
                    subtotal
            );

            order.addOrderItem(orderItem);

            // Reduce available stock
            product.setStockQuantity(
                    product.getStockQuantity() - cartItem.getQuantity()
            );

            productRepository.save(product);
        }

        // Save order and order items
        CustomerOrder savedOrder = orderRepository.save(order);

        // Clear cart only after successful order creation
        cartItemRepository.deleteAll(cartItems);

        // Return checkout response
        return convertToResponse(savedOrder);
    }

    // Retrieve order by ID
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long orderId) {

        CustomerOrder order = orderRepository
                .findOrderWithItems(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found with ID: " + orderId
                ));

        return convertToResponse(order);
    }

    // Convert order into response DTO
    private OrderResponse convertToResponse(CustomerOrder order) {

        List<CartItemResponse> items = order.getOrderItems()
                .stream()
                .map(item -> new CartItemResponse(
                        item.getId(),
                        item.getProductId(),
                        item.getProductName(),
                        item.getUnitPrice(),
                        item.getQuantity(),
                        item.getSubtotal()
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedAt(),
                items
        );
    }
}
