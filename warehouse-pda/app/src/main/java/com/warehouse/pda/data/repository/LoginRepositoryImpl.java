package com.warehouse.pda.data.repository;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.warehouse.pda.data.remote.api.LoginApi;
import com.warehouse.pda.data.remote.model.ApiResponse;
import com.warehouse.pda.data.remote.model.LoginRequest;
import com.warehouse.pda.data.remote.model.LoginResponse;
import com.warehouse.pda.domain.model.LoginResult;
import com.warehouse.pda.domain.model.User;
import com.warehouse.pda.domain.repository.LoginRepository;
import com.warehouse.pda.util.Constants;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginRepositoryImpl implements LoginRepository {

    private final LoginApi loginApi;
    private final SharedPreferences sharedPreferences;
    private User cachedUser;

    public LoginRepositoryImpl(LoginApi loginApi, SharedPreferences sharedPreferences) {
        this.loginApi = loginApi;
        this.sharedPreferences = sharedPreferences;
    }

    @Override
    public void login(String username, String password, LoginCallback callback) {
        LoginRequest request = new LoginRequest(username, password);

        loginApi.login(request).enqueue(new Callback<ApiResponse<LoginResponse.UserData>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse.UserData>> call, Response<ApiResponse<LoginResponse.UserData>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse<LoginResponse.UserData> apiResponse = response.body();
                    if (apiResponse.isSuccess() && apiResponse.getData() != null) {
                        LoginResponse.UserData userData = apiResponse.getData();
                        User user = new User(
                                userData.getUserId(),
                                userData.getUsername(),
                                userData.getRealName(),
                                userData.getWarehouseCode(),
                                userData.getToken()
                        );
                        saveUserToPrefs(user);
                        cachedUser = user;
                        LoginResult result = new LoginResult(true, apiResponse.getMessage(), user);
                        callback.onLoginSuccess(result);
                    } else {
                        callback.onLoginFailed(apiResponse.getMessage());
                    }
                } else {
                    callback.onLoginFailed("登录失败: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse.UserData>> call, Throwable t) {
                callback.onLoginFailed("网络错误: " + t.getMessage());
            }
        });
    }

    @Override
    public void logout(LogoutCallback callback) {
        loginApi.logout().enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                clearUserFromPrefs();
                cachedUser = null;
                callback.onLogoutSuccess();
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                clearUserFromPrefs();
                cachedUser = null;
                callback.onLogoutFailed(t.getMessage());
            }
        });
    }

    @Override
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(Constants.KEY_IS_LOGGED_IN, false);
    }

    @Override
    public User getCurrentUser() {
        if (cachedUser != null) {
            return cachedUser;
        }
        if (!isLoggedIn()) {
            return null;
        }
        String username = sharedPreferences.getString(Constants.KEY_USERNAME, "");
        String userId = sharedPreferences.getString(Constants.KEY_USER_ID, "");
        String token = sharedPreferences.getString(Constants.KEY_TOKEN, "");
        cachedUser = new User(userId, username, "", "", token);
        return cachedUser;
    }

    @Override
    public String getToken() {
        return sharedPreferences.getString(Constants.KEY_TOKEN, "");
    }

    private void saveUserToPrefs(User user) {
        sharedPreferences.edit()
                .putString(Constants.KEY_TOKEN, user.getToken())
                .putString(Constants.KEY_USER_ID, user.getUserId())
                .putString(Constants.KEY_USERNAME, user.getUsername())
                .putBoolean(Constants.KEY_IS_LOGGED_IN, true)
                .apply();
    }

    private void clearUserFromPrefs() {
        sharedPreferences.edit()
                .remove(Constants.KEY_TOKEN)
                .remove(Constants.KEY_USER_ID)
                .remove(Constants.KEY_USERNAME)
                .putBoolean(Constants.KEY_IS_LOGGED_IN, false)
                .apply();
    }
}
