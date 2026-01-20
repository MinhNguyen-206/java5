package com.poly.assigment_java5.controller;

import com.poly.assigment_java5.dao.ProductDAO;
import com.poly.assigment_java5.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private ProductDAO productDAO;

    @Autowired
    private CartService cartService;

    // QUAN TRỌNG: Xử lý đường dẫn gốc để không bị đẩy về login
    @GetMapping("/")
    public String index(Authentication auth, Model model) {
        return home(auth, model); // Chạy chung logic với hàm home bên dưới
    }

    @GetMapping("/home")
    public String home(Authentication auth, Model model) {
        model.addAttribute("products", productDAO.findByAvailableTrue());

        if (auth != null && auth.isAuthenticated() &&
                !auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ANONYMOUS"))) {
            int cartCount = cartService.getCartItemCount(auth.getName());
            model.addAttribute("cartCount", cartCount);
        }

        return "user/index";
    }
}