package com.poly.assigment_java5.controller;

import com.poly.assigment_java5.entity.CartItem;
import com.poly.assigment_java5.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String viewCart(Authentication auth, Model model) {
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/user/login?redirect=/user/cart";
        }

        List<CartItem> cartItems = cartService.getCartItems(auth.getName());

        double subtotal = cartItems.stream()
                .mapToDouble(CartItem::getTotal)
                .sum();

        double vat = subtotal * 0.08;
        double total = subtotal + vat;

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("vat", vat);
        model.addAttribute("total", total);
        model.addAttribute("cartCount", cartService.getCartItemCount(auth.getName()));

        return "user/cart";
    }

    @PostMapping("/update")
    @ResponseBody
    public String updateQuantity(@RequestParam Integer cartItemId,
                                 @RequestParam Integer quantity) {
        cartService.updateQuantity(cartItemId, quantity);
        return "success";
    }

    @GetMapping("/remove/{id}")
    public String removeItem(@PathVariable Integer id) {
        cartService.removeItem(id);
        return "redirect:/user/cart";
    }

    @GetMapping("/clear")
    public String clearCart(Authentication auth) {
        cartService.clearCart(auth.getName());
        return "redirect:/user/cart";
    }
}
