package com.transsion.wrapperad.install;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.u;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b implements f {

    /* renamed from: a  reason: collision with root package name */
    public static final b f70281a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static Context f70282b;

    /* renamed from: c  reason: collision with root package name */
    private static AppChangeReceiver f70283c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f70284d;

    private b() {
    }

    private final String a() {
        String simpleName = b.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final void c() {
        if (!f70284d) {
            f70283c = new AppChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addDataScheme("package");
            Context context = null;
            if (Build.VERSION.SDK_INT >= 33) {
                Context context2 = f70282b;
                if (context2 == null) {
                    Intrinsics.z("appContext");
                } else {
                    context = context2;
                }
                Intent unused = context.registerReceiver(f70283c, intentFilter, 4);
            } else {
                Context context3 = f70282b;
                if (context3 == null) {
                    Intrinsics.z("appContext");
                } else {
                    context = context3;
                }
                context.registerReceiver(f70283c, intentFilter);
            }
            f70284d = true;
        }
    }

    private final void d() {
        if (f70284d) {
            AppChangeReceiver appChangeReceiver = f70283c;
            if (appChangeReceiver != null) {
                try {
                    Context context = f70282b;
                    if (context == null) {
                        Intrinsics.z("appContext");
                        context = null;
                    }
                    context.unregisterReceiver(appChangeReceiver);
                } catch (IllegalArgumentException unused) {
                }
            }
            f70283c = null;
            f70284d = false;
        }
    }

    public final void b(Application application) {
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        f70282b = application.getApplicationContext();
        g0.f10961i.a().getLifecycle().a(this);
        a aVar = a.f70280a;
        String a11 = a();
        aVar.a(a11 + " --> init() --> 初始化成功");
    }

    public /* synthetic */ void onCreate(u uVar) {
        e.a(this, uVar);
    }

    public /* synthetic */ void onDestroy(u uVar) {
        e.b(this, uVar);
    }

    public /* synthetic */ void onPause(u uVar) {
        e.c(this, uVar);
    }

    public /* synthetic */ void onResume(u uVar) {
        e.d(this, uVar);
    }

    public void onStart(u uVar) {
        Intrinsics.h(uVar, "owner");
        d();
        c();
    }

    public void onStop(u uVar) {
        Intrinsics.h(uVar, "owner");
        d();
    }
}
