package com.warehouse.server.controller;

import com.warehouse.server.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        return authService.login(username, password);
    }

    @PostMapping("/logout")
    public Map<String, Object> logout() {
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("code", 200);
        result.put("message", "退出成功");
        return result;
    }
}
