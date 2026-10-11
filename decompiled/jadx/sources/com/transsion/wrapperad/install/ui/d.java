package com.transsion.wrapperad.install.ui;

import android.os.Handler;
import android.os.Looper;
import com.transsion.wrapperad.install.a;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f70305a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static AppChangeInfo f70306b;

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicBoolean f70307c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    private static final ConcurrentLinkedQueue f70308d = new ConcurrentLinkedQueue();

    /* renamed from: e  reason: collision with root package name */
    private static a f70309e;

    /* renamed from: f  reason: collision with root package name */
    private static final Handler f70310f = new Handler(Looper.getMainLooper());

    private d() {
    }

    private final void e(AppChangeInfo appChangeInfo) {
        if (appChangeInfo == null) {
            a aVar = a.f70280a;
            String k11 = k();
            aVar.a(k11 + " --> displayTask() --> info == null");
            return;
        }
        AtomicBoolean atomicBoolean = f70307c;
        if (atomicBoolean.get()) {
            a aVar2 = a.f70280a;
            String k12 = k();
            aVar2.a(k12 + " --> displayTask() --> isTaskShowing == true");
            return;
        }
        atomicBoolean.set(true);
        f70306b = appChangeInfo;
        int l11 = yx.a.f77567a.l();
        Handler handler = f70310f;
        handler.post(new b(l11));
        handler.postDelayed(new c(), ((long) l11) * 1000);
    }

    /* access modifiers changed from: private */
    public static final void f(int i11) {
        Integer num;
        a aVar = f70309e;
        if (aVar != null) {
            aVar.onAppInstalledTipStart();
        }
        a aVar2 = a.f70280a;
        String k11 = f70305a.k();
        a aVar3 = f70309e;
        if (aVar3 != null) {
            num = Integer.valueOf(aVar3.hashCode());
        } else {
            num = null;
        }
        aVar2.a(k11 + " --> displayTask() --> listener = " + num + " --> items = " + i11);
    }

    /* access modifiers changed from: private */
    public static final void g() {
        f70306b = null;
        a aVar = a.f70280a;
        d dVar = f70305a;
        String k11 = dVar.k();
        aVar.a(k11 + " --> displayTask() --> 时间到自动关闭");
        a aVar2 = f70309e;
        if (aVar2 != null) {
            aVar2.onAppInstalledTipEnd();
        }
        f70307c.set(false);
        String k12 = dVar.k();
        aVar.a(k12 + " --> displayTask() --> isTaskShowing = false");
        i(dVar, false, 1, (Object) null);
    }

    public static /* synthetic */ void i(d dVar, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        dVar.h(z10);
    }

    private final String k() {
        String simpleName = f70305a.getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void c(AppChangeInfo appChangeInfo) {
        Intrinsics.h(appChangeInfo, "info");
        f70308d.add(appChangeInfo);
        a aVar = a.f70280a;
        String k11 = k();
        String packageName = appChangeInfo.getPackageName();
        aVar.a(k11 + " --> addAppChangeInfo() --> " + packageName);
        i(this, false, 1, (Object) null);
    }

    public final void d() {
        f70309e = null;
        f70310f.removeCallbacksAndMessages((Object) null);
    }

    public final void h(boolean z10) {
        String str = null;
        if (f70306b != null) {
            a aVar = a.f70280a;
            String k11 = k();
            AppChangeInfo appChangeInfo = f70306b;
            if (appChangeInfo != null) {
                str = appChangeInfo.getPackageName();
            }
            aVar.a(k11 + " --> doNextTask() --> 正在展示 pkg = " + str + "--> 返回 ");
            return;
        }
        AppChangeInfo appChangeInfo2 = (AppChangeInfo) f70308d.poll();
        a aVar2 = a.f70280a;
        String k12 = k();
        if (appChangeInfo2 != null) {
            str = appChangeInfo2.getPackageName();
        }
        aVar2.a(k12 + " --> doNextTask() --> " + str + " --> 消息清空");
        e(appChangeInfo2);
    }

    public final AppChangeInfo j() {
        AppChangeInfo appChangeInfo = f70306b;
        if (appChangeInfo != null) {
            return appChangeInfo;
        }
        i(this, false, 1, (Object) null);
        return f70306b;
    }

    public final void l(a aVar) {
        f70309e = aVar;
    }
}
