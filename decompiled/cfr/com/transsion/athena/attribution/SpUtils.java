/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.attribution;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

public class SpUtils {
    private static SpUtils INSTANCE;
    private final Context mContext;
    private SharedPreferences mSharedPreferences;

    private SpUtils(Context context) {
        this.mContext = context = context.getApplicationContext();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static SpUtils getInstance(Context object) {
        Class<SpUtils> clazz = SpUtils.class;
        synchronized (clazz) {
            try {
                SpUtils spUtils = INSTANCE;
                if (spUtils != null) return INSTANCE;
                INSTANCE = spUtils = new SpUtils((Context)object);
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
        String string2 = "tcrypto";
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

    public boolean contains(String string2) {
        boolean bl;
        Object object = this.mSharedPreferences;
        if (object == null) {
            object = this.mContext;
            this.mSharedPreferences = object = this.getSharedPreferences((Context)object);
        }
        if ((object = this.mSharedPreferences) != null && (bl = object.contains(string2))) {
            bl = true;
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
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

