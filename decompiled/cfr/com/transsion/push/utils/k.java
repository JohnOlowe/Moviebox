/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.blankj.utilcode.util.o;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.report.l;
import com.transsion.lib.push.R$mipmap;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.push.api.IPushProvider;
import com.transsion.push.utils.f;
import com.transsion.push.utils.g;
import com.transsion.push.utils.h;
import com.transsion.push.utils.i;
import com.transsion.push.utils.j;
import com.transsion.sunflower.FSNConfig;
import com.transsion.sunflower.FSNManager;
import com.transsion.sunflower.d;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class k {
    public static final k a;
    private static FSNConfig b;
    private static final Lazy c;

    static {
        Object object = new k();
        a = object;
        object = new f();
        c = LazyKt.b((Function0)object);
    }

    private k() {
    }

    public static /* synthetic */ boolean a() {
        return k.l();
    }

    public static /* synthetic */ FSNManager b() {
        return k.k();
    }

    public static /* synthetic */ Unit c(String string2) {
        return k.n(string2);
    }

    public static /* synthetic */ boolean d() {
        return k.m();
    }

    public static /* synthetic */ Unit e(String string2) {
        return k.o(string2);
    }

    private final Intent f(String object) {
        Object object2 = null;
        if (object == null) {
            return null;
        }
        boolean bl = false;
        Object object3 = new Object[]{};
        Class<IPushProvider> clazz = IPushProvider.class;
        if ((object3 = (IPushProvider)TheRouter.d(clazz, (Object[])object3)) != null) {
            object2 = Utils.a();
            Intrinsics.g(object2, "getApp(...)");
            object2 = object3.a((Context)object2);
            ((Intent)object2).addFlags(0x24000000);
            ((Intent)object2).setAction("android.intent.action.VIEW");
            object = Uri.parse((String)object).buildUpon().appendQueryParameter("channel", "alive").build();
            ((Intent)object2).setData((Uri)object);
            return object2;
        }
        object3 = Result.Companion;
        object = Uri.parse((String)object);
        object3 = "parse(...)";
        Intrinsics.g(object, (String)object3);
        object = ak.k.m((Uri)object);
        object = ((Navigator)object).n();
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        bl = Result.isFailure-impl(object);
        if (!bl) {
            object2 = object;
        }
        return (Intent)object2;
    }

    private final void g() {
        Object object = b;
        if (object == null) {
            object = this.j();
            FSNConfig fSNConfig = this.h();
            ((FSNManager)object).t(fSNConfig);
        }
    }

    private final FSNConfig h() {
        Object object = sm.f.c.a();
        CharSequence charSequence = "sa_dauupupup_config";
        boolean bl = true;
        if ((object = ((sm.f)object).c((String)charSequence, bl)) == null || (object = ((ConfigBean)object).getValue()) == null) {
            object = "";
        }
        Object object2 = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("getAppConfig: json:");
        ((StringBuilder)charSequence).append((String)object);
        String string2 = ((StringBuilder)charSequence).toString();
        int n8 = 4;
        Object object3 = "qqqq";
        a$a.f((a$a)object2, (String)object3, string2, false, n8, null);
        charSequence = null;
        object2 = Result.Companion;
        object2 = FSNConfig.class;
        object3 = new Type[]{};
        object2 = o.h((Type)object2, object3);
        object = o.e((String)object, (Type)object2);
        object = (FSNConfig)object;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl2 = Result.isFailure-impl(object);
        object3 = null;
        if (bl2) {
            object = null;
        }
        object = (FSNConfig)object;
        object2 = this.i();
        if (object != null && object2 != null) {
            bl2 = ((FSNConfig)object2).getEnable();
            if (!bl2 || !(bl2 = ((FSNConfig)object).getEnable())) {
                bl = false;
            }
            ((FSNConfig)object).setEnable(bl);
            object3 = object;
        }
        b = object3;
        return object3;
    }

    private final FSNConfig i() {
        Object object = sm.f.c.a();
        Object object2 = "dauupupup_config";
        boolean bl = true;
        if ((object = ((sm.f)object).c((String)object2, bl)) == null || (object = ((ConfigBean)object).getValue()) == null) {
            object = "";
        }
        object2 = lg.a.a;
        Type[] typeArray = new StringBuilder();
        typeArray.append("getAppConfigB: json:");
        typeArray.append((String)object);
        String string2 = typeArray.toString();
        int n8 = 4;
        typeArray = "qqqq";
        a$a.f((a$a)object2, (String)typeArray, string2, false, n8, null);
        try {
            object2 = Result.Companion;
            object2 = FSNConfig.class;
            bl = false;
            typeArray = null;
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = Result.constructor-impl(ResultKt.a(throwable));
            boolean bl2 = Result.isFailure-impl(object3);
            if (bl2) {
                object3 = null;
            }
            return (FSNConfig)object3;
        }
        typeArray = new Type[]{};
        object2 = o.h((Type)object2, typeArray);
        object = o.e((String)object, (Type)object2);
        return (FSNConfig)object;
    }

    private final FSNManager j() {
        return (FSNManager)c.getValue();
    }

    private static final FSNManager k() {
        Object object = Utils.a();
        Intrinsics.g(object, "getApp(...)");
        d d9 = new d((Context)object);
        int bl = R$mipmap.ic_notification_logo;
        d9.n(bl);
        boolean bl2 = com.blankj.utilcode.util.c.j();
        d9.m(bl2);
        object = new g();
        d9.k((Function0)object);
        object = new h();
        d9.q((Function0)object);
        object = a;
        Object object2 = super.h();
        d9.l((FSNConfig)object2);
        object2 = d9.b();
        object2 = object2 != null ? ((FSNConfig)object2).getDeepLink() : null;
        object = super.f((String)object2);
        d9.r((Intent)object);
        object = new i();
        d9.o((Function1)object);
        object = new j();
        d9.p((Function1)object);
        return d9.a();
    }

    private static final boolean l() {
        return l.a.r();
    }

    private static final boolean m() {
        return l.a.w();
    }

    private static final Unit n(String string2) {
        Intrinsics.h(string2, "msg");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sendFSI failed- msg:");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "qqqq", string3, false, 4, null);
        return Unit.a;
    }

    private static final Unit o(String string2) {
        Intrinsics.h(string2, "msg");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sendFSI show- msg:");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "qqqq", string3, false, 4, null);
        com.transsion.push.helper.g.a.a(string2);
        return Unit.a;
    }

    public final void p(String string2) {
        this.g();
        this.j().n(string2);
    }

    public final void q() {
        this.g();
        this.j().o();
    }
}

