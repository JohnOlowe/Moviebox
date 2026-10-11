package com.transsion.infra.gateway.core.utils;

import android.content.Context;

/* compiled from: source */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static Context f55055a;

    public static Context a() {
        Context context = f55055a;
        if (context != null) {
            return context;
        }
        throw new NullPointerException("u should init first");
    }

    public static void b(Context context) {
        if (f55055a == null) {
            f55055a = context.getApplicationContext();
        }
    }
}
