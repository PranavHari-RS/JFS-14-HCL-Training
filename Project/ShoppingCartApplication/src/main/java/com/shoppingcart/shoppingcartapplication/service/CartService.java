
package com.shoppingcart.shoppingcartapplication.service;

import com.shoppingcart.shoppingcartapplication.dto.AddToCartRequest;
import com.shoppingcart.shoppingcartapplication.dto.CartItemResponse;
import com.shoppingcart.shoppingcartapplication.dto.CartResponse;
import com.shoppingcart.shoppingcartapplication.dto.UpdateCartItemRequest;
import com.shoppingcart.shoppingcartapplication.model.Cart;
import com.shoppingcart.shoppingcartapplication.model.CartItem;
import com.shoppingcart.shoppingcartapplication.model.Product;
import com.shoppingcart.shoppingcartapplication.repository.CartItemRepository;
import com.shoppingcart.shoppingcartapplication.repository.CartRepository;
import com.shoppingcart.shoppingcartapplication.repository.ProductRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    // Get the existing cart or create one
    private Cart getOrCreateCart() {

        return cartRepository.findAll()
                .stream()
                .findFirst()
                .orElseGet(() -> cartRepository.save(new Cart()));
    }

    // Add a product to cart
    public CartResponse addToCart(AddToCartRequest request) {

        Cart cart = getOrCreateCart();

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"
                ));

        if (request.getQuantity() > product.getStockQuantity()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient stock available"
            );
        }

        CartItem cartItem = cartItemRepository
                .findByCart_IdAndProduct_Id(cart.getId(), product.getId())
                .orElse(null);

        if (cartItem != null) {

            int updatedQuantity =
                    cartItem.getQuantity() + request.getQuantity();

            if (updatedQuantity > product.getStockQuantity()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Requested quantity exceeds available stock"
                );
            }

            cartItem.setQuantity(updatedQuantity);

        } else {

            cartItem = new CartItem(
                    cart, product, request.getQuantity()
            );
        }

        cartItemRepository.save(cartItem);

        return getCart();
    }

    // View cart
    @Transactional(readOnly = true)
    public CartResponse getCart() {

        Cart cart = getOrCreateCart();

        List<CartItemResponse> items = cartItemRepository
                .findByCartId(cart.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();

        BigDecimal totalAmount = items.stream()
                .map(CartItemResponse::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CartResponse(
                cart.getId(), items, totalAmount
        );
    }

    // Update cart item quantity
    public CartResponse updateCartItem(
            Long itemId, UpdateCartItemRequest request) {

        Cart cart = getOrCreateCart();

        CartItem cartItem = cartItemRepository
                .findByIdAndCartId(itemId, cart.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cart item not found"
                ));

        Product product = cartItem.getProduct();

        if (request.getQuantity() > product.getStockQuantity()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient stock available"
            );
        }

        cartItem.setQuantity(request.getQuantity());
        cartItemRepository.save(cartItem);

        return getCart();
    }

    // Remove an individual item
    public CartResponse removeCartItem(Long itemId) {

        Cart cart = getOrCreateCart();

        CartItem cartItem = cartItemRepository
                .findByIdAndCartId(itemId, cart.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cart item not found"
                ));

        cartItemRepository.delete(cartItem);

        return getCart();
    }

    // Clear the entire cart
    public void clearCart() {

        Cart cart = getOrCreateCart();

        List<CartItem> items =
                cartItemRepository.findByCartId(cart.getId());

        cartItemRepository.deleteAll(items);
    }

    // Convert cart item into response DTO
    private CartItemResponse convertToResponse(CartItem cartItem) {

        Product product = cartItem.getProduct();

        BigDecimal subtotal = product.getPrice()
                .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

        return new CartItemResponse(
                cartItem.getId(),
                product.getId(),
                product.getName(),
                product.getPrice(),
                cartItem.getQuantity(),
                subtotal
        );
    }
}
