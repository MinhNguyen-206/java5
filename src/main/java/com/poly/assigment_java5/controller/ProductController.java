package com.poly.assigment_java5.controller;

import com.poly.assigment_java5.dao.ProductDAO;
import com.poly.assigment_java5.entity.Product;
import com.poly.assigment_java5.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class ProductController {

    @Autowired
    private ProductDAO productDAO;

    @Autowired
    private CartService cartService;

    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable Integer id,
                                Authentication auth,
                                Model model) {
        Product product = productDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        model.addAttribute("product", product);

        if (auth != null && auth.isAuthenticated() &&
                !auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ANONYMOUS"))) {
            int cartCount = cartService.getCartItemCount(auth.getName());
            model.addAttribute("cartCount", cartCount);
        }

        return "user/product-detail";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam Integer productId,
                            @RequestParam(defaultValue = "1") Integer quantity,
                            @RequestParam(required = false) String action,
                            Authentication auth) {

        if (auth == null || !auth.isAuthenticated() ||
                auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ANONYMOUS"))) {
            return "redirect:/user/login?redirect=/user/product/" + productId;
        }

        cartService.addToCart(auth.getName(), productId, quantity);

        if ("buyNow".equals(action)) {
            return "redirect:/user/cart";
        }

        return "redirect:/user/product/" + productId + "?added=true";
    }
}