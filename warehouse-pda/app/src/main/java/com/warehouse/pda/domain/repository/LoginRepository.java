package com.warehouse.pda.domain.repository;

import com.warehouse.pda.domain.model.LoginResult;
import com.warehouse.pda.domain.model.User;

public interface LoginRepository {
    void login(String username, String password, LoginCallback callback);
    void logout(LogoutCallback callback);
    boolean isLoggedIn();
    User getCurrentUser();
    String getToken();

    interface LoginCallback {
        void onLoginSuccess(LoginResult result);
        void onLoginFailed(String message);
    }

    interface LogoutCallback {
        void onLogoutSuccess();
        void onLogoutFailed(String message);
    }
}
