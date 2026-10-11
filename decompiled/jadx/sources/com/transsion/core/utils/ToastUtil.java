package com.transsion.core.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import java.lang.reflect.Field;

/* compiled from: source */
public class ToastUtil {

    /* renamed from: a  reason: collision with root package name */
    private static Handler f53227a = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static Toast f53228b = null;

    /* renamed from: c  reason: collision with root package name */
    private static Field f53229c;

    /* renamed from: d  reason: collision with root package name */
    private static Field f53230d;

    /* compiled from: source */
    private static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private Handler f53231a;

        a(Handler handler) {
            this.f53231a = handler;
        }

        public void dispatchMessage(Message message) {
            try {
                super.dispatchMessage(message);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public void handleMessage(Message message) {
            this.f53231a.handleMessage(message);
        }
    }

    static {
        try {
            Field declaredField = Toast.class.getDeclaredField("mTN");
            f53229c = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = f53229c.getType().getDeclaredField("mHandler");
            f53230d = declaredField2;
            declaredField2.setAccessible(true);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static void d(Toast toast) {
        try {
            Object obj = f53229c.get(toast);
            Handler handler = (Handler) f53230d.get(obj);
            if (handler != null && !(handler instanceof a)) {
                f53230d.set(obj, new a(handler));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static void e(final int i11) {
        final Context a11 = qk.a.a();
        if (i11 > 0) {
            f53227a.post(new Runnable() {
                public void run() {
                    if (ToastUtil.f53228b != null) {
                        ToastUtil.f53228b.setText(i11);
                        ToastUtil.f53228b.setDuration(0);
                        ToastUtil.d(ToastUtil.f53228b);
                    } else {
                        Toast unused = ToastUtil.f53228b = Toast.makeText(a11.getApplicationContext(), i11, 0);
                    }
                    ToastUtil.f53228b.show();
                }
            });
        }
    }

    public static void f(final String str) {
        final Context a11 = qk.a.a();
        if (!TextUtils.isEmpty(str)) {
            f53227a.post(new Runnable() {
                public void run() {
                    if (ToastUtil.f53228b != null) {
                        ToastUtil.f53228b.setText(str);
                        ToastUtil.f53228b.setDuration(0);
                        ToastUtil.d(ToastUtil.f53228b);
                    } else {
                        Toast unused = ToastUtil.f53228b = Toast.makeText(a11.getApplicationContext(), str, 0);
                    }
                    ToastUtil.f53228b.show();
                }
            });
        }
    }
}
