package com.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.demo.Service.UserServiceImpl;
import com.demo.model.AppUser;


@Controller
public class AuthController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    // show register page
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new AppUser());
        return "register";  // opens register.html
    }

    // handle form submit
    @PostMapping("/register")
    public String register(@ModelAttribute AppUser user) {
        user.setRole("USER");  // default role
        userService.saveUser(user);
        return "redirect:/login";  // redirect to login page
    }

    // show login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // opens login.html
    }
    
    
    
}

