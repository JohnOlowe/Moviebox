/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.app;

import ak.a0;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import androidx.core.util.a;
import androidx.work.WorkManager;
import androidx.work.WorkManager$a;
import androidx.work.b$a;
import androidx.work.b$c;
import com.blankj.utilcode.util.t;
import com.tencent.mmkv.MMKV;
import com.tencent.tinker.entry.DefaultApplicationLike;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.baselib.config.CrashHandler;
import com.transsion.baselib.net.AppLifeStatusInterceptor;
import com.transsion.baselib.net.f;
import com.transsion.baselib.net.i;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.k;
import com.transsion.startup.StartupManager;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.startup.pref.consume.c;
import com.transsion.subroom.app.CrashGuard;
import com.transsion.subroom.app.SubRoomAppLike$a;
import java.util.concurrent.atomic.AtomicBoolean;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import nh.n;
import nh.n$a;
import nu.h;
import okhttp3.Interceptor;
import ou.a$b;
import qu.b;
import zt.e;
import zt.g;

public class SubRoomAppLike
extends DefaultApplicationLike
implements ComponentCallbacks2,
b$c,
n {
    public static final SubRoomAppLike$a Companion;
    private final String TAG;
    private volatile boolean hotfixConfigApplied;
    private final AtomicBoolean hotfixConfigApplying;
    private final Lazy isMainProcess$delegate;

    static {
        SubRoomAppLike$a subRoomAppLike$a;
        Companion = subRoomAppLike$a = new SubRoomAppLike$a(null);
    }

    public SubRoomAppLike(Application object, int n8, boolean bl, long l8, long l9, Intent intent) {
        Intrinsics.h(object, "app");
        super((Application)object, n8, bl, l8, l9, intent);
        this.TAG = "SubRoomAppLike";
        this.hotfixConfigApplying = object = new AtomicBoolean(false);
        object = new e();
        this.isMainProcess$delegate = object = LazyKt.b((Function0)object);
    }

    private static final void _get_workManagerConfiguration_$lambda$3(Throwable throwable) {
        Intrinsics.h(throwable, "throwable");
        a0.a.f(throwable);
    }

    public static /* synthetic */ boolean a() {
        return SubRoomAppLike.isMainProcess_delegate$lambda$1();
    }

    private final void applyHotfixConfig() {
        AtomicBoolean atomicBoolean = this.hotfixConfigApplying;
        boolean bl = true;
        boolean bl2 = atomicBoolean.compareAndSet(false, bl);
        if (!bl2) {
            a$a a$a = lg.a.a;
            String string2 = this.TAG;
            a$a.f(a$a, string2, "applyHotfixConfig already running, skip", false, 4, null);
            return;
        }
        try {
            this.applyHotfixConfigInternal();
            return;
        }
        finally {
            this.hotfixConfigApplying.set(false);
        }
    }

    private final void applyHotfixConfigInternal() {
        Object object = lg.a.a;
        Object object2 = this.TAG;
        int n8 = 4;
        String string2 = "applyHotfixConfig start";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        b.a();
        object = ou.a.s();
        boolean bl = ((ou.a)object).I();
        if (!bl) {
            return;
        }
        object = this.getApplication();
        object2 = zt.a.a.a();
        h.t((Context)object, (ou.c)object2);
        this.hotfixConfigApplied = true;
    }

    public static /* synthetic */ void b(Throwable throwable) {
        SubRoomAppLike._get_workManagerConfiguration_$lambda$3(throwable);
    }

    public static /* synthetic */ void c(SubRoomAppLike subRoomAppLike) {
        SubRoomAppLike.onCreate$lambda$2(subRoomAppLike);
    }

    public static /* synthetic */ void d(SubRoomAppLike subRoomAppLike) {
        SubRoomAppLike.onConnected$lambda$0(subRoomAppLike);
    }

    private final boolean isMainProcess() {
        return (Boolean)this.isMainProcess$delegate.getValue();
    }

    private static final boolean isMainProcess_delegate$lambda$1() {
        return t.e();
    }

    private static final void onConnected$lambda$0(SubRoomAppLike subRoomAppLike) {
        subRoomAppLike.applyHotfixConfig();
    }

    private static final void onCreate$lambda$2(SubRoomAppLike subRoomAppLike) {
        subRoomAppLike.applyHotfixConfig();
    }

    public androidx.work.b getWorkManagerConfiguration() {
        b$a b$a = new b$a();
        b$a = b$a.x(4);
        Object object = ((Context)this.getApplication()).getPackageName();
        Intrinsics.g(object, "getPackageName(...)");
        b$a = b$a.v((String)object);
        object = new zt.h();
        return b$a.w((a)object).a();
    }

    public void onBaseContextAttached(Context context) {
        ou.a.H(a$b.z(ou.a.s()).H("v8").t("ps").s());
        h.k(context, 10000L);
        h.u(this);
        super.onBaseContextAttached(context);
        StartupManager.g.a().A(context);
        c.a.j();
        f.a.c();
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        object = "networkCapabilities";
        Intrinsics.h(object2, (String)object);
        boolean bl = this.hotfixConfigApplied;
        if (!bl) {
            object2 = Looper.getMainLooper();
            object = new Handler((Looper)object2);
            object2 = new g(this);
            long l8 = 10000L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
    }

    public void onCreate() {
        AppStartDotState appStartDotState;
        super.onCreate();
        Object object = CrashHandler.c.a();
        Object object2 = this.getApplication();
        ((CrashHandler)object).h((Application)object2);
        object = CrashGuard.a;
        ((CrashGuard)object).b();
        boolean bl = this.isMainProcess();
        object2 = "getApplication(...)";
        if (bl) {
            object = zt.c.a;
            Object object3 = this.getApplication();
            Intrinsics.g(object3, (String)object2);
            ((zt.c)object).a((Application)object3);
            object = WorkManager.a;
            object3 = this.getApplication();
            Intrinsics.g(object3, (String)object2);
            Object object4 = this.getWorkManagerConfiguration();
            ((WorkManager$a)object).b((Context)object3, (androidx.work.b)object4);
            object = l0.a;
            object3 = Companion;
            object4 = SubRoomAppLike$a.i((SubRoomAppLike$a)object3);
            ((l0)object).F((Function0)object4);
            object4 = SubRoomAppLike$a.h((SubRoomAppLike$a)object3);
            ((l0)object).C((Function0)object4);
            object4 = SubRoomAppLike$a.j((SubRoomAppLike$a)object3);
            ((l0)object).G((Function0)object4);
            object4 = SubRoomAppLike$a.g((SubRoomAppLike$a)object3);
            ((l0)object).E((Function0)object4);
            int n8 = ((l0)object).j();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "getPlayerBufferingTimeRequest: ";
            stringBuilder.append(string2);
            stringBuilder.append(n8);
            object3 = SubRoomAppLike$a.f((SubRoomAppLike$a)object3);
            ((l0)object).D((Function0)object3);
            bl = ((l0)object).i();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("getBrandWidthRedundancyOnRequest: ");
            ((StringBuilder)object3).append(bl);
            object = xg.e.a;
            object3 = new i();
            ((xg.e)object).a((Interceptor)object3);
            object3 = new AppLifeStatusInterceptor();
            ((xg.e)object).a((Interceptor)object3);
            CacheIpPool.a.o("api6.aoneroom.com");
            object = StartupManager.g.a();
            object3 = this.getApplication();
            Intrinsics.g(object3, (String)object2);
            ((StartupManager)object).c0((Application)object3);
            object = AppStartReport.a;
            ((AppStartReport)object).l("startup_mgr_init");
            object3 = m.a;
            ((m)object3).l(this);
            object4 = this.getApplication();
            Intrinsics.g(object4, (String)object2);
            boolean n9 = ((m)object3).j((Context)object4);
            if (n9) {
                object3 = Looper.getMainLooper();
                object2 = new Handler((Looper)object3);
                object3 = new zt.f(this);
                long l8 = 10000L;
                ((Handler)object2).postDelayed((Runnable)object3, l8);
            }
            object2 = com.transsion.baselib.report.launch.b.a.b();
            object3 = "dark_mode_follow_sys";
            n8 = 0;
            object4 = null;
            boolean bl2 = ((MMKV)object2).getBoolean((String)object3, false);
            if (!bl2) {
                int n10 = 2;
                androidx.appcompat.app.f.O(n10);
            }
            object2 = this.getApplication();
            object3 = l.a;
            ((Application)object2).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)object3);
            object2 = "app_create_init";
            ((AppStartReport)object).l((String)object2);
        } else {
            object = StartupManager.g.a();
            Application application = this.getApplication();
            Intrinsics.g(application, (String)object2);
            ((StartupManager)object).V(application);
        }
        object = AppStartReport.a;
        object2 = appStartDotState;
        appStartDotState = new AppStartDotState("app_end", 0L, 2, null);
        ((AppStartReport)object).f(appStartDotState);
        k.b(null, 1, null);
    }

    public void onDisconnected() {
    }

    public void onTrimMemory(int n8) {
        StartupManager startupManager = StartupManager.g.a();
        boolean bl = this.isMainProcess();
        startupManager.j0(n8, bl);
    }
}

