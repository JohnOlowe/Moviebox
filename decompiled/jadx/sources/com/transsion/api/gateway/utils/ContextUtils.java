package com.transsion.api.gateway.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: source */
public class ContextUtils {
    @SuppressLint({"StaticFieldLeak"})
    private static Context context;

    public static Context getContext() {
        return context;
    }

    public static void init(@NonNull Context context2) {
        if (context == null) {
            context = context2.getApplicationContext();
        }
    }
}
