package com.warehouse.pda;

import android.app.Application;
import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class WarehouseApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
    }
}
