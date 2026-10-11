package com.transsion.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: source */
public class f {

    /* renamed from: c  reason: collision with root package name */
    private static Map f53232c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final Set f53233d = new HashSet(0);

    /* renamed from: e  reason: collision with root package name */
    private static final Object f53234e = null;

    /* renamed from: f  reason: collision with root package name */
    private static Context f53235f = null;

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f53236a;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences.Editor f53237b;

    private f(String str) {
        Context context = f53235f;
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            this.f53236a = sharedPreferences;
            if (sharedPreferences != null) {
                this.f53237b = sharedPreferences.edit();
            }
        }
    }

    public static void a(Context context) {
        f53235f = context;
    }

    public static synchronized f e(String str) {
        f fVar;
        synchronized (f.class) {
            if (!TextUtils.isEmpty(str)) {
                fVar = (f) f53232c.get(str);
                if (fVar == null) {
                    fVar = new f(str);
                    f53232c.put(str, fVar);
                }
            } else {
                throw new RuntimeException("please make sure you have valid file name");
            }
        }
        return fVar;
    }

    public boolean b(String str) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return false;
        }
        return sharedPreferences.getBoolean(str, false);
    }

    public boolean c(String str, boolean z10) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return z10;
        }
        return sharedPreferences.getBoolean(str, z10);
    }

    public float d(String str, float f11) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return f11;
        }
        return sharedPreferences.getFloat(str, f11);
    }

    public int f(String str, int i11) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return i11;
        }
        return sharedPreferences.getInt(str, i11);
    }

    public long g(String str) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return 0;
        }
        return sharedPreferences.getLong(str, 0);
    }

    public long h(String str, long j11) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return j11;
        }
        return sharedPreferences.getLong(str, j11);
    }

    public String i(String str) {
        if (!TextUtils.isEmpty(str)) {
            return j(str, "");
        }
        return "";
    }

    public String j(String str, String str2) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return str2;
        }
        return sharedPreferences.getString(str, str2);
    }

    public Set k(String str, Set set) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.f53236a) == null) {
            return set;
        }
        return sharedPreferences.getStringSet(str, set);
    }

    public void l(String str, boolean z10) {
        SharedPreferences.Editor editor;
        if (!TextUtils.isEmpty(str) && (editor = this.f53237b) != null) {
            editor.putBoolean(str, z10);
            this.f53237b.apply();
        }
    }

    public void m(String str, float f11) {
        SharedPreferences.Editor editor;
        if (!TextUtils.isEmpty(str) && (editor = this.f53237b) != null) {
            editor.putFloat(str, f11);
            this.f53237b.apply();
        }
    }

    public void n(String str, int i11) {
        SharedPreferences.Editor editor;
        if (!TextUtils.isEmpty(str) && (editor = this.f53237b) != null) {
            editor.putInt(str, i11);
            this.f53237b.apply();
        }
    }

    public void o(String str, long j11) {
        SharedPreferences.Editor editor;
        if (!TextUtils.isEmpty(str) && (editor = this.f53237b) != null) {
            editor.putLong(str, j11);
            this.f53237b.apply();
        }
    }

    public void p(String str, String str2) {
        SharedPreferences.Editor editor;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (editor = this.f53237b) != null) {
            editor.putString(str, str2);
            this.f53237b.apply();
        }
    }

    public void q(String str, Set set) {
        SharedPreferences.Editor editor;
        if (!TextUtils.isEmpty(str) && (editor = this.f53237b) != null) {
            editor.putStringSet(str, set);
            this.f53237b.apply();
        }
    }

    public void r(String str) {
        SharedPreferences.Editor editor = this.f53237b;
        if (editor != null) {
            editor.remove(str);
            this.f53237b.apply();
        }
    }
}
