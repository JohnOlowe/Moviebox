package com.transsion.mpush.core.fcm;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.transsion.push.PushManager;
import com.transsion.push.TPushListener;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.bean.PushNotification;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public static final m f56400a = new m();

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f56401b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile String f56402c = "";

    /* renamed from: d  reason: collision with root package name */
    private static volatile String f56403d = "";

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f56404e = LazyKt.b(new h());

    /* renamed from: f  reason: collision with root package name */
    private static final Lazy f56405f = LazyKt.b(new i());

    /* renamed from: g  reason: collision with root package name */
    private static Function0 f56406g;

    private m() {
    }

    /* access modifiers changed from: private */
    public static final OnCompleteListener i() {
        return new j();
    }

    /* access modifiers changed from: private */
    public static final void j(Task task) {
        Intrinsics.h(task, "task");
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (str == null) {
                str = "";
            }
            f56403d = str;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "FirebasePush", "firebase token " + str, false, 4, (Object) null);
            f56400a.n().v(str);
            return;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        Exception exception = task.getException();
        a.C0299a.f(aVar2, "FirebasePush", "firebase token getFailed " + exception, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final FCMPushHelper k() {
        return new FCMPushHelper();
    }

    private final OnCompleteListener m() {
        return (OnCompleteListener) f56405f.getValue();
    }

    /* access modifiers changed from: private */
    public final FCMPushHelper n() {
        return (FCMPushHelper) f56404e.getValue();
    }

    /* access modifiers changed from: private */
    public static final void t(String str, Function1 function1, Task task) {
        Intrinsics.h(task, "task");
        a.C0299a aVar = lg.a.f27369a;
        boolean isSuccessful = task.isSuccessful();
        a.C0299a.f(aVar, "FirebasePush", "registerTopic " + str + " isSuccessful:" + isSuccessful, false, 4, (Object) null);
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(task.isSuccessful()));
        }
    }

    private final void w(Context context) {
        PushManager.getInstance().addCustomNotification(new PushNotification.Builder().setSmallIcon(ln.a.f62636a.i().getSmallIconRes()).setType(1).setShowDefaultLargeIcon(false).build());
        FirebaseMessaging.p().s().addOnCompleteListener(m());
        PushManager.getInstance().init(context);
        PushManager.getInstance().registerPushListener(new a());
    }

    /* access modifiers changed from: private */
    public static final void y(String str, Task task) {
        Intrinsics.h(task, "task");
        a.C0299a aVar = lg.a.f27369a;
        boolean isSuccessful = task.isSuccessful();
        a.C0299a.f(aVar, "FirebasePush", "unregisterTopic " + str + " isSuccessful:" + isSuccessful, false, 4, (Object) null);
    }

    public final void g(Function0 function0) {
        f56406g = function0;
    }

    public final void h() {
        n().p();
    }

    public final String l() {
        return f56402c;
    }

    public final String o() {
        return f56403d;
    }

    public final Function0 p() {
        return f56406g;
    }

    public final m q(Application application) {
        Object obj;
        Intrinsics.h(application, "context");
        if (f56401b) {
            a.C0299a.f(lg.a.f27369a, "FirebasePush", "firebase already initialized", false, 4, (Object) null);
            return this;
        }
        try {
            Result.Companion companion = Result.Companion;
            w(application);
            n().t(application);
            f56401b = true;
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r82 = Result.m4exceptionOrNullimpl(obj);
        if (r82 != null) {
            a.C0299a aVar = lg.a.f27369a;
            String message = r82.getMessage();
            a.C0299a.f(aVar, "FirebasePush", "firebase onFailure error " + message, false, 4, (Object) null);
        }
        return this;
    }

    public final m r(Application application, Function0 function0) {
        Intrinsics.h(application, "context");
        g(function0);
        return q(application);
    }

    public final void s(String str, Function1 function1) {
        Intrinsics.h(str, "topic");
        FirebaseMessaging.p().O(str).addOnCompleteListener(new l(str, function1));
    }

    public final void u(String str) {
        Intrinsics.h(str, "<set-?>");
        f56402c = str;
    }

    public final void v(String str) {
        Intrinsics.h(str, "<set-?>");
        f56403d = str;
    }

    public final void x(String str) {
        Intrinsics.h(str, "topic");
        FirebaseMessaging.p().R(str).addOnCompleteListener(new k(str));
    }

    /* compiled from: source */
    public static final class a implements TPushListener {
        a() {
        }

        public void onClickException(long j11, String str) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.c("FirebasePush", "onClickException msgId " + j11 + " reason " + str, true);
        }

        public void onMessageReceive(long j11, String str, int i11) {
            ln.a.f62636a.l(String.valueOf(j11), str);
        }

        public void onNotificationShow(long j11, String str) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "FirebasePush", "onNotificationShow msgId " + j11 + " landingPage " + str, false, 4, (Object) null);
        }

        public void onSdkInitSuccess(String str, String str2) {
            String str3;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "FirebasePush", "onSdkInitSuccess clientId " + str + "  token " + str2, false, 4, (Object) null);
            m mVar = m.f56400a;
            String str4 = "";
            if (str == null) {
                str3 = str4;
            } else {
                str3 = str;
            }
            mVar.u(str3);
            if (str2 != null) {
                str4 = str2;
            }
            mVar.v(str4);
            mVar.n().w(str, str2);
        }

        public void onPushReceive(long j11, PushMessage pushMessage, int i11) {
        }
    }
}
