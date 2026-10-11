/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.utils;

import android.content.Context;

public class a {
    private static Context a;

    public static Context a() {
        Object object = a;
        if (object != null) {
            return object;
        }
        object = new NullPointerException("u should init first");
        throw object;
    }

    public static void b(Context context) {
        Context context2 = a;
        if (context2 != null) {
            return;
        }
        a = context.getApplicationContext();
    }
}

