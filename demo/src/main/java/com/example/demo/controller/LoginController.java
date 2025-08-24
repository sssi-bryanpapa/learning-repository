
package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.model.LoginRequest;

@Controller
@RequestMapping("/login")
public class LoginController {

    @GetMapping("/form")
    public String showLoginForm() {
        return "login"; // Renders login.html from templates
    }

    @PostMapping("/loginAttempt")
    @ResponseBody
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        // Sample logic using model
        int statusCode;
        String message;
        if ("admin".equals(loginRequest.getUsername()) && "password".equals(loginRequest.getPassword())) {
            statusCode = 200;
            message = "Login successful";
        } else {
            statusCode = 201;
            message = "Username or Password is incorrect";
        }

        return ResponseEntity.status(statusCode).body(message);
    }

}
