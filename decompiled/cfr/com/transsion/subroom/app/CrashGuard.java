/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.app;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

public final class CrashGuard {
    public static final CrashGuard a;
    private static boolean b;
    private static boolean c;
    private static int d;

    static {
        CrashGuard crashGuard;
        a = crashGuard = new CrashGuard();
        d = -1;
    }

    private CrashGuard() {
    }

    public static /* synthetic */ void a() {
        CrashGuard.c();
    }

    private static final void c() {
        a.d();
    }

    private final void d() {
        CrashGuard.nativeInstall();
        boolean bl = true;
        try {
            c = bl;
        }
        catch (Throwable throwable) {
            CharSequence charSequence = new StringBuilder();
            String string2 = "install error: ";
            charSequence.append(string2);
            charSequence.append(throwable);
            String string3 = charSequence.toString();
            charSequence = "signalGuard";
            Log.e((String)charSequence, string3);
        }
    }

    private final native int nCheckEnv();

    private static final native void nativeInstall();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b() {
        Object object;
        Object object4;
        int n8 = 1;
        Object object2 = "signalGuard";
        int n9 = b;
        if (n9 != 0) {
            return;
        }
        Object object3 = "or_signal";
        try {
            System.loadLibrary((String)object3);
            b = n8;
        }
        catch (Throwable throwable) {
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("loadLibrary error: ");
            ((StringBuilder)object3).append(throwable);
            String string2 = ((StringBuilder)object3).toString();
            Log.e((String)object2, string2);
            return;
        }
        try {
            d = n9 = this.nCheckEnv();
            object3 = com.transsion.baselib.report.launch.b.a;
            object3 = ((b)object3).b();
            object4 = "s_env";
            int n10 = d;
            ((MMKV)object3).putInt((String)object4, n10);
        }
        catch (Throwable throwable) {
            object4 = new StringBuilder();
            object = "nCheckEnv error: ";
            ((StringBuilder)object4).append((String)object);
            ((StringBuilder)object4).append(throwable);
            object3 = ((StringBuilder)object4).toString();
            Log.e((String)object2, (String)object3);
        }
        this.d();
        object3 = Looper.getMainLooper();
        object2 = new Handler((Looper)object3);
        long l8 = 300L;
        object3 = l8;
        long l9 = 1000L;
        object4 = l9;
        long l10 = 5000L;
        object = l10;
        long l11 = 15000L;
        Long l12 = l11;
        int n11 = 4;
        Object[] objectArray = new Long[n11];
        objectArray[0] = object3;
        objectArray[n8] = object4;
        objectArray[2] = object;
        n8 = 3;
        objectArray[n8] = l12;
        Iterator iterator = ((Iterable)CollectionsKt.o(objectArray)).iterator();
        while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object3 = (Number)iterator.next();
            l8 = ((Number)object3).longValue();
            object = new zt.b();
            ((Handler)object2).postDelayed((Runnable)object, l8);
        }
        return;
    }
}

