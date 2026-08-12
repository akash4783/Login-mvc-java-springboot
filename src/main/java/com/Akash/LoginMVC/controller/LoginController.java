package com.Akash.LoginMVC.controller;

import com.Akash.LoginMVC.entity.LoginCredentials;
import com.Akash.LoginMVC.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    @Autowired
    LoginService service;

    @GetMapping(value = "/login")
    public String getLoginPage() {
        return "login";
    }
    @PostMapping(value="/login")
    public String verifyLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        LoginCredentials loginCredential =
                service.fetchCredentials(username, password);

        System.out.println("Result: " + loginCredential);

        if (loginCredential != null) {
            System.out.println("SUCCESS");

            model.addAttribute("message", "Welcome: " + username);
            return "success";
        }

        System.out.println("FAILED");

        model.addAttribute(
                "message",
                "User/password is incorrect or user is not active"
        );

        return "login";
    }
}
