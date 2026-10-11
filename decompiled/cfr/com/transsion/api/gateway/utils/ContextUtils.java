/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.Context;

public class ContextUtils {
    private static Context context;

    public static Context getContext() {
        return context;
    }

    public static void init(Context context) {
        Context context2 = ContextUtils.context;
        if (context2 != null) {
            return;
        }
        ContextUtils.context = context.getApplicationContext();
    }
}

