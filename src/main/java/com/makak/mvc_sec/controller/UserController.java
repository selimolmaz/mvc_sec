package com.makak.mvc_sec.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
public class UserController {

    @GetMapping("/home")
    public String userHome(Model model) {
        model.addAttribute("message", "User Home Sayfasına Hoşgeldiniz!");
        return "user/home";
    }
}