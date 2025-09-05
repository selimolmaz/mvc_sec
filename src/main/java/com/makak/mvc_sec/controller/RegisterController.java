package com.makak.mvc_sec.controller;

import com.makak.mvc_sec.entity.User;
import com.makak.mvc_sec.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/register")
public class RegisterController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping
    public String registerUser(@Valid @ModelAttribute("user") User user, 
                              BindingResult result, 
                              Model model) {
        
        // Validasyon hatalarını kontrol et
        if (result.hasErrors()) {
            return "register";
        }

        // Kullanıcı adı kontrolü
        if (userService.usernameExists(user.getUsername())) {
            model.addAttribute("usernameError", "Bu kullanıcı adı zaten kullanılıyor");
            return "register";
        }

        // Email kontrolü
        if (userService.emailExists(user.getEmail())) {
            model.addAttribute("emailError", "Bu email adresi zaten kayıtlı");
            return "register";
        }

        try {
            userService.registerUser(user);
            model.addAttribute("successMessage", "Kayıt başarılı! Giriş yapabilirsiniz.");
            return "redirect:/login?success=true";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Kayıt sırasında bir hata oluştu: " + e.getMessage());
            return "register";
        }
    }
}