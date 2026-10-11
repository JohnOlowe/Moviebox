/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.noober.background.view.BLLinearLayout;
import com.tencent.mmkv.MMKV;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.player.longvideo.helper.b;
import com.transsion.player.longvideo.helper.k;
import com.transsion.player.longvideo.helper.l;
import com.transsion.player.longvideo.helper.m;
import com.transsion.player.longvideo.helper.n;
import com.transsion.player.longvideo.helper.o;
import com.transsion.player.longvideo.helper.p;
import com.transsion.player.longvideo.helper.q;
import com.transsion.player.longvideo.helper.r;
import com.transsion.player.longvideo.helper.s;
import com.transsion.player.longvideo.helper.t;
import com.transsion.player.longvideo.helper.u$a;
import ej.f$a;
import ej.f$b;
import ho.e;
import ho.j;
import io.a;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import sm.f;

public final class u {
    public static final u$a l;
    private final j a;
    private final Function0 b;
    private b c;
    private e d;
    private boolean e;
    private boolean f;
    private boolean g;
    private final Handler h;
    private final Handler i;
    private final Handler j;
    private final Lazy k;

    static {
        u$a u$a;
        l = u$a = new u$a(null);
    }

    public u(j object, Function0 object2) {
        Intrinsics.h(object, "viewBinding");
        Intrinsics.h(object2, "continuePlaCallback");
        this.a = object;
        this.b = object2;
        object2 = Looper.getMainLooper();
        this.h = object = new Handler((Looper)object2);
        object2 = Looper.getMainLooper();
        this.i = object = new Handler((Looper)object2);
        object2 = Looper.getMainLooper();
        this.j = object = new Handler((Looper)object2);
        object = new o();
        this.k = object = LazyKt.b((Function0)object);
        object = sm.f.c.a();
        int n8 = 2;
        int n9 = 0;
        Object object3 = null;
        Object object4 = "sa_data_operator_config";
        String string2 = null;
        object = sm.f.d((f)object, (String)object4, false, n8, null);
        if (object != null && (object = ((ConfigBean)object).getValue()) != null) {
            object2 = Result.Companion;
            object2 = b.class;
            object = com.blankj.utilcode.util.o.d((String)object, (Class)object2);
            object = (b)object;
            this.c = object;
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            Result.box-impl(object);
        }
        if ((object = this.c) != null) {
            Object object5;
            object2 = this.a.h.s;
            object3 = ((ho.f)object2).e;
            object4 = new p(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            object3 = ((ho.f)object2).c;
            object4 = new q(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            object3 = ((b)object).l();
            if (object3 != null) {
                object4 = ((ho.f)object2).g;
                ((TextView)object4).setText((CharSequence)object3);
            }
            if ((object3 = ((b)object).k()) != null) {
                object4 = ((ho.f)object2).f;
                ((TextView)object4).setText((CharSequence)object3);
            }
            if ((object3 = ((b)object).a()) != null) {
                object4 = ((ho.f)object2).d;
                ((TextView)object4).setText((CharSequence)object3);
            }
            object3 = ((b)object).b();
            object4 = "ivMore";
            string2 = "getContext(...)";
            int n10 = 16;
            if (object3 != null) {
                object5 = ej.f.a;
                Context context = ((ho.f)object2).b.getContext();
                Intrinsics.g(context, string2);
                object5 = ((f$a)object5).m(context);
                object3 = ((f$b)object5).g((String)object3);
                int n11 = dk.a.b(n10);
                object3 = ((f$b)object3).m(n11);
                n11 = dk.a.b(n10);
                object3 = ((f$b)object3).c(n11);
                object2 = ((ho.f)object2).b;
                Intrinsics.g(object2, (String)object4);
                ((f$b)object3).d((ImageView)object2);
            }
            object2 = this.a.i.m;
            object3 = ((ho.f)object2).e;
            object5 = new r(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object5);
            object3 = ((ho.f)object2).c;
            object5 = new s(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object5);
            object3 = ((b)object).l();
            if (object3 != null) {
                object5 = ((ho.f)object2).g;
                ((TextView)object5).setText((CharSequence)object3);
            }
            if ((object3 = ((b)object).k()) != null) {
                object5 = ((ho.f)object2).f;
                ((TextView)object5).setText((CharSequence)object3);
            }
            if ((object3 = ((b)object).a()) != null) {
                object5 = ((ho.f)object2).d;
                ((TextView)object5).setText((CharSequence)object3);
            }
            if ((object = ((b)object).b()) != null) {
                object3 = ej.f.a;
                object5 = ((ho.f)object2).b.getContext();
                Intrinsics.g(object5, string2);
                object3 = ((f$a)object3).m((Context)object5);
                object = ((f$b)object3).g((String)object);
                n9 = dk.a.b(n10);
                object = ((f$b)object).m(n9);
                n9 = dk.a.b(n10);
                object = ((f$b)object).c(n9);
                object2 = ((ho.f)object2).b;
                Intrinsics.g(object2, (String)object4);
                ((f$b)object).d((ImageView)object2);
            }
        }
    }

    private static final long A() {
        Object object = sm.f.c.a();
        String string2 = "sa_data_switch";
        int n8 = 2;
        long l8 = (object = sm.f.d((f)object, string2, false, n8, null)) != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.x((String)object)) != null ? (Long)object : 720L;
        return l8;
    }

    private final void B() {
        int n8;
        this.t();
        Object object = lg.a.a;
        Object object2 = this.c;
        if (object2 != null) {
            object2 = ((b)object2).h();
        } else {
            n8 = 0;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onOperatorClick link:");
        charSequence.append((String)object2);
        charSequence = charSequence.toString();
        int n9 = 4;
        object2 = "LongVodMobileData";
        a$a.f((a$a)object, (String)object2, (String)charSequence, false, n9, null);
        object = this.c;
        if (object != null && (object = ((b)object).h()) != null) {
            n8 = 1;
            ak.k.h((String)object, null, n8, null);
        }
        object = com.transsion.baselib.report.launch.b.a.b();
        long l8 = System.currentTimeMillis();
        ((MMKV)object).putLong("key_video_operator_last_open_time", l8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void F(boolean bl) {
        Throwable throwable2;
        Object object;
        block5: {
            Object object2;
            Object object3;
            block4: {
                block3: {
                    try {
                        object = Result.Companion;
                        object3 = lg.a.a;
                        String string2 = "LongVodMobileData";
                        String string3 = "showOperatorLayout";
                        int n8 = 4;
                        a$a.f((a$a)object3, string2, string3, false, n8, null);
                        object = "getRoot(...)";
                        if (!bl) break block3;
                        object2 = this.a;
                        object2 = ((j)object2).h;
                        object2 = ((ho.k)object2).s;
                        object2 = ((ho.f)object2).b();
                        Intrinsics.g(object2, (String)object);
                        jg.c.k((View)object2);
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                object2 = this.a;
                object2 = ((j)object2).i;
                object2 = ((ho.l)object2).m;
                object2 = ((ho.f)object2).b();
                Intrinsics.g(object2, (String)object);
                jg.c.k((View)object2);
            }
            object2 = this.c;
            bl = object2 != null ? ((b)object2).j() : 10;
            object = this.j;
            object3 = null;
            ((Handler)object).removeCallbacksAndMessages(null);
            object = this.j;
            object3 = new t(this);
            long l8 = (long)bl;
            long l9 = 1000L;
            {
                bl = ((Handler)object).postDelayed((Runnable)object3, l8 *= l9);
                object2 = bl;
                Result.constructor-impl(object2);
                return;
            }
        }
        object = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void G(u object) {
        try {
            // empty try
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
            return;
        }
        {
            super.t();
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
    }

    public static /* synthetic */ void a(u u8, View view) {
        u.s(u8, view);
    }

    public static /* synthetic */ long b() {
        return u.A();
    }

    public static /* synthetic */ void c(u u8, View view) {
        u.z(u8, view);
    }

    public static /* synthetic */ void d(u u8) {
        u.G(u8);
    }

    public static /* synthetic */ void e(u u8, View view) {
        u.w(u8, view);
    }

    public static /* synthetic */ void f(u u8, View view) {
        u.x(u8, view);
    }

    public static /* synthetic */ void g(u u8, View view) {
        u.r(u8, view);
    }

    public static /* synthetic */ void h(u u8) {
        u.n(u8);
    }

    public static /* synthetic */ void i(u u8) {
        u.l(u8);
    }

    public static /* synthetic */ void j(u u8, View view) {
        u.y(u8, view);
    }

    private final void k() {
        int n8;
        Object object = this.d;
        if (object != null && (object = ((e)object).b()) != null && (n8 = ((View)object).getVisibility()) == 0) {
            a$a.v(lg.a.a, "LongVodMobileData", "checkFullscreenPageShowOperator, mobile ui show~~", false, 4, null);
            return;
        }
        n8 = this.f;
        if (n8 != 0) {
            a$a.v(lg.a.a, "LongVodMobileData", "checkFullscreenPageShowOperator shown return", false, 4, null);
            return;
        }
        n8 = this.u() ? 1 : 0;
        if (n8 == 0) {
            a$a.v(lg.a.a, "LongVodMobileData", "checkFullscreenPageShowOperator intercept--", false, 4, null);
            return;
        }
        n8 = 1;
        this.f = n8;
        object = this.c;
        n8 = object != null ? ((b)object).d() : 3;
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("checkFullscreenPageShowOperator delay show:");
        ((StringBuilder)object3).append(n8);
        ((StringBuilder)object3).append("s");
        String string2 = ((StringBuilder)object3).toString();
        a$a.v((a$a)object2, "LongVodMobileData", string2, false, 4, null);
        object2 = this.h;
        object3 = new l(this);
        long l8 = (long)n8 * 1000L;
        ((Handler)object2).postDelayed((Runnable)object3, l8);
    }

    private static final void l(u u8) {
        u8.F(true);
    }

    private final void m() {
        int n8 = this.g;
        if (n8 != 0) {
            return;
        }
        n8 = this.e;
        if (n8 != 0) {
            a$a.v(lg.a.a, "LongVodMobileData", "checkMiddlePageShowOperator shown return", false, 4, null);
            return;
        }
        n8 = this.u();
        if (n8 == 0) {
            a$a.v(lg.a.a, "LongVodMobileData", "checkMiddlePageShowOperator config--", false, 4, null);
            return;
        }
        this.e = n8 = 1;
        b b9 = this.c;
        n8 = b9 != null ? b9.i() : 3;
        Object object = lg.a.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("checkMiddlePageShowOperator delay show:");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append("s");
        String string2 = ((StringBuilder)object2).toString();
        a$a.v((a$a)object, "LongVodMobileData", string2, false, 4, null);
        object = this.i;
        object2 = new k(this);
        long l8 = (long)n8 * 1000L;
        ((Handler)object).postDelayed((Runnable)object2, l8);
    }

    private static final void n(u u8) {
        u8.F(false);
    }

    private final void o() {
        boolean bl = this.g;
        if (bl) {
            this.k();
        } else {
            this.m();
        }
    }

    private final long p() {
        return ((Number)this.k.getValue()).longValue();
    }

    private static final void r(u u8, View view) {
        a$a.f(lg.a.a, "LongVodMobileData", "click-- play with mobile data", false, 4, null);
        io.a.a.c(true);
        u8.b.invoke();
        u8.o();
    }

    private static final void s(u u8, View view) {
        a$a.f(lg.a.a, "LongVodMobileData", "click-- page openDeeplink", false, 4, null);
        u8.B();
    }

    private final void t() {
        a$a.f(lg.a.a, "LongVodMobileData", "hideOperatorLayout", false, 4, null);
        BLLinearLayout bLLinearLayout = this.a.h.s.b();
        String string2 = "getRoot(...)";
        Intrinsics.g(bLLinearLayout, string2);
        jg.c.g(bLLinearLayout);
        bLLinearLayout = this.a.i.m.b();
        Intrinsics.g(bLLinearLayout, string2);
        jg.c.g(bLLinearLayout);
    }

    private final boolean u() {
        Object object = this.c;
        boolean bl = false;
        if (object != null) {
            int n8;
            if (object != null) {
                object = ((b)object).h();
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (n8 = object.length()) != 0) {
                object = com.transsion.baselib.report.launch.b.a.b();
                String string2 = "key_video_operator_last_open_time";
                long l8 = 0L;
                long l9 = ((MMKV)object).getLong(string2, l8);
                long l10 = System.currentTimeMillis() - l9;
                object = this.c;
                if (object != null) {
                    n8 = ((b)object).c();
                } else {
                    n8 = 0;
                    object = null;
                }
                l9 = n8 * 3600000;
                n8 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
                boolean bl2 = true;
                if (n8 >= 0) {
                    bl = bl2;
                }
                object = lg.a.a;
                CharSequence charSequence = new StringBuilder();
                charSequence.append("isShowDataOperator time :");
                charSequence.append(bl);
                charSequence = charSequence.toString();
                ((a$a)object).c("LongVodMobileData", (String)charSequence, bl2);
                return bl;
            }
        }
        a$a.f(lg.a.a, "LongVodMobileData", "isShowDataOperator config is null", false, 4, null);
        return false;
    }

    private static final void w(u u8, View view) {
        u8.t();
    }

    private static final void x(u u8, View view) {
        a$a.f(lg.a.a, "LongVodMobileData", "click-- float openDeeplink", false, 4, null);
        u8.B();
    }

    private static final void y(u u8, View view) {
        u8.t();
    }

    private static final void z(u u8, View view) {
        a$a.f(lg.a.a, "LongVodMobileData", "click-- float openDeeplink", false, 4, null);
        u8.B();
    }

    public final void C(boolean bl) {
        this.g = bl;
        this.t();
        if (bl) {
            Handler handler = this.i;
            handler.removeCallbacksAndMessages(null);
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "LongVodMobileData";
            String string3 = "onScreenChange enter full";
            a$a.v(a$a, string2, string3, false, n8, null);
            this.k();
        } else {
            Handler handler = this.h;
            handler.removeCallbacksAndMessages(null);
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string4 = "LongVodMobileData";
            String string5 = "onScreenChange exit full to middle page";
            a$a.v(a$a, string4, string5, false, n9, null);
            this.m();
        }
    }

    public final void D() {
        a$a.f(lg.a.a, "LongVodMobileData", "onVideoStart", false, 4, null);
        this.o();
    }

    public final void E() {
        Object object = this.d;
        if (object != null && (object = ((e)object).b()) != null) {
            jg.c.g((View)object);
        }
    }

    public final void q() {
        e e9;
        Object object = lg.a.a;
        Object object2 = "onPrepare2PlayVideo, is mobile , pause video. show layout";
        boolean bl = true;
        ((a$a)object).c("LongVodMobileData", (String)object2, bl);
        Object object3 = this.d;
        if (object3 == null) {
            this.d = object3 = ho.e.a(this.a.w.inflate());
        }
        object3 = com.transsion.baselib.report.launch.b.a.b();
        object2 = "key_mobile_data_switch_time";
        long l8 = System.currentTimeMillis();
        ((MMKV)object3).putLong((String)object2, l8);
        object3 = this.d;
        if (object3 != null && (object3 = ((e)object3).b()) != null) {
            jg.c.k((View)object3);
        }
        if ((e9 = this.d) != null) {
            boolean bl2;
            if (e9 != null && (object3 = e9.d) != null) {
                jg.c.g((View)object3);
            }
            if ((object3 = this.d) != null && (object3 = ((e)object3).b) != null) {
                jg.c.g((View)object3);
            }
            if (bl2 = this.u()) {
                int n8 = 4;
                object3 = "LongVodMobileData";
                object2 = "mobile data layout, show operator ui--------";
                a$a.f((a$a)object, (String)object3, (String)object2, false, n8, null);
                object = this.c;
                if (object != null) {
                    object3 = ((b)object).g();
                    if (object3 != null && (object2 = this.d) != null && (object2 = ((e)object2).e) != null) {
                        ((TextView)object2).setText((CharSequence)object3);
                    }
                    if ((object3 = ((b)object).f()) != null) {
                        object2 = this.d;
                        if (object2 != null && (object2 = ((e)object2).d) != null) {
                            ((TextView)object2).setText((CharSequence)object3);
                        }
                        if ((object3 = this.d) != null && (object3 = ((e)object3).d) != null) {
                            jg.c.k((View)object3);
                        }
                    }
                    if ((object = ((b)object).e()) != null) {
                        object3 = this.d;
                        if (object3 != null && (object3 = ((e)object3).b) != null) {
                            ((TextView)object3).setText((CharSequence)object);
                        }
                        if ((object = this.d) != null && (object = ((e)object).b) != null) {
                            jg.c.k((View)object);
                        }
                    }
                }
            }
            object = e9.c;
            object3 = new m(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
            object = e9.b;
            object3 = "longVdTvOperator";
            Intrinsics.g(object, (String)object3);
            bl2 = this.u();
            int n9 = 0;
            object2 = null;
            if (bl2 != bl) {
                bl = false;
            }
            if (!bl) {
                n9 = 8;
            }
            ((View)object).setVisibility(n9);
            object = e9.b;
            object3 = new n(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
    }

    public final boolean v() {
        long l8 = System.currentTimeMillis();
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "key_mobile_data_switch_time";
        long l9 = mMKV.getLong(string2, 0L);
        l8 -= l9;
        l9 = this.p();
        long l10 = 60;
        l9 = l9 * l10 * l10;
        int n8 = 1000;
        l10 = n8;
        long l11 = l8 - (l9 *= l10);
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        l12 = l12 >= 0 ? (long)1 : (long)0;
        return (boolean)l12;
    }
}

