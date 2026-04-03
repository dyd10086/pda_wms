package com.warehouse.server.service;

import com.warehouse.server.entity.SysUser;
import com.warehouse.server.mapper.SysUserMapper;
import com.warehouse.server.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private JwtUtil jwtUtil;

    public Map<String, Object> login(String username, String password) {
        Map<String, Object> result = new HashMap<>();

        SysUser user = sysUserMapper.findByUsername(username).orElse(null);

        if (user == null) {
            result.put("code", 401);
            result.put("message", "用户名不存在");
            return result;
        }

        if (!password.equals(user.getPassword())) {
            result.put("code", 401);
            result.put("message", "密码错误");
            return result;
        }

        if (user.getStatus() == 0) {
            result.put("code", 403);
            result.put("message", "账号已被禁用");
            return result;
        }

        String token = jwtUtil.generateToken(username, user.getId());

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userId", String.valueOf(user.getId()));
        data.put("username", user.getUsername());
        data.put("realName", user.getRealName());
        data.put("warehouseCode", user.getWarehouseCode());

        result.put("code", 200);
        result.put("message", "登录成功");
        result.put("data", data);

        return result;
    }
}
