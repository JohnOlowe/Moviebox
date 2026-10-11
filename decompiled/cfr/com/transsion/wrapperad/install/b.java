/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.u;
import com.transsion.wrapperad.install.AppChangeReceiver;
import com.transsion.wrapperad.install.a;
import kotlin.jvm.internal.Intrinsics;

public final class b
implements f {
    public static final b a;
    private static Context b;
    private static AppChangeReceiver c;
    private static boolean d;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    private final String a() {
        String string2 = b.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void c() {
        boolean bl = d;
        if (bl) {
            return;
        }
        Object object = new AppChangeReceiver();
        c = object;
        object = new IntentFilter();
        ((IntentFilter)object).addAction("android.intent.action.PACKAGE_ADDED");
        ((IntentFilter)object).addAction("android.intent.action.PACKAGE_REMOVED");
        ((IntentFilter)object).addAction("android.intent.action.PACKAGE_REPLACED");
        Object object2 = "package";
        ((IntentFilter)object).addDataScheme((String)object2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        Object object3 = null;
        String string2 = "appContext";
        if (n8 >= n9) {
            object2 = b;
            if (object2 == null) {
                Intrinsics.z(string2);
            } else {
                object3 = object2;
            }
            object2 = c;
            n9 = 4;
            com.bytedance.sdk.openadsdk.core.settings.a.a((Context)object3, (BroadcastReceiver)object2, (IntentFilter)object, n9);
        } else {
            object2 = b;
            if (object2 == null) {
                Intrinsics.z(string2);
            } else {
                object3 = object2;
            }
            object2 = c;
            ((Context)object3).registerReceiver((BroadcastReceiver)object2, (IntentFilter)object);
        }
        d = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void d() {
        boolean bl = d;
        if (!bl) {
            return;
        }
        AppChangeReceiver appChangeReceiver = c;
        if (appChangeReceiver != null) {
            try {
                Object object = b;
                if (object == null) {
                    object = "appContext";
                    Intrinsics.z((String)object);
                    object = null;
                }
                ((Context)object).unregisterReceiver(appChangeReceiver);
            }
            catch (IllegalArgumentException illegalArgumentException) {}
        }
        c = null;
        d = false;
    }

    public final void b(Application object) {
        Intrinsics.h(object, "application");
        b = ((Context)object).getApplicationContext();
        g0.i.a().getLifecycle().a(this);
        object = com.transsion.wrapperad.install.a.a;
        String string2 = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> init() --> \u521d\u59cb\u5316\u6210\u529f");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        e.b(this, u8);
    }

    public /* synthetic */ void onPause(u u8) {
        e.c(this, u8);
    }

    public /* synthetic */ void onResume(u u8) {
        e.d(this, u8);
    }

    public void onStart(u u8) {
        Intrinsics.h(u8, "owner");
        this.d();
        this.c();
    }

    public void onStop(u u8) {
        Intrinsics.h(u8, "owner");
        this.d();
    }
}

