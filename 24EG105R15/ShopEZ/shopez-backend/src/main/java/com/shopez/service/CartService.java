package com.shopez.service;

import com.shopez.dto.CartDTO;
import com.shopez.dto.CartItemDTO;
import com.shopez.model.Cart;
import com.shopez.model.CartItem;
import com.shopez.model.Product;
import com.shopez.repository.CartRepository;
import com.shopez.repository.ProductRepository;
import com.shopez.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Optional;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    public CartDTO getOrCreateCart(Long userId) {
        Optional<Cart> existingCart = cartRepository.findByUser_Id(userId);
        Cart cart;
        
        if (existingCart.isPresent()) {
            cart = existingCart.get();
        } else {
            cart = Cart.builder()
                    .user(userRepository.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User not found")))
                    .totalPrice(BigDecimal.ZERO)
                    .build();
            cart = cartRepository.save(cart);
        }
        
        return modelMapper.map(cart, CartDTO.class);
    }

    public CartDTO addToCart(Long userId, Long productId, Integer quantity) {
        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .user(userRepository.findById(userId)
                                    .orElseThrow(() -> new RuntimeException("User not found")))
                            .totalPrice(BigDecimal.ZERO)
                            .build();
                    return cartRepository.save(newCart);
                });

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(quantity)
                    .price(product.getPrice())
                    .build();
            cart.getItems().add(newItem);
        }

        updateCartTotal(cart);
        cart = cartRepository.save(cart);
        return modelMapper.map(cart, CartDTO.class);
    }

    public CartDTO removeFromCart(Long userId, Long productId) {
        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getItems().removeIf(item -> item.getProduct().getId().equals(productId));
        updateCartTotal(cart);
        
        cart = cartRepository.save(cart);
        return modelMapper.map(cart, CartDTO.class);
    }

    public CartDTO updateCartItem(Long userId, Long productId, Integer quantity) {
        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(ci -> ci.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item not in cart"));

        item.setQuantity(quantity);
        updateCartTotal(cart);
        
        cart = cartRepository.save(cart);
        return modelMapper.map(cart, CartDTO.class);
    }

    public CartDTO clearCart(Long userId) {
        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        
        cart.getItems().clear();
        cart.setTotalPrice(BigDecimal.ZERO);
        
        cart = cartRepository.save(cart);
        return modelMapper.map(cart, CartDTO.class);
    }

    private void updateCartTotal(Cart cart) {
        BigDecimal total = cart.getItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalPrice(total);
    }
}
