package com.transsion.baselib.report;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import com.cloud.tmc.miniutils.constant.TimeConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.mb.config.manager.ConfigBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import sm.f;
import yg.b;

/* compiled from: source */
public final class l implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public static final l f1671a = new l();

    /* renamed from: b  reason: collision with root package name */
    private static final CopyOnWriteArrayList f1672b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f1673c = LazyKt.b(new k());

    /* renamed from: d  reason: collision with root package name */
    private static int f1674d;

    /* renamed from: e  reason: collision with root package name */
    private static long f1675e;

    /* renamed from: f  reason: collision with root package name */
    private static int f1676f;

    /* renamed from: g  reason: collision with root package name */
    private static Boolean f1677g;

    /* compiled from: source */
    public interface a {
        void onBackgroundStatusChange(boolean z10);
    }

    private l() {
    }

    private final void c(Activity activity) {
        int i11 = f1674d + 1;
        f1674d = i11;
        if (i11 == 1) {
            j(false, activity);
        }
        int i12 = f1674d;
        Log.e("yy", "onActivityStarted  activity:" + activity + "  resumedActivityCount " + i12);
    }

    static /* synthetic */ void d(l lVar, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            activity = null;
        }
        lVar.c(activity);
    }

    private final void e(Activity activity) {
        int i11 = f1674d - 1;
        f1674d = i11;
        if (i11 == 0) {
            j(true, activity);
            f1675e = System.currentTimeMillis();
        }
        Log.e("yy", "onActivityStopped  activity:" + activity + " resumedActivityCount " + f1674d);
    }

    static /* synthetic */ void f(l lVar, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            activity = null;
        }
        lVar.e(activity);
    }

    /* access modifiers changed from: private */
    public static final CopyOnWriteArrayList i() {
        return new CopyOnWriteArrayList();
    }

    private final void j(boolean z10, Activity activity) {
        h.f52571a.f(z10);
        b.f27678a.j(Boolean.valueOf(z10));
        for (a onBackgroundStatusChange : n()) {
            onBackgroundStatusChange.onBackgroundStatusChange(z10);
        }
    }

    private final void k() {
        try {
            Iterator it = f1672b.iterator();
            Intrinsics.g(it, "iterator(...)");
            int i11 = 0;
            while (it.hasNext()) {
                Activity activity = (Activity) it.next();
                try {
                    if (!activity.isDestroyed()) {
                        if (activity.isFinishing()) {
                        }
                    }
                    a.C0299a aVar = lg.a.f27369a;
                    String simpleName = activity.getClass().getSimpleName();
                    aVar.c("RoomActivityLifecycleCallbacks", "cleanup destroyed activity: " + simpleName, true);
                    it.remove();
                } catch (Exception e11) {
                    a.C0299a aVar2 = lg.a.f27369a;
                    String message = e11.getMessage();
                    aVar2.x("RoomActivityLifecycleCallbacks", "check activity state failed, remove it: " + message, true);
                    it.remove();
                }
                i11++;
            }
            if (i11 > 0) {
                a.C0299a aVar3 = lg.a.f27369a;
                aVar3.c("RoomActivityLifecycleCallbacks", "cleaned " + i11 + " destroyed activities", true);
            }
        } catch (Exception e12) {
            a.C0299a aVar4 = lg.a.f27369a;
            String message2 = e12.getMessage();
            aVar4.i("RoomActivityLifecycleCallbacks", "cleanupDestroyedActivities failed: " + message2, true);
        }
    }

    private final List n() {
        return (List) f1673c.getValue();
    }

    public final int b() {
        return f1672b.size();
    }

    public final boolean g(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (n().contains(aVar)) {
            return false;
        }
        return n().add(aVar);
    }

    public final void h() {
        d(this, (Activity) null, 1, (Object) null);
    }

    public final void l() {
        CopyOnWriteArrayList copyOnWriteArrayList = f1672b;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            Intrinsics.g(it, "iterator(...)");
            while (it.hasNext()) {
                Activity activity = (Activity) it.next();
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    try {
                        activity.finish();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            f1672b.clear();
        }
    }

    public final List m() {
        return f1672b;
    }

    public final Activity o() {
        return p(0);
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        Log.e("yy", "onActivityCreated  activity:" + activity);
        if (!(activity instanceof f)) {
            f1672b.add(activity);
        }
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "activity");
        Log.e("yy", "onActivityDestroyed  activity:" + activity);
        if (!(activity instanceof f)) {
            try {
                f1672b.remove(activity);
            } catch (Exception e11) {
                a.C0299a aVar = lg.a.f27369a;
                String message = e11.getMessage();
                aVar.i("RoomActivityLifecycleCallbacks", "remove activity from stack failed: " + message, true);
                Iterator it = f1672b.iterator();
                Intrinsics.g(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        if (it.next() == activity) {
                            it.remove();
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            k();
        }
    }

    public void onActivityPaused(Activity activity) {
        Intrinsics.h(activity, "activity");
        Log.e("yy", "onActivityPaused  activity:" + activity);
        if (f1672b.size() > 10) {
            k();
        }
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "activity");
        Log.e("yy", "onActivityResumed  activity:" + activity);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        Intrinsics.h(activity, "activity");
        if (!(activity instanceof f)) {
            c(activity);
        }
    }

    public void onActivityStopped(Activity activity) {
        Intrinsics.h(activity, "activity");
        if (!(activity instanceof f)) {
            e(activity);
        }
    }

    public final Activity p(int i11) {
        CopyOnWriteArrayList copyOnWriteArrayList = f1672b;
        if (copyOnWriteArrayList.isEmpty()) {
            return null;
        }
        int size = copyOnWriteArrayList.size();
        int i12 = (size - 1) - i11;
        if (i12 < 0 || i12 >= size) {
            return null;
        }
        return (Activity) copyOnWriteArrayList.get(i12);
    }

    public final boolean q() {
        if (f1674d == 0) {
            return true;
        }
        return false;
    }

    public final boolean r() {
        int i11 = f1676f;
        if (i11 == 1) {
            return true;
        }
        if (i11 != 2) {
            return q();
        }
        return false;
    }

    public final boolean s() {
        if (com.transsion.baselib.report.launch.b.f1681a.b().getLong("record_latest_foreground_time", 0) == 0) {
            return true;
        }
        return false;
    }

    public final void t(String str) {
        int i11;
        boolean z10 = false;
        if (Intrinsics.c(str, "android.intent.action.SCREEN_OFF")) {
            if (f1676f == 0) {
                if (System.currentTimeMillis() - f1675e >= 1000) {
                    z10 = q();
                }
                if (z10) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
                f1676f = i11;
            }
        } else if (Intrinsics.c(str, "android.intent.action.USER_PRESENT")) {
            f1676f = 0;
        }
    }

    public final boolean u(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return n().remove(aVar);
    }

    public final void v() {
        f(this, (Activity) null, 1, (Object) null);
    }

    public final boolean w() {
        long j11;
        String value;
        Long x10;
        Boolean bool = f1677g;
        if (bool != null) {
            return Intrinsics.c(bool, Boolean.TRUE);
        }
        long j12 = com.transsion.baselib.report.launch.b.f1681a.b().getLong("record_latest_foreground_time", 0);
        boolean z10 = true;
        ConfigBean c11 = f.f2508c.a().c("pull_notification_deadline", true);
        if (c11 == null || (value = c11.getValue()) == null || (x10 = StringsKt.x(value)) == null) {
            j11 = 0;
        } else {
            j11 = x10.longValue();
        }
        long currentTimeMillis = (System.currentTimeMillis() - j12) / ((long) TimeConstants.DAY);
        a.C0299a.f(lg.a.f27369a, "Report", "latestForegroundTime=" + j12 + " sleepDays=" + currentTimeMillis + " notificationDeadlineDays=" + j11, false, 4, (Object) null);
        if (j12 <= 0 || currentTimeMillis <= j11) {
            z10 = false;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        f1677g = valueOf;
        return Intrinsics.c(valueOf, Boolean.TRUE);
    }

    public final void x(int i11, Activity activity) {
        Intrinsics.h(activity, "activity");
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = f1672b;
            ArrayList arrayList = new ArrayList();
            for (Object next : copyOnWriteArrayList) {
                if (Intrinsics.c(((Activity) next).getClass(), activity.getClass())) {
                    arrayList.add(next);
                }
            }
            int size = arrayList.size() - i11;
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    ((Activity) arrayList.get(i12)).finish();
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
