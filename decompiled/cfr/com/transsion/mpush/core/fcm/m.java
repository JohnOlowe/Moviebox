/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.transsion.mpush.core.fcm.FCMPushHelper;
import com.transsion.mpush.core.fcm.h;
import com.transsion.mpush.core.fcm.i;
import com.transsion.mpush.core.fcm.j;
import com.transsion.mpush.core.fcm.k;
import com.transsion.mpush.core.fcm.l;
import com.transsion.mpush.core.fcm.m$a;
import com.transsion.push.PushManager;
import com.transsion.push.TPushListener;
import com.transsion.push.bean.PushNotification;
import com.transsion.push.bean.PushNotification$Builder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ln.a;

public final class m {
    public static final m a;
    private static volatile boolean b;
    private static volatile String c;
    private static volatile String d;
    private static final Lazy e;
    private static final Lazy f;
    private static Function0 g;

    static {
        Object object = new m();
        a = object;
        c = object = "";
        d = object;
        object = new h();
        e = LazyKt.b((Function0)object);
        object = new i();
        f = LazyKt.b((Function0)object);
    }

    private m() {
    }

    public static /* synthetic */ void a(String string2, Function1 function1, Task task2) {
        m.t(string2, function1, task2);
    }

    public static /* synthetic */ FCMPushHelper b() {
        return m.k();
    }

    public static /* synthetic */ void c(String string2, Task task2) {
        m.y(string2, task2);
    }

    public static /* synthetic */ void d(Task task2) {
        m.j(task2);
    }

    public static /* synthetic */ OnCompleteListener e() {
        return m.i();
    }

    public static final /* synthetic */ FCMPushHelper f(m m8) {
        return m8.n();
    }

    private static final OnCompleteListener i() {
        j j8 = new j();
        return j8;
    }

    private static final void j(Task object) {
        Object object2 = "task";
        Intrinsics.h(object, (String)object2);
        boolean bl = ((Task)object).isSuccessful();
        if (bl) {
            if ((object = (String)((Task)object).getResult()) == null) {
                object = "";
            }
            d = object;
            object2 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("firebase token ");
            charSequence.append((String)object);
            String string2 = charSequence.toString();
            int n8 = 4;
            boolean bl2 = false;
            charSequence = "FirebasePush";
            Object var7_11 = null;
            a$a.f((a$a)object2, (String)charSequence, string2, false, n8, null);
            object2 = a.n();
            ((FCMPushHelper)object2).v((String)object);
        } else {
            a$a a$a = lg.a.a;
            object = ((Task)object).getException();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("firebase token getFailed ");
            ((StringBuilder)object2).append(object);
            String string3 = ((StringBuilder)object2).toString();
            int n9 = 4;
            String string4 = "FirebasePush";
            boolean bl3 = false;
            a$a.f(a$a, string4, string3, false, n9, null);
        }
    }

    private static final FCMPushHelper k() {
        FCMPushHelper fCMPushHelper = new FCMPushHelper();
        return fCMPushHelper;
    }

    private final OnCompleteListener m() {
        return (OnCompleteListener)f.getValue();
    }

    private final FCMPushHelper n() {
        return (FCMPushHelper)e.getValue();
    }

    private static final void t(String object, Function1 function1, Task task2) {
        String string2 = "task";
        Intrinsics.h(task2, string2);
        a$a a$a = lg.a.a;
        boolean bl = task2.isSuccessful();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("registerTopic ");
        charSequence.append((String)object);
        object = " isSuccessful:";
        charSequence.append((String)object);
        charSequence.append(bl);
        String string3 = charSequence.toString();
        int n8 = 4;
        charSequence = "FirebasePush";
        a$a.f(a$a, (String)charSequence, string3, false, n8, null);
        if (function1 != null) {
            boolean bl2 = task2.isSuccessful();
            object = bl2;
            function1.invoke(object);
        }
    }

    private final void w(Context object) {
        Object object2 = PushManager.getInstance();
        Object object3 = new PushNotification$Builder();
        int n8 = ln.a.a.i().getSmallIconRes();
        object3 = ((PushNotification$Builder)object3).setSmallIcon(n8).setType(1).setShowDefaultLargeIcon(false).build();
        ((PushManager)object2).addCustomNotification((PushNotification)object3);
        object2 = FirebaseMessaging.p().s();
        object3 = this.m();
        ((Task)object2).addOnCompleteListener((OnCompleteListener)object3);
        PushManager.getInstance().init((Context)object);
        object = PushManager.getInstance();
        object2 = new m$a();
        ((PushManager)object).registerPushListener((TPushListener)object2);
    }

    private static final void y(String string2, Task task2) {
        Intrinsics.h(task2, "task");
        a$a a$a = lg.a.a;
        boolean bl = task2.isSuccessful();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unregisterTopic ");
        stringBuilder.append(string2);
        stringBuilder.append(" isSuccessful:");
        stringBuilder.append(bl);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "FirebasePush", string3, false, 4, null);
    }

    public final void g(Function0 function0) {
        g = function0;
    }

    public final void h() {
        this.n().p();
    }

    public final String l() {
        return c;
    }

    public final String o() {
        return d;
    }

    public final Function0 p() {
        return g;
    }

    public final m q(Application object) {
        Object object2 = "context";
        Intrinsics.h(object, (String)object2);
        boolean bl = b;
        if (bl) {
            a$a.f(lg.a.a, "FirebasePush", "firebase already initialized", false, 4, null);
            return this;
        }
        object2 = Result.Companion;
        this.w((Context)object);
        object2 = this.n();
        ((FCMPushHelper)object2).t((Application)object);
        boolean bl2 = true;
        b = bl2;
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = lg.a.a;
            object = ((Throwable)object).getMessage();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("firebase onFailure error ");
            charSequence.append((String)object);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "FirebasePush";
            a$a.f((a$a)object2, (String)charSequence, string2, false, n8, null);
        }
        return this;
    }

    public final m r(Application application, Function0 function0) {
        Intrinsics.h(application, "context");
        this.g(function0);
        return this.q(application);
    }

    public final void s(String string2, Function1 function1) {
        Intrinsics.h(string2, "topic");
        Task task2 = FirebaseMessaging.p().O(string2);
        l l8 = new l(string2, function1);
        task2.addOnCompleteListener(l8);
    }

    public final void u(String string2) {
        Intrinsics.h(string2, "<set-?>");
        c = string2;
    }

    public final void v(String string2) {
        Intrinsics.h(string2, "<set-?>");
        d = string2;
    }

    public final void x(String string2) {
        Intrinsics.h(string2, "topic");
        Task task2 = FirebaseMessaging.p().R(string2);
        k k8 = new k(string2);
        task2.addOnCompleteListener(k8);
    }
}

