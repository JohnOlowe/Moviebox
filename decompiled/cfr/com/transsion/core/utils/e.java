/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.lang.reflect.Method;
import qk.a;

public class e {
    public static int a(float f9) {
        float f10 = e.b();
        return (int)(f9 * f10 + 0.5f);
    }

    public static float b() {
        DisplayMetrics displayMetrics = e.d();
        if (displayMetrics == null) {
            return -1.0f;
        }
        return displayMetrics.density;
    }

    public static float c() {
        DisplayMetrics displayMetrics = e.d();
        if (displayMetrics == null) {
            return -1.0f;
        }
        return displayMetrics.scaledDensity;
    }

    private static DisplayMetrics d() {
        String string2;
        int n8 = 1;
        Object object = a.a();
        if (object == null) {
            return null;
        }
        object = ((WindowManager)a.a().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object object2 = "android.view.Display";
        try {
            object2 = Class.forName((String)object2);
            string2 = "getRealMetrics";
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
        Class[] classArray = new Class[n8];
        Class<DisplayMetrics> clazz = DisplayMetrics.class;
        classArray[0] = clazz;
        object2 = ((Class)object2).getMethod(string2, classArray);
        Object[] objectArray = new Object[n8];
        objectArray[0] = displayMetrics;
        ((Method)object2).invoke(object, objectArray);
        return displayMetrics;
    }

    public static int e() {
        Context context = a.a();
        if (context == null) {
            return -1;
        }
        return e.d().heightPixels;
    }

    public static int f() {
        Context context = a.a();
        if (context == null) {
            return -1;
        }
        return e.d().widthPixels;
    }

    public static int g(float f9) {
        float f10 = e.c();
        return (int)(f9 * f10 + 0.5f);
    }
}

