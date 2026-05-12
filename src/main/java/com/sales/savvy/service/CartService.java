package com.sales.savvy.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sales.savvy.entity.Cart;
import com.sales.savvy.entity.CartItem;
import com.sales.savvy.entity.CartResponse;
import com.sales.savvy.entity.Product;
import com.sales.savvy.repository.CartRepository;
import com.sales.savvy.repository.ProductRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    // Add to Cart
    public Cart addToCart(Cart cart) {

        Product product = productRepository.findById(cart.getProductId()).orElse(null);

        if (product != null) {
            double total = product.getPrice() * cart.getQuantity();
            cart.setTotalPrice(total);
        }

        return cartRepository.save(cart);
    }

    // Get Cart Details
    public CartResponse getCartDetails() {

        List<Cart> cartList = cartRepository.findAll();

        List<CartItem> items = new ArrayList<>();

        double overallTotal = 0;

        for (Cart cart : cartList) {

            Product product = productRepository.findById(cart.getProductId()).orElse(null);

            if (product != null) {

                CartItem item = new CartItem();

                item.setProductId(product.getId());
                item.setName(product.getName());
                item.setDescription(product.getDescription());
                item.setImageUrl(product.getImageUrl());
                item.setPricePerUnit(product.getPrice());
                item.setQuantity(cart.getQuantity());
                item.setTotalPrice(cart.getTotalPrice());

                overallTotal += cart.getTotalPrice();

                items.add(item);
            }
        }

        CartResponse response = new CartResponse();

        response.setProducts(items);
        response.setOverallTotalPrice(overallTotal);

        // Temporary values
        response.setUsername("Balaji");
        response.setRole("CUSTOMER");

        return response;
    }

    // Delete Cart Item
    public void deleteCartItem(Long id) {
        cartRepository.deleteById(id);
    }
}