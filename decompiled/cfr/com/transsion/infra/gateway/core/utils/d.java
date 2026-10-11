/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

public class d {
    private static d c;
    private SharedPreferences a;
    private Context b;

    private d(Context context) {
        this.b = context = context.getApplicationContext();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d a(Context object) {
        Class<d> clazz = d.class;
        synchronized (clazz) {
            try {
                d d9 = c;
                if (d9 != null) return c;
                c = d9 = new d((Context)object);
                return c;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private SharedPreferences c(Context object) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        String string2 = "gateway_core";
        if (n8 < n9) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences != null) {
                return sharedPreferences;
            }
            if (object == null) {
                return null;
            }
            try {
                this.a = object = ((Context)object).getSharedPreferences(string2, 0);
                return this.a;
            }
            catch (Exception exception) {
                return this.a;
            }
        }
        try {
            this.a = object = ((Context)object).getSharedPreferences(string2, 0);
            return object;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public long b(String string2) {
        Object object = this.b;
        long l8 = -1;
        if (object == null) {
            return l8;
        }
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null) {
            this.a = object = this.c((Context)object);
        }
        if ((object = this.a) == null) {
            return l8;
        }
        long l9 = 0L;
        try {
            return object.getLong(string2, l9);
        }
        catch (Exception exception) {
            return l8;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void d(String object, long l8) {
        Object object2 = this.b;
        if (object2 == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null) {
            this.a = object2 = this.c((Context)object2);
        }
        if ((object2 = this.a) == null) {
            return;
        }
        try {
            object2 = object2.edit();
        }
        catch (Exception exception) {
            return;
        }
        object = object2.putLong((String)object, l8);
        object.apply();
    }
}

