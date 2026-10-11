package com.transsion.athena.attribution;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* compiled from: source */
public class SpUtils {
    private static SpUtils INSTANCE;
    private final Context mContext;
    private SharedPreferences mSharedPreferences;

    private SpUtils(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static synchronized SpUtils getInstance(Context context) {
        SpUtils spUtils;
        synchronized (SpUtils.class) {
            try {
                if (INSTANCE == null) {
                    INSTANCE = new SpUtils(context);
                }
                spUtils = INSTANCE;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        return spUtils;
    }

    private SharedPreferences getSharedPreferences(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            SharedPreferences sharedPreferences = this.mSharedPreferences;
            if (sharedPreferences != null) {
                return sharedPreferences;
            }
            if (context == null) {
                return null;
            }
            try {
                this.mSharedPreferences = context.getSharedPreferences(AttrConstant.SP_NAME, 0);
            } catch (Exception unused) {
            }
            return this.mSharedPreferences;
        }
        try {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(AttrConstant.SP_NAME, 0);
            this.mSharedPreferences = sharedPreferences2;
            return sharedPreferences2;
        } catch (Exception unused2) {
            return null;
        }
    }

    public boolean contains(String str) {
        if (this.mSharedPreferences == null) {
            this.mSharedPreferences = getSharedPreferences(this.mContext);
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null || !sharedPreferences.contains(str)) {
            return false;
        }
        return true;
    }

    public int getInt(String str) {
        Context context = this.mContext;
        if (context == null) {
            return -1;
        }
        if (this.mSharedPreferences == null) {
            this.mSharedPreferences = getSharedPreferences(context);
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            return -1;
        }
        try {
            return sharedPreferences.getInt(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    public String getString(String str) {
        Context context = this.mContext;
        if (context == null) {
            return "";
        }
        if (this.mSharedPreferences == null) {
            this.mSharedPreferences = getSharedPreferences(context);
        }
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            return "";
        }
        try {
            return sharedPreferences.getString(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public void saveInt(String str, int i11) {
        Context context = this.mContext;
        if (context != null) {
            if (this.mSharedPreferences == null) {
                this.mSharedPreferences = getSharedPreferences(context);
            }
            SharedPreferences sharedPreferences = this.mSharedPreferences;
            if (sharedPreferences != null) {
                try {
                    sharedPreferences.edit().putInt(str, i11).apply();
                } catch (Exception unused) {
                }
            }
        }
    }

    public void saveString(String str, String str2) {
        Context context = this.mContext;
        if (context != null) {
            if (this.mSharedPreferences == null) {
                this.mSharedPreferences = getSharedPreferences(context);
            }
            SharedPreferences sharedPreferences = this.mSharedPreferences;
            if (sharedPreferences != null) {
                try {
                    sharedPreferences.edit().putString(str, str2).apply();
                } catch (Exception unused) {
                }
            }
        }
    }
}
