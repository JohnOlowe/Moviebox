/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;
import java.util.Set;

public class f {
    private static Map c;
    private static final Set d;
    private static final Object e;
    private static Context f;
    private SharedPreferences a;
    private SharedPreferences.Editor b;

    static {
        Cloneable cloneable;
        c = cloneable = new Cloneable();
        cloneable = new Cloneable(0);
        d = cloneable;
        e = null;
        f = null;
    }

    private f(String object) {
        Context context = f;
        if (context != null) {
            this.a = object = context.getSharedPreferences((String)object, 0);
            if (object != null) {
                this.b = object = object.edit();
            }
        }
    }

    public static void a(Context context) {
        f = context;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static f e(String object) {
        Class<f> clazz = f.class;
        synchronized (clazz) {
            Throwable throwable2;
            block4: {
                Object object2;
                block5: {
                    try {
                        boolean bl = TextUtils.isEmpty((CharSequence)object);
                        if (bl) break block4;
                        object2 = c;
                        object2 = object2.get(object);
                        if ((object2 = (f)object2) != null) break block5;
                        object2 = new f((String)object);
                        Map map2 = c;
                        map2.put(object, object2);
                    }
                    catch (Throwable throwable2) {}
                }
                return object2;
            }
            String string2 = "please make sure you have valid file name";
            object = new RuntimeException(string2);
            throw object;
            throw throwable2;
        }
    }

    public boolean b(String string2) {
        SharedPreferences sharedPreferences;
        boolean bl = TextUtils.isEmpty(string2);
        boolean bl2 = false;
        if (!bl && (sharedPreferences = this.a) != null) {
            bl2 = sharedPreferences.getBoolean(string2, false);
        }
        return bl2;
    }

    public boolean c(String string2, boolean bl) {
        SharedPreferences sharedPreferences;
        boolean bl2 = TextUtils.isEmpty(string2);
        if (!bl2 && (sharedPreferences = this.a) != null) {
            bl = sharedPreferences.getBoolean(string2, bl);
        }
        return bl;
    }

    public float d(String string2, float f9) {
        SharedPreferences sharedPreferences;
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl && (sharedPreferences = this.a) != null) {
            f9 = sharedPreferences.getFloat(string2, f9);
        }
        return f9;
    }

    public int f(String string2, int n8) {
        SharedPreferences sharedPreferences;
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl && (sharedPreferences = this.a) != null) {
            n8 = sharedPreferences.getInt(string2, n8);
        }
        return n8;
    }

    public long g(String string2) {
        SharedPreferences sharedPreferences;
        boolean bl = TextUtils.isEmpty(string2);
        long l8 = 0L;
        if (!bl && (sharedPreferences = this.a) != null) {
            l8 = sharedPreferences.getLong(string2, l8);
        }
        return l8;
    }

    public long h(String string2, long l8) {
        SharedPreferences sharedPreferences;
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl && (sharedPreferences = this.a) != null) {
            l8 = sharedPreferences.getLong(string2, l8);
        }
        return l8;
    }

    public String i(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        String string3 = "";
        if (!bl) {
            string3 = this.j(string2, string3);
        }
        return string3;
    }

    public String j(String string2, String string3) {
        SharedPreferences sharedPreferences;
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl && (sharedPreferences = this.a) != null) {
            string3 = sharedPreferences.getString(string2, string3);
        }
        return string3;
    }

    public Set k(String string2, Set set) {
        SharedPreferences sharedPreferences;
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl && (sharedPreferences = this.a) != null) {
            set = sharedPreferences.getStringSet(string2, set);
        }
        return set;
    }

    public void l(String object, boolean bl) {
        SharedPreferences.Editor editor;
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        if (!bl2 && (editor = this.b) != null) {
            editor.putBoolean((String)object, bl);
            object = this.b;
            object.apply();
        }
    }

    public void m(String object, float f9) {
        SharedPreferences.Editor editor;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl && (editor = this.b) != null) {
            editor.putFloat((String)object, f9);
            object = this.b;
            object.apply();
        }
    }

    public void n(String object, int n8) {
        SharedPreferences.Editor editor;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl && (editor = this.b) != null) {
            editor.putInt((String)object, n8);
            object = this.b;
            object.apply();
        }
    }

    public void o(String object, long l8) {
        SharedPreferences.Editor editor;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl && (editor = this.b) != null) {
            editor.putLong((String)object, l8);
            object = this.b;
            object.apply();
        }
    }

    public void p(String object, String string2) {
        SharedPreferences.Editor editor;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl && !(bl = TextUtils.isEmpty(string2)) && (editor = this.b) != null) {
            editor.putString((String)object, string2);
            object = this.b;
            object.apply();
        }
    }

    public void q(String object, Set set) {
        SharedPreferences.Editor editor;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl && (editor = this.b) != null) {
            editor.putStringSet((String)object, set);
            object = this.b;
            object.apply();
        }
    }

    public void r(String object) {
        SharedPreferences.Editor editor = this.b;
        if (editor != null) {
            editor.remove((String)object);
            object = this.b;
            object.apply();
        }
    }
}

