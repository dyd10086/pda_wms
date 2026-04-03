package com.warehouse.pda.data.remote.api;

import com.warehouse.pda.data.remote.model.ApiResponse;
import com.warehouse.pda.data.remote.model.LoginRequest;
import com.warehouse.pda.data.remote.model.LoginResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface LoginApi {

    @POST("auth/login")
    Call<ApiResponse<LoginResponse.UserData>> login(@Body LoginRequest request);

    @POST("auth/logout")
    Call<ApiResponse<Object>> logout();
}
