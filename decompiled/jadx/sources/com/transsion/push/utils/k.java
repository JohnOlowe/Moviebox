package com.transsion.push.utils;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.blankj.utilcode.util.o;
import com.meituan.android.walle.ChannelReader;
import com.therouter.TheRouter;
import com.transsion.baselib.report.l;
import com.transsion.lib.push.R$mipmap;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.push.api.IPushProvider;
import com.transsion.push.helper.g;
import com.transsion.sunflower.FSNConfig;
import com.transsion.sunflower.FSNManager;
import com.transsion.sunflower.d;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import sm.f;

/* compiled from: source */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final k f59792a = new k();

    /* renamed from: b  reason: collision with root package name */
    private static FSNConfig f59793b;

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f59794c = LazyKt.b(new f());

    private k() {
    }

    private final Intent f(String str) {
        Object obj;
        Intent intent = null;
        if (str == null) {
            return null;
        }
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        if (iPushProvider != null) {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            Intent a12 = iPushProvider.a(a11);
            a12.addFlags(603979776);
            a12.setAction("android.intent.action.VIEW");
            a12.setData(Uri.parse(str).buildUpon().appendQueryParameter(ChannelReader.CHANNEL_KEY, "alive").build());
            return a12;
        }
        try {
            Result.Companion companion = Result.Companion;
            Uri parse = Uri.parse(str);
            Intrinsics.g(parse, "parse(...)");
            obj = Result.m1constructorimpl(ak.k.m(parse).n());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (!Result.m7isFailureimpl(obj)) {
            intent = obj;
        }
        return intent;
    }

    private final void g() {
        if (f59793b == null) {
            j().t(h());
        }
    }

    private final FSNConfig h() {
        String str;
        Object obj;
        boolean z10 = true;
        ConfigBean c11 = f.f2508c.a().c("sa_dauupupup_config", true);
        if (c11 == null || (str = c11.getValue()) == null) {
            str = "";
        }
        a.C0299a.f(a.f27369a, "qqqq", "getAppConfig: json:" + str, false, 4, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m1constructorimpl((FSNConfig) o.e(str, o.h(FSNConfig.class, new Type[0])));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        FSNConfig fSNConfig = null;
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        FSNConfig fSNConfig2 = (FSNConfig) obj;
        FSNConfig i11 = i();
        if (!(fSNConfig2 == null || i11 == null)) {
            if (!i11.getEnable() || !fSNConfig2.getEnable()) {
                z10 = false;
            }
            fSNConfig2.setEnable(z10);
            fSNConfig = fSNConfig2;
        }
        f59793b = fSNConfig;
        return fSNConfig;
    }

    private final FSNConfig i() {
        String str;
        ConfigBean c11 = f.f2508c.a().c("dauupupup_config", true);
        if (c11 == null || (str = c11.getValue()) == null) {
            str = "";
        }
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "qqqq", "getAppConfigB: json:" + str, false, 4, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            return (FSNConfig) o.e(str, o.h(FSNConfig.class, new Type[0]));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Object r02 = Result.m1constructorimpl(ResultKt.a(th2));
            if (Result.m7isFailureimpl(r02)) {
                r02 = null;
            }
            return (FSNConfig) r02;
        }
    }

    private final FSNManager j() {
        return (FSNManager) f59794c.getValue();
    }

    /* access modifiers changed from: private */
    public static final FSNManager k() {
        String str;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        d dVar = new d(a11);
        dVar.n(R$mipmap.ic_notification_logo);
        dVar.m(c.j());
        dVar.k(new g());
        dVar.q(new h());
        k kVar = f59792a;
        dVar.l(kVar.h());
        FSNConfig b11 = dVar.b();
        if (b11 != null) {
            str = b11.getDeepLink();
        } else {
            str = null;
        }
        dVar.r(kVar.f(str));
        dVar.o(new i());
        dVar.p(new j());
        return dVar.a();
    }

    /* access modifiers changed from: private */
    public static final boolean l() {
        return l.f1671a.r();
    }

    /* access modifiers changed from: private */
    public static final boolean m() {
        return l.f1671a.w();
    }

    /* access modifiers changed from: private */
    public static final Unit n(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "qqqq", "sendFSI failed- msg:" + str, false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "qqqq", "sendFSI show- msg:" + str, false, 4, (Object) null);
        g.f59739a.a(str);
        return Unit.f74408a;
    }

    public final void p(String str) {
        g();
        j().n(str);
    }

    public final void q() {
        g();
        j().o();
    }
}
