package com.example.Tuan04.Controller;

import com.example.Tuan04.Service.CartService;
import com.example.Tuan04.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;
    @Autowired
    private OrderService orderService;

    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("total", cartService.getTotal());
        return "cart/index";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam("productId") int productId,
                            @RequestParam(value = "quantity", defaultValue = "1") int quantity,
                            org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes,
                            jakarta.servlet.http.HttpServletRequest request) {
        try {
            cartService.addToCart(productId, quantity);
            redirectAttributes.addFlashAttribute("successMessage", "Đã thêm " + quantity + " sản phẩm vào giỏ hàng.");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("successMessage", "Lỗi: " + e.getMessage());
        }
        String referer = request.getHeader("referer");
        return "redirect:" + (referer != null ? referer : "/products/user");
    }

    @PostMapping("/update")
    public String updateCart(@RequestParam("productId") int productId, @RequestParam("quantity") int quantity) {
        cartService.updateCart(productId, quantity);
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable("id") int id) {
        cartService.removeFromCart(id);
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clearCart() {
        cartService.clearCart();
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam("customerName") String customerName,
                           @RequestParam("address") String address,
                           @RequestParam("phone") String phone,
                           @RequestParam("email") String email,
                           @RequestParam("notes") String notes,
                           @RequestParam(value = "selectedIds", required = false) java.util.List<Integer> selectedIds) {
        orderService.createOrder(customerName, address, phone, email, notes, selectedIds);
        return "redirect:/cart/success";
    }
    
    @GetMapping("/success")
    public String checkoutSuccess() {
        return "cart/checkout-success";
    }
}
