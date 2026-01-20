package com.poly.assigment_java5.controller;

import com.poly.assigment_java5.dao.AccountDAO;
import com.poly.assigment_java5.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class AuthController {

    @Autowired
    private AccountDAO accountDAO;

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "redirect", required = false) String redirect,
                            Model model) {
        if (error != null) {
            model.addAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
        }
        model.addAttribute("redirect", redirect);
        return "user/login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("account", new Account());
        return "user/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Account account,
                           @RequestParam("confirmPassword") String confirmPassword,
                           Model model) {

        if (accountDAO.existsById(account.getUsername())) {
            model.addAttribute("error", "Tên đăng nhập đã tồn tại!");
            return "user/register";
        }

        if (accountDAO.existsByEmail(account.getEmail())) {
            model.addAttribute("error", "Email đã được sử dụng!");
            return "user/register";
        }

        if (!account.getPassword().equals(confirmPassword)) {
            model.addAttribute("error", "Mật khẩu xác nhận không khớp!");
            return "user/register";
        }

        account.setRole(false);
        account.setActivated(true);
        account.setPhoto("default.png");
        accountDAO.save(account);

        return "redirect:/user/login?registered=true";
    }
}