package com.warehouse.pda.util;

public interface ResultCallback<T> {
    void onSuccess(T data);
    void onError(String message);
}
