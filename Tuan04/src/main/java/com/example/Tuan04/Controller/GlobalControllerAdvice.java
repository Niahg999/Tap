package com.example.Tuan04.Controller;

import com.example.Tuan04.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {
    @Autowired
    private CartService cartService;

    @ModelAttribute("cartCount")
    public int getCartCount() {
        return cartService.getCount();
    }

    @ModelAttribute("cartQuantities")
    public java.util.Map<Integer, Integer> getCartQuantities() {
        return cartService.getItemQuantities();
    }
}
