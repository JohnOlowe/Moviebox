package com.transsion.push;

import android.app.Application;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$drawable;
import com.transsion.lib.push.R$mipmap;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.fcm.m;
import com.transsion.mpush.core.features.FcmPushFeature;
import com.transsion.mpush.core.features.LocalPushFeature;
import com.transsion.mpush.core.features.PermanentPushFeature;
import com.transsion.mpush.core.trigger.PushTriggerManager;
import com.transsion.push.feature.activate.ActivatePushFeature;
import com.transsion.push.feature.seek.SeekPushFeature;
import com.transsion.push.feature.toolbar.NotificationReceiver;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import com.transsion.push.feature.tpush.FcmPushInterceptor;
import com.transsion.pushapi.TriggerSource;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import qp.b;

/* compiled from: source */
public final class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public static final f f59682a = new f();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f59683b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f59684c = LazyKt.b(new d());

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f59685d;

    /* renamed from: e  reason: collision with root package name */
    private static final Object f59686e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private static boolean f59687f;

    private f() {
    }

    private final ILoginApi e() {
        return (ILoginApi) f59684c.getValue();
    }

    private final boolean f() {
        return ((Boolean) f59683b.getValue()).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final String h() {
        UserInfo i11;
        String userId;
        ILoginApi e11 = f59682a.e();
        if (e11 == null || (i11 = e11.i()) == null || (userId = i11.getUserId()) == null) {
            return "";
        }
        return userId;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi i() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final boolean j() {
        String str = null;
        ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), "sa_notification_refresh", false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        }
        return !Intrinsics.c(str, "false");
    }

    private final void k() {
        if (!f59687f) {
            ILoginApi e11 = e();
            if (e11 != null) {
                e11.g(this);
            }
            f59687f = true;
        }
    }

    public final void d() {
        m.f56400a.h();
    }

    public final void g(Application application) {
        Application application2 = application;
        Intrinsics.h(application2, "context");
        if (f59685d) {
            k();
            return;
        }
        synchronized (f59686e) {
            if (f59685d) {
                f59682a.k();
                return;
            }
            ln.a a11 = ln.a.f62636a.j(application2).a(new LocalPushFeature()).a(new PermanentPushFeature()).a(new SeekPushFeature()).a(new rp.a()).a(new ActivatePushFeature());
            FcmPushFeature fcmPushFeature = new FcmPushFeature();
            fcmPushFeature.d(new FcmPushInterceptor());
            ln.a p11 = a11.a(fcmPushFeature).o(new sp.a()).p(new b("oneroom://com.community.oneroom?type=/main/tab"));
            int i11 = R$drawable.push_small_logo;
            int i12 = R$mipmap.ic_default_push;
            f fVar = f59682a;
            p11.q(new PushSdkConfig(fVar.f(), i11, "oneroom://com.community.oneroom?type=/main/tab", i12, 0, (String) null, new com.transsion.push.utils.b().a(), 48, (DefaultConstructorMarker) null));
            fVar.k();
            m.f56400a.r(application2, new e());
            ToolbarNotificationUtils.f59710a.i();
            NotificationReceiver.f59709a.a(application2);
            f59685d = true;
            Unit unit = Unit.f74408a;
        }
    }

    public final void l(TriggerSource triggerSource) {
        Intrinsics.h(triggerSource, "triggerSource");
        PushTriggerManager pushTriggerManager = PushTriggerManager.f56483a;
        String name = triggerSource.name();
        pushTriggerManager.g("host_trigger_" + name, triggerSource.ordinal());
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        a.C0299a aVar = lg.a.f27369a;
        String userId = userInfo.getUserId();
        a.C0299a.f(aVar, "PushRegisterManager", "onLogin, " + userId, false, 4, (Object) null);
        m.f56400a.h();
    }

    public void onLogout() {
        a.C0800a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }
}
