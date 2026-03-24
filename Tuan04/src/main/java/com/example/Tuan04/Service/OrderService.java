package com.example.Tuan04.Service;

import com.example.Tuan04.Repository.OrderDetailRepository;
import com.example.Tuan04.Repository.OrderRepository;
import com.example.Tuan04.model.CartItem;
import com.example.Tuan04.model.Order;
import com.example.Tuan04.model.OrderDetail;
import com.example.Tuan04.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderDetailRepository orderDetailRepository;
    @Autowired
    private CartService cartService;
    
    @Transactional
    public Order createOrder(String customerName, String address, String phone, String email, String notes, java.util.List<Integer> selectedIds) {
        java.util.List<CartItem> cartItems = cartService.getCartItems();
        java.util.List<CartItem> selectedItems;

        if (selectedIds == null || selectedIds.isEmpty()) {
            selectedItems = new java.util.ArrayList<>(cartItems);
        } else {
            selectedItems = new java.util.ArrayList<>();
            for (CartItem item : cartItems) {
                if (selectedIds.contains(item.getProductId())) {
                    selectedItems.add(item);
                }
            }
        }

        if (selectedItems.isEmpty()) {
            throw new IllegalArgumentException("No cart items selected for checkout.");
        }

        long totalAmount = selectedItems.stream().mapToLong(item -> item.getPrice() * item.getQuantity()).sum();

        Order order = new Order();
        order.setCustomerName(customerName);
        order.setAddress(address);
        order.setPhone(phone);
        order.setEmail(email);
        order.setNotes(notes);
        order.setTotalAmount(totalAmount);
        
        order = orderRepository.save(order);
        
        java.util.List<OrderDetail> details = new java.util.ArrayList<>();
        for (CartItem item : selectedItems) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            Product product = new Product();
            product.setId(item.getProductId());
            detail.setProduct(product);
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getPrice());
            details.add(detail);
        }
        orderDetailRepository.saveAll(details);

        if (selectedIds == null || selectedIds.isEmpty()) {
            cartService.clearCart();
        } else {
            cartService.removeItems(selectedIds);
        }
        return order;
    }
}
