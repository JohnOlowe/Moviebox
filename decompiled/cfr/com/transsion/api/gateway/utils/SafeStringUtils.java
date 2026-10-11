/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

public class SafeStringUtils {
    private static SafeStringUtils INSTANCE;
    public static final String SP_APPID = "appid";
    public static final String SP_CONFIG = "gateway_config_v1";
    public static final String SP_LAST_CONFIG_SYNC_TIME = "last_config_sync_time";
    public static final String SP_NAME = "gate_way";
    private Context mContext;
    private SharedPreferences mSharedPreferences;

    private SafeStringUtils(Context context) {
        this.mContext = context = context.getApplicationContext();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static SafeStringUtils getInstance(Context object) {
        Class<SafeStringUtils> clazz = SafeStringUtils.class;
        synchronized (clazz) {
            try {
                SafeStringUtils safeStringUtils = INSTANCE;
                if (safeStringUtils != null) return INSTANCE;
                INSTANCE = safeStringUtils = new SafeStringUtils((Context)object);
                return INSTANCE;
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
    private SharedPreferences getSharedPreferences(Context object) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        String string2 = SP_NAME;
        if (n8 < n9) {
            SharedPreferences sharedPreferences = this.mSharedPreferences;
            if (sharedPreferences != null) {
                return sharedPreferences;
            }
            if (object == null) {
                return null;
            }
            try {
                this.mSharedPreferences = object = ((Context)object).getSharedPreferences(string2, 0);
                return this.mSharedPreferences;
            }
            catch (Exception exception) {
                return this.mSharedPreferences;
            }
        }
        try {
            this.mSharedPreferences = object = ((Context)object).getSharedPreferences(string2, 0);
            return object;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public int getInt(String string2) {
        Object object = this.mContext;
        int n8 = -1;
        if (object == null) {
            return n8;
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            this.mSharedPreferences = object = this.getSharedPreferences((Context)object);
        }
        if ((object = this.mSharedPreferences) == null) {
            return n8;
        }
        sharedPreferences = null;
        try {
            return object.getInt(string2, 0);
        }
        catch (Exception exception) {
            return n8;
        }
    }

    public long getLong(String string2) {
        Object object = this.mContext;
        long l8 = -1;
        if (object == null) {
            return l8;
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            this.mSharedPreferences = object = this.getSharedPreferences((Context)object);
        }
        if ((object = this.mSharedPreferences) == null) {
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

    public String getString(String string2) {
        Object object = this.mContext;
        String string3 = "";
        if (object == null) {
            return string3;
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            this.mSharedPreferences = object = this.getSharedPreferences((Context)object);
        }
        if ((object = this.mSharedPreferences) == null) {
            return string3;
        }
        try {
            return object.getString(string2, string3);
        }
        catch (Exception exception) {
            return string3;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void saveInt(String object, int n8) {
        Object object2 = this.mContext;
        if (object2 == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            this.mSharedPreferences = object2 = this.getSharedPreferences((Context)object2);
        }
        if ((object2 = this.mSharedPreferences) == null) {
            return;
        }
        try {
            object2 = object2.edit();
        }
        catch (Exception exception) {
            return;
        }
        object = object2.putInt((String)object, n8);
        object.apply();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void saveLong(String object, long l8) {
        Object object2 = this.mContext;
        if (object2 == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            this.mSharedPreferences = object2 = this.getSharedPreferences((Context)object2);
        }
        if ((object2 = this.mSharedPreferences) == null) {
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void saveString(String object, String string2) {
        Object object2 = this.mContext;
        if (object2 == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            this.mSharedPreferences = object2 = this.getSharedPreferences((Context)object2);
        }
        if ((object2 = this.mSharedPreferences) == null) {
            return;
        }
        try {
            object2 = object2.edit();
        }
        catch (Exception exception) {
            return;
        }
        object = object2.putString((String)object, string2);
        object.apply();
    }
}

