/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import com.transsion.core.utils.ToastUtil$1;
import com.transsion.core.utils.ToastUtil$2;
import com.transsion.core.utils.ToastUtil$a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import qk.a;

public class ToastUtil {
    private static Handler a;
    private static Toast b;
    private static Field c;
    private static Field d;

    static {
        Object object = Looper.getMainLooper();
        AnnotatedElement annotatedElement = new Handler((Looper)object);
        a = annotatedElement;
        b = null;
        annotatedElement = Toast.class;
        object = "mTN";
        annotatedElement = ((Class)annotatedElement).getDeclaredField((String)object);
        c = annotatedElement;
        boolean bl = true;
        ((AccessibleObject)annotatedElement).setAccessible(bl);
        annotatedElement = c;
        annotatedElement = ((Field)annotatedElement).getType();
        String string2 = "mHandler";
        annotatedElement = ((Class)annotatedElement).getDeclaredField(string2);
        d = annotatedElement;
        try {
            ((AccessibleObject)annotatedElement).setAccessible(bl);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    static /* synthetic */ Toast a() {
        return b;
    }

    static /* synthetic */ Toast b(Toast toast) {
        b = toast;
        return toast;
    }

    static /* synthetic */ void c(Toast toast) {
        ToastUtil.d(toast);
    }

    private static void d(Toast object) {
        block10: {
            boolean bl;
            Object object2 = c;
            object = ((Field)object2).get(object);
            object2 = d;
            object2 = ((Field)object2).get(object);
            object2 = (Handler)object2;
            if (object2 == null || (bl = object2 instanceof ToastUtil$a)) break block10;
            Field field = d;
            ToastUtil$a toastUtil$a = new ToastUtil$a((Handler)object2);
            try {
                field.set(object, toastUtil$a);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void e(int n8) {
        Context context = qk.a.a();
        if (n8 <= 0) {
            return;
        }
        Handler handler = a;
        ToastUtil$1 toastUtil$1 = new ToastUtil$1(n8, context);
        handler.post(toastUtil$1);
    }

    public static void f(String string2) {
        Context context = qk.a.a();
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return;
        }
        Handler handler = a;
        ToastUtil$2 toastUtil$2 = new ToastUtil$2(string2, context);
        handler.post(toastUtil$2);
    }
}

