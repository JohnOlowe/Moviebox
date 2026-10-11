package com.transsion.infra.gateway.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* compiled from: source */
public class d {

    /* renamed from: c  reason: collision with root package name */
    private static d f55057c;

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f55058a;

    /* renamed from: b  reason: collision with root package name */
    private Context f55059b;

    private d(Context context) {
        this.f55059b = context.getApplicationContext();
    }

    public static synchronized d a(Context context) {
        d dVar;
        synchronized (d.class) {
            try {
                if (f55057c == null) {
                    f55057c = new d(context);
                }
                dVar = f55057c;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        return dVar;
    }

    private SharedPreferences c(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            SharedPreferences sharedPreferences = this.f55058a;
            if (sharedPreferences != null) {
                return sharedPreferences;
            }
            if (context == null) {
                return null;
            }
            try {
                this.f55058a = context.getSharedPreferences("gateway_core", 0);
            } catch (Exception unused) {
            }
            return this.f55058a;
        }
        try {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("gateway_core", 0);
            this.f55058a = sharedPreferences2;
            return sharedPreferences2;
        } catch (Exception unused2) {
            return null;
        }
    }

    public long b(String str) {
        Context context = this.f55059b;
        if (context == null) {
            return -1;
        }
        if (this.f55058a == null) {
            this.f55058a = c(context);
        }
        SharedPreferences sharedPreferences = this.f55058a;
        if (sharedPreferences == null) {
            return -1;
        }
        try {
            return sharedPreferences.getLong(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    public void d(String str, long j11) {
        Context context = this.f55059b;
        if (context != null) {
            if (this.f55058a == null) {
                this.f55058a = c(context);
            }
            SharedPreferences sharedPreferences = this.f55058a;
            if (sharedPreferences != null) {
                try {
                    sharedPreferences.edit().putLong(str, j11).apply();
                } catch (Exception unused) {
                }
            }
        }
    }
}
