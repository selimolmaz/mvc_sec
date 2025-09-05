package com.makak.mvc_sec.controller;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            @RequestParam(value = "invalid-session", required = false) String invalidSession,
            Model model) {
        
        if (error != null) {
            model.addAttribute("errorMessage", "Geçersiz kullanıcı adı veya şifre!");
        }
        
        if (logout != null) {
            model.addAttribute("logoutMessage", "Başarıyla çıkış yaptınız.");
        }
        
        if (invalidSession != null) {
            model.addAttribute("invalidSessionMessage", "Oturum süreniz doldu. Lütfen tekrar giriş yapın.");
        }
        
        return "login";
    }

    @GetMapping("/default")
    public String defaultAfterLogin(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            for (GrantedAuthority authority : authentication.getAuthorities()) {
                if (authority.getAuthority().equals("ROLE_ADMIN")) {
                    return "redirect:/admin/dashboard";
                }
            }
        }
        return "redirect:/user/home";
    }
}