package com.sk.app.loginapp.controllers;

import com.sk.app.loginapp.entities.User;
import com.sk.app.loginapp.services.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;
    
    @PostMapping("/auth/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {
        Map<String, String> response = new HashMap<>();
        try {
            String username = request.get("username");
            String password = request.get("password");
            User user = loginService.authenticate(username, password);
            
            response.put("username", user.getUsername());
            response.put("success", "Login Successful");
            return response;
        }  catch (Exception e) {
            response.put("username", null);
            response.put("success", e.getMessage());
            return response;
        }
    }
}
