package com.warehouse.pda.domain.model;

public class User {
    private String userId;
    private String username;
    private String realName;
    private String warehouseCode;
    private String token;

    public User(String userId, String username, String realName, String warehouseCode, String token) {
        this.userId = userId;
        this.username = username;
        this.realName = realName;
        this.warehouseCode = warehouseCode;
        this.token = token;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
