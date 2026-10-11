/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.app.Application;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$drawable;
import com.transsion.lib.push.R$mipmap;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.mpush.api.IFcmMessageInterceptor;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.IPushReportInterceptor;
import com.transsion.mpush.api.IPushRouteHandler;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.fcm.m;
import com.transsion.mpush.core.features.FcmPushFeature;
import com.transsion.mpush.core.features.LocalPushFeature;
import com.transsion.mpush.core.features.PermanentPushFeature;
import com.transsion.mpush.core.trigger.PushTriggerManager;
import com.transsion.push.c;
import com.transsion.push.d;
import com.transsion.push.e;
import com.transsion.push.feature.activate.ActivatePushFeature;
import com.transsion.push.feature.seek.SeekPushFeature;
import com.transsion.push.feature.toolbar.NotificationReceiver;
import com.transsion.push.feature.toolbar.NotificationReceiver$a;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import com.transsion.push.feature.tpush.FcmPushInterceptor;
import com.transsion.push.utils.b;
import com.transsion.pushapi.TriggerSource;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class f
implements a {
    public static final f a;
    private static final Lazy b;
    private static final Lazy c;
    private static volatile boolean d;
    private static final Object e;
    private static boolean f;

    static {
        Object object = new f();
        a = object;
        object = new c();
        b = LazyKt.b((Function0)object);
        object = new d();
        c = LazyKt.b((Function0)object);
        e = object = new Object();
    }

    private f() {
    }

    public static /* synthetic */ boolean a() {
        return com.transsion.push.f.j();
    }

    public static /* synthetic */ String b() {
        return com.transsion.push.f.h();
    }

    public static /* synthetic */ ILoginApi c() {
        return com.transsion.push.f.i();
    }

    private final ILoginApi e() {
        return (ILoginApi)c.getValue();
    }

    private final boolean f() {
        return (Boolean)b.getValue();
    }

    private static final String h() {
        Object object = a.e();
        if (object == null || (object = object.i()) == null || (object = ((UserInfo)object).getUserId()) == null) {
            object = "";
        }
        return object;
    }

    private static final ILoginApi i() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final boolean j() {
        Object object = sm.f.c.a();
        String string2 = "sa_notification_refresh";
        int n8 = 2;
        String string3 = null;
        if ((object = sm.f.d((sm.f)object, string2, false, n8, null)) != null) {
            string3 = ((ConfigBean)object).getValue();
        }
        return Intrinsics.c(string3, "false") ^ true;
    }

    private final void k() {
        boolean bl = f;
        if (bl) {
            return;
        }
        ILoginApi iLoginApi = this.e();
        if (iLoginApi != null) {
            iLoginApi.g(this);
        }
        f = true;
    }

    public final void d() {
        m.a.h();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void g(Application application) {
        Object object = application;
        Object object2 = "context";
        Intrinsics.h(application, (String)object2);
        boolean bl = d;
        if (bl) {
            this.k();
            return;
        }
        object2 = e;
        synchronized (object2) {
            Throwable throwable2;
            block5: {
                boolean bl2;
                PushSdkConfig pushSdkConfig;
                try {
                    boolean bl3 = d;
                    if (bl3) {
                        object = a;
                        super.k();
                        return;
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                Object object3 = ln.a.a;
                object3 = ((ln.a)object3).j(application);
                Object object4 = new LocalPushFeature();
                object3 = ((ln.a)object3).a((IPushFeature)object4);
                object4 = new PermanentPushFeature();
                object3 = ((ln.a)object3).a((IPushFeature)object4);
                object4 = new SeekPushFeature();
                object3 = ((ln.a)object3).a((IPushFeature)object4);
                object4 = new rp.a();
                object3 = ((ln.a)object3).a((IPushFeature)object4);
                object4 = new ActivatePushFeature();
                object3 = ((ln.a)object3).a((IPushFeature)object4);
                object4 = new FcmPushFeature();
                Object object5 = new FcmPushInterceptor();
                ((FcmPushFeature)object4).d((IFcmMessageInterceptor)object5);
                object3 = ((ln.a)object3).a((IPushFeature)object4);
                object4 = new sp.a();
                object3 = ((ln.a)object3).o((IPushReportInterceptor)object4);
                object5 = "oneroom://com.community.oneroom?type=/main/tab";
                object4 = new qp.b((String)object5);
                object3 = ((ln.a)object3).p((IPushRouteHandler)object4);
                int n8 = R$drawable.push_small_logo;
                int n9 = R$mipmap.ic_default_push;
                f f9 = a;
                boolean bl4 = f9.f();
                object4 = new b();
                String string2 = ((b)object4).a();
                String string3 = "oneroom://com.community.oneroom?type=/main/tab";
                int n10 = 48;
                long l8 = 0L;
                object4 = pushSdkConfig;
                pushSdkConfig = new PushSdkConfig(bl4, n8, string3, n9, l8, null, string2, n10, null);
                ((ln.a)object3).q(pushSdkConfig);
                f9.k();
                object3 = m.a;
                object4 = new e();
                ((m)object3).r(application, (Function0)object4);
                object3 = ToolbarNotificationUtils.a;
                ((ToolbarNotificationUtils)object3).i();
                object3 = NotificationReceiver.a;
                ((NotificationReceiver$a)object3).a(application);
                d = bl2 = true;
                object = Unit.a;
                return;
            }
            throw throwable2;
        }
    }

    public final void l(TriggerSource triggerSource) {
        Intrinsics.h((Object)triggerSource, "triggerSource");
        PushTriggerManager pushTriggerManager = PushTriggerManager.a;
        String string2 = triggerSource.name();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("host_trigger_");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        int n8 = triggerSource.ordinal();
        pushTriggerManager.g(string2, n8);
    }

    public void onLogin(UserInfo object) {
        Intrinsics.h(object, "user");
        dz.a$a.a(this, (UserInfo)object);
        a$a a$a = lg.a.a;
        object = ((UserInfo)object).getUserId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onLogin, ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "PushRegisterManager", string2, false, 4, null);
        m.a.h();
    }

    public void onLogout() {
        dz.a$a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        dz.a$a.c(this, userInfo);
    }
}

