package com.example.Tuan04.Service;

import com.example.Tuan04.model.CartItem;
import com.example.Tuan04.model.Product;
import com.example.Tuan04.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
public class CartService implements java.io.Serializable {
    private List<CartItem> cartItems = new ArrayList<>();
    
    @Autowired
    private ProductRepository productRepository;

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void addToCart(int productId, int quantity) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + productId));
        for (CartItem item : cartItems) {
            if (item.getProductId() == productId) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cartItems.add(new CartItem(product.getId(), product.getName(), product.getPrice(), quantity));
    }

    public void updateCart(int productId, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getProductId() == productId) {
                item.setQuantity(quantity);
                return;
            }
        }
    }

    public void removeFromCart(int productId) {
        cartItems.removeIf(item -> item.getProductId() == productId);
    }

    public void clearCart() {
        cartItems.clear();
    }

    public long getTotal() {
        return cartItems.stream().mapToLong(item -> item.getPrice() * item.getQuantity()).sum();
    }
    
    public int getCount() {
        return cartItems.stream().mapToInt(CartItem::getQuantity).sum();
    }

    public java.util.Map<Integer, Integer> getItemQuantities() {
        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
        for (CartItem item : cartItems) {
            map.put(item.getProductId(), item.getQuantity());
        }
        return map;
    }

    public void removeItems(java.util.List<Integer> productIds) {
        cartItems.removeIf(item -> productIds.contains(item.getProductId()));
    }
}
