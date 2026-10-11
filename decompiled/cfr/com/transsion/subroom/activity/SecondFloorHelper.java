/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.cloud.hisavana.sdk.common.util.l0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.scene.a;
import com.transsion.ad.scene.d;
import com.transsion.subroom.activity.SecondFloorHelper$a;
import com.transsion.subroom.activity.SecondFloorHelper$onAction$2;
import com.transsion.subroom.activity.SecondFloorHelper$onAction$3;
import com.transsion.subroom.activity.SecondFloorHelper$onAction$4;
import com.transsion.subroom.activity.SecondFloorHelper$showGuide$1;
import com.transsion.subroom.activity.SecondFloorHelper$startGuideAnimation$1$1;
import com.transsion.subroom.activity.d0;
import com.transsion.subroom.activity.e0;
import com.transsion.subroom.activity.f0;
import com.transsion.subroom.activity.g0;
import com.transsion.subroom.activity.h0;
import com.transsion.subroom.activity.i0;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout$a;
import com.transsion.wrapperad.view.secondfloor.SecondFloorArcCoverView;
import com.transsion.wrapperad.view.secondfloor.TrendingTwoLevelIrregularView;
import ii.b;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;

public final class SecondFloorHelper {
    private Function0 A;
    private au.a a;
    private final long b;
    private final long c;
    private final String d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private AnimatorSet h;
    private AnimatorSet i;
    private Function1 j;
    private String k;
    private final n0 l;
    private t1 m;
    private t1 n;
    private t1 o;
    private t1 p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private final String x;
    private int y;
    private final Lazy z;

    public SecondFloorHelper(au.a object) {
        Intrinsics.h(object, "viewBinding");
        this.a = object;
        this.b = 400L;
        this.c = 500L;
        this.d = "TrendingTwoLevelloftScene";
        object = new d0(this);
        this.e = object = LazyKt.b((Function0)object);
        object = new e0(this);
        this.f = object = LazyKt.b((Function0)object);
        object = new f0(this);
        this.g = object = LazyKt.b((Function0)object);
        this.k = "IDLE";
        object = y0.c();
        Object object2 = l2.b(null, 1, null);
        this.l = object = o0.a(((AbstractCoroutineContextElement)object).plus((CoroutineContext)object2));
        this.x = "show_guide";
        object = new g0(this);
        this.z = object = LazyKt.b((Function0)object);
        object = this.a.k;
        object2 = new h0(this);
        ((TrendingTwoLevelIrregularView)object).setLoadCallback((Function1)object2);
        object = this.a.k;
        object2 = new i0(this);
        ((TrendingTwoLevelIrregularView)object).setClickCallback((Function0)object2);
    }

    private static final float A(SecondFloorHelper secondFloorHelper) {
        return (float)(secondFloorHelper.a.b().getContext().getResources().getDisplayMetrics().widthPixels * 9) / 16.0f;
    }

    private static final float B(SecondFloorHelper secondFloorHelper) {
        return (float)(secondFloorHelper.a.b().getContext().getResources().getDisplayMetrics().widthPixels * 9 / 16) / 2.0f;
    }

    private final void C() {
        t1 t12 = this.n;
        int n8 = 1;
        if (t12 != null) {
            t1$a.b(t12, null, n8, null);
        }
        if ((t12 = this.o) != null) {
            t1$a.b(t12, null, n8, null);
        }
        if ((t12 = this.p) != null) {
            t1$a.b(t12, null, n8, null);
        }
        if ((t12 = this.m) != null) {
            t1$a.b(t12, null, n8, null);
        }
        this.n = null;
        this.o = null;
        this.p = null;
        this.m = null;
    }

    private final void E() {
        this.f0();
        float f9 = this.J();
        SecondFloorHelper.d0(this, f9, true, false, false, true, false, 44, null);
    }

    private final void F() {
        this.f0();
        float f9 = this.K();
        SecondFloorHelper.d0(this, f9, true, false, true, false, false, 52, null);
    }

    private final void G(boolean bl) {
        FrameLayout frameLayout = this.a.d;
        float f9 = frameLayout.getTranslationY();
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (f11 <= 0) {
            SecondFloorArcCoverView secondFloorArcCoverView = this.a.b;
            Intrinsics.g(secondFloorArcCoverView, "arcCover");
            jg.c.g(secondFloorArcCoverView);
            return;
        }
        f11 = (float)this.v;
        if (f11 != false) {
            return;
        }
        this.v = true;
        this.f0();
        SecondFloorHelper.d0(this, 0.0f, true, true, false, false, bl, 24, null);
        this.a.k.idleTrigger();
    }

    static /* synthetic */ void H(SecondFloorHelper secondFloorHelper, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        secondFloorHelper.G(bl);
    }

    private final void I() {
        this.f0();
        float f9 = this.J();
        SecondFloorHelper.d0(this, f9, false, false, false, false, false, 62, null);
    }

    private final float J() {
        return ((Number)this.e.getValue()).floatValue();
    }

    private final float K() {
        return ((Number)this.f.getValue()).floatValue();
    }

    private final int L() {
        return ((Number)this.z.getValue()).intValue();
    }

    private final long M() {
        return ((Number)this.g.getValue()).longValue();
    }

    private static final int O(SecondFloorHelper object) {
        Object object2 = com.transsion.ad.scene.d.a;
        object = ((SecondFloorHelper)object).d;
        int n8 = (object = ((d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "guideShowMax"))) != null ? ((JsonElement)object).getAsInt() : 1;
        return n8;
    }

    private final void P(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        Object object;
        String string2;
        SecondFloorArcCoverView secondFloorArcCoverView;
        if (bl) {
            this.a.b.setAlpha(0.0f);
            secondFloorArcCoverView = this.a.b;
            string2 = "arcCover";
            Intrinsics.g(secondFloorArcCoverView, string2);
            jg.c.g(secondFloorArcCoverView);
        }
        bl = false;
        secondFloorArcCoverView = null;
        if (bl2) {
            this.Y("IDLE");
            object = ii.b.a;
            string2 = this.d;
            boolean bl6 = this.u;
            ((b)object).e(string2, bl6);
            bl2 = false;
            object = null;
            this.u = false;
            if (bl5) {
                this.W();
            } else {
                bl5 = this.t;
                if (bl5) {
                    TrendingTwoLevelIrregularView trendingTwoLevelIrregularView = this.a.k;
                    trendingTwoLevelIrregularView.resetAd();
                    this.t = false;
                    bl5 = true;
                    SecondFloorHelper.V(this, false, bl5, bl5 ? 1 : 0, null);
                }
            }
        }
        if (bl3) {
            object = "HOVER_HALF";
            this.Y((String)object);
        }
        if (bl4) {
            object = "HOVER_FULL";
            this.Y((String)object);
        }
        this.i = null;
    }

    private static final long R(SecondFloorHelper object) {
        long l8;
        a a9 = com.transsion.ad.scene.a.a;
        object = ((SecondFloorHelper)object).d;
        int n8 = a9.e((String)object);
        if (n8 > 0) {
            l8 = n8;
            long l9 = 1000L;
            l8 *= l9;
        } else {
            l8 = 5000L;
        }
        return l8;
    }

    public static /* synthetic */ void V(SecondFloorHelper secondFloorHelper, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        secondFloorHelper.U(bl, bl2);
    }

    public static /* synthetic */ Unit a(SecondFloorHelper secondFloorHelper, boolean bl) {
        return SecondFloorHelper.g(secondFloorHelper, bl);
    }

    public static /* synthetic */ float b(SecondFloorHelper secondFloorHelper) {
        return SecondFloorHelper.A(secondFloorHelper);
    }

    public static /* synthetic */ float c(SecondFloorHelper secondFloorHelper) {
        return SecondFloorHelper.B(secondFloorHelper);
    }

    private final void c0(float f9, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        SecondFloorHelper$a secondFloorHelper$a;
        Object object;
        float f10;
        SecondFloorHelper secondFloorHelper = this;
        int n8 = 2;
        int n9 = 1;
        Object object2 = this.i;
        if (object2 != null) {
            ((AnimatorSet)object2).cancel();
        }
        object2 = secondFloorHelper.a.d;
        Object object3 = new float[n9];
        object3[0] = f9;
        Object object4 = "translationY";
        object2 = ObjectAnimator.ofFloat(object2, (String)object4, (float[])object3);
        long l8 = secondFloorHelper.b;
        ((ObjectAnimator)object2).setDuration(l8);
        object3 = new DecelerateInterpolator;
        ((DecelerateInterpolator)object3)();
        ((Animator)object2).setInterpolator((TimeInterpolator)object3);
        object3 = secondFloorHelper.a.b;
        if (bl) {
            f10 = 0.0f;
            object = null;
        } else {
            f10 = 1.0f;
        }
        Object object5 = new float[n9];
        object5[0] = f10;
        object3 = ObjectAnimator.ofFloat(object3, "alpha", (float[])object5);
        l8 = secondFloorHelper.b;
        ((ObjectAnimator)object3).setDuration(l8);
        object = new DecelerateInterpolator();
        ((Animator)object3).setInterpolator((TimeInterpolator)object);
        object = secondFloorHelper.a.b;
        object5 = new float[n9];
        object5[0] = f9;
        object4 = ObjectAnimator.ofFloat(object, (String)object4, (float[])object5);
        l8 = secondFloorHelper.b;
        ((ObjectAnimator)object4).setDuration(l8);
        object = new DecelerateInterpolator();
        ((Animator)object4).setInterpolator((TimeInterpolator)object);
        object = new AnimatorSet();
        object5 = new Animator[n8];
        object5[0] = (float)object3;
        object5[n9] = (float)object4;
        ((AnimatorSet)object).playTogether((Animator[])object5);
        object5 = new AnimatorSet;
        ((AnimatorSet)object5)();
        Object object6 = new Animator[n8];
        object6[0] = object2;
        object6[n9] = object;
        ((AnimatorSet)object5).playTogether((Animator)object6);
        object6 = secondFloorHelper$a;
        n9 = bl ? 1 : 0;
        secondFloorHelper$a = new SecondFloorHelper$a(this, bl, bl2, bl3, bl4, bl5);
        ((Animator)object5).addListener(secondFloorHelper$a);
        secondFloorHelper.i = object5;
        ((AnimatorSet)object5).start();
    }

    public static /* synthetic */ Unit d(SecondFloorHelper secondFloorHelper) {
        return SecondFloorHelper.h(secondFloorHelper);
    }

    /*
     * WARNING - void declaration
     */
    static /* synthetic */ void d0(SecondFloorHelper secondFloorHelper, float f9, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, int n8, Object object) {
        void var13_26;
        void var12_22;
        void var11_18;
        void var9_13;
        int n9 = n8 & 2;
        boolean bl6 = false;
        if (n9 != 0) {
            boolean bl7 = false;
        } else {
            boolean bl8 = bl;
        }
        int n10 = n8 & 4;
        if (n10 != 0) {
            boolean bl9 = false;
        } else {
            boolean bl10 = bl2;
        }
        int n11 = n8 & 8;
        if (n11 != 0) {
            boolean bl11 = false;
        } else {
            boolean bl12 = bl3;
        }
        int n12 = n8 & 0x10;
        if (n12 != 0) {
            boolean bl13 = false;
        } else {
            boolean bl14 = bl4;
        }
        int n13 = n8 & 0x20;
        if (n13 == 0) {
            bl6 = bl5;
        }
        bl3 = var9_13;
        bl4 = var11_18;
        bl5 = var12_22;
        void var7_8 = var13_26;
        secondFloorHelper.c0(f9, (boolean)var9_13, (boolean)var11_18, (boolean)var12_22, (boolean)var13_26, bl6);
    }

    public static /* synthetic */ long e(SecondFloorHelper secondFloorHelper) {
        return SecondFloorHelper.R(secondFloorHelper);
    }

    private final void e0() {
        Object object = this.a.d;
        float f9 = this.K();
        int n8 = 1;
        Object object2 = new float[n8];
        object2[0] = f9;
        Object object3 = "translationY";
        object = ObjectAnimator.ofFloat(object, (String)object3, (float[])object2);
        long l8 = this.c;
        ((ObjectAnimator)object).setDuration(l8);
        object2 = new DecelerateInterpolator;
        ((DecelerateInterpolator)object2)();
        ((Animator)object).setInterpolator((TimeInterpolator)object2);
        object2 = this.a.b;
        float f10 = this.K();
        float[] fArray = new float[n8];
        fArray[0] = f10;
        object3 = ObjectAnimator.ofFloat(object2, (String)object3, fArray);
        l8 = this.c;
        ((ObjectAnimator)object3).setDuration(l8);
        object2 = new DecelerateInterpolator;
        ((DecelerateInterpolator)object2)();
        ((Animator)object3).setInterpolator((TimeInterpolator)object2);
        this.a.b.setAlpha(0.0f);
        object2 = this.a.b;
        Intrinsics.g(object2, "arcCover");
        jg.c.k((View)object2);
        object2 = this.a.b;
        Object object4 = new float[n8];
        object4[0] = 1.0f;
        object2 = ObjectAnimator.ofFloat(object2, "alpha", (float[])object4);
        l8 = this.c;
        ((ObjectAnimator)object2).setDuration(l8);
        object4 = new DecelerateInterpolator;
        ((DecelerateInterpolator)object4)();
        ((Animator)object2).setInterpolator((TimeInterpolator)object4);
        object4 = new AnimatorSet;
        ((AnimatorSet)object4)();
        int n9 = 2;
        Animator[] animatorArray = new Animator[n9];
        animatorArray[0] = object3;
        animatorArray[n8] = object2;
        ((AnimatorSet)object4).playTogether(animatorArray);
        object3 = new AnimatorSet();
        object2 = new Animator[n9];
        object2[0] = object;
        object2[n8] = object4;
        ((AnimatorSet)object3).playTogether((Animator[])object2);
        object = new SecondFloorHelper$startGuideAnimation$1$1(this);
        ((Animator)object3).addListener((Animator.AnimatorListener)object);
        this.h = object3;
        ((AnimatorSet)object3).start();
    }

    public static /* synthetic */ int f(SecondFloorHelper secondFloorHelper) {
        return SecondFloorHelper.O(secondFloorHelper);
    }

    private final void f0() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        animatorSet = null;
        this.h = null;
        AnimatorSet animatorSet2 = this.i;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.i = null;
        this.C();
    }

    private static final Unit g(SecondFloorHelper secondFloorHelper, boolean bl) {
        if (bl) {
            secondFloorHelper.b0();
        } else {
            b b9 = ii.b.a;
            String string2 = secondFloorHelper.d;
            int n8 = 2;
            ii.b.d(b9, string2, false, n8, null);
            bl = secondFloorHelper.q;
            if (bl) {
                secondFloorHelper.W();
            }
        }
        return Unit.a;
    }

    private static final Unit h(SecondFloorHelper secondFloorHelper) {
        int n8 = 1;
        secondFloorHelper.w = n8;
        secondFloorHelper.Y("IDLE");
        SecondFloorHelper.H(secondFloorHelper, false, n8, null);
        return Unit.a;
    }

    public static final /* synthetic */ void i(SecondFloorHelper secondFloorHelper) {
        secondFloorHelper.E();
    }

    public static final /* synthetic */ void j(SecondFloorHelper secondFloorHelper) {
        secondFloorHelper.F();
    }

    public static final /* synthetic */ void k(SecondFloorHelper secondFloorHelper, boolean bl) {
        secondFloorHelper.G(bl);
    }

    public static final /* synthetic */ long l(SecondFloorHelper secondFloorHelper) {
        return secondFloorHelper.b;
    }

    public static final /* synthetic */ float m(SecondFloorHelper secondFloorHelper) {
        return secondFloorHelper.K();
    }

    public static final /* synthetic */ long n(SecondFloorHelper secondFloorHelper) {
        return secondFloorHelper.M();
    }

    public static final /* synthetic */ String o(SecondFloorHelper secondFloorHelper) {
        return secondFloorHelper.d;
    }

    public static final /* synthetic */ n0 p(SecondFloorHelper secondFloorHelper) {
        return secondFloorHelper.l;
    }

    public static final /* synthetic */ au.a q(SecondFloorHelper secondFloorHelper) {
        return secondFloorHelper.a;
    }

    public static final /* synthetic */ void r(SecondFloorHelper secondFloorHelper, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        secondFloorHelper.P(bl, bl2, bl3, bl4, bl5);
    }

    public static final /* synthetic */ boolean s(SecondFloorHelper secondFloorHelper) {
        return secondFloorHelper.r;
    }

    public static final /* synthetic */ void t(SecondFloorHelper secondFloorHelper, boolean bl) {
        secondFloorHelper.u = bl;
    }

    public static final /* synthetic */ void u(SecondFloorHelper secondFloorHelper, boolean bl) {
        secondFloorHelper.v = bl;
    }

    public static final /* synthetic */ void v(SecondFloorHelper secondFloorHelper, AnimatorSet animatorSet) {
        secondFloorHelper.h = animatorSet;
    }

    public static final /* synthetic */ void w(SecondFloorHelper secondFloorHelper, t1 t12) {
        secondFloorHelper.m = t12;
    }

    public static final /* synthetic */ void x(SecondFloorHelper secondFloorHelper, boolean bl) {
        secondFloorHelper.r = bl;
    }

    public static final /* synthetic */ void y(SecondFloorHelper secondFloorHelper, t1 t12) {
        secondFloorHelper.o = t12;
    }

    public static final /* synthetic */ void z(SecondFloorHelper secondFloorHelper) {
        secondFloorHelper.e0();
    }

    public final void D() {
        b b9 = ii.b.a;
        String string2 = this.d;
        b9.e(string2, false);
        this.u = false;
        o0.d(this.l, null, 1, null);
        this.f0();
        this.a.k.destroy();
        this.A = null;
    }

    public final void N() {
        int n8;
        this.y = n8 = this.y + 1;
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = this.x;
        int n9 = this.y;
        mMKV.putInt(string2, n9);
    }

    public final boolean Q() {
        return this.a.k.hasAd();
    }

    public final boolean S() {
        Object object;
        MMKV mMKV;
        int n8 = this.T();
        if (n8) {
            n8 = 0;
            mMKV = null;
        } else {
            mMKV = com.transsion.baselib.report.launch.b.a.b();
            object = this.x;
            n8 = mMKV.getInt((String)object, 0);
        }
        this.y = n8;
        int n9 = this.L();
        if (n8 < n9) {
            n8 = 1;
        } else {
            n8 = 0;
            mMKV = null;
        }
        if (!n8) {
            object = ii.b.a;
            String string2 = this.d;
            int n10 = 2;
            ii.b.d((b)object, string2, false, n10, null);
        }
        return n8;
    }

    public final boolean T() {
        long l8;
        Object object = com.transsion.baselib.report.launch.b.a;
        MMKV mMKV = ((com.transsion.baselib.report.launch.b)object).b();
        long l9 = 0L;
        String string2 = "zero_clock_timestamp_SecondFloorGuide";
        long l10 = mMKV.getLong(string2, l9);
        long l11 = System.currentTimeMillis();
        l10 = l11 - l10;
        long l12 = l10 - (l8 = 86400000L);
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 >= 0) {
            l13 = 1;
        } else {
            l13 = 0;
            mMKV = null;
        }
        if (l13 != false) {
            l9 = l0.c(l11);
            object = ((com.transsion.baselib.report.launch.b)object).b();
            ((MMKV)object).putLong(string2, l9);
        }
        return (boolean)l13;
    }

    public final void U(boolean bl, boolean bl2) {
        this.q = bl;
        this.a.k.loadAd(bl2);
    }

    public final void W() {
        boolean bl = this.w;
        if (bl) {
            return;
        }
        Function0 function0 = this.A;
        if (function0 == null) {
            return;
        }
        function0.invoke();
        this.A = null;
    }

    public final void X(String object, float f9, float f10) {
        Object object2 = "action";
        Intrinsics.h(object, (String)object2);
        int bl = ((String)object).hashCode();
        int n8 = 2;
        int n9 = 1;
        switch (bl) {
            default: {
                break;
            }
            case 1803427515: {
                String string4 = "REFRESH";
                boolean bl4 = ((String)object).equals(string4);
                if (!bl4) break;
                this.t = n9;
                this.I();
                this.a.b.refreshing();
                object = this.a.k;
                ((TrendingTwoLevelIrregularView)object).refreshing();
                break;
            }
            case 784527734: {
                String string5 = "HOVER_HALF";
                boolean bl5 = ((String)object).equals(string5);
                if (!bl5) break;
                n0 n04 = this.l;
                SecondFloorHelper$onAction$2 secondFloorHelper$onAction$4 = new SecondFloorHelper$onAction$2(this, null);
                int n12 = 3;
                this.n = object = kotlinx.coroutines.i.d(n04, null, null, secondFloorHelper$onAction$4, n12, null);
                break;
            }
            case 784487378: {
                String string6 = "HOVER_FULL";
                boolean bl6 = ((String)object).equals(string6);
                if (!bl6) break;
                n0 n02 = this.l;
                SecondFloorHelper$onAction$3 secondFloorHelper$onAction$3 = new SecondFloorHelper$onAction$3(this, null);
                int n10 = 3;
                this.n = object = kotlinx.coroutines.i.d(n02, null, null, secondFloorHelper$onAction$3, n10, null);
                break;
            }
            case 351156154: {
                String string7 = "SECOND_FLOOR_TRIGGER";
                boolean bl7 = ((String)object).equals(string7);
                if (!bl7) break;
                object = this.a.b;
                ((SecondFloorArcCoverView)object).secondFloorTrigger();
                break;
            }
            case 2372561: {
                boolean bl2;
                object2 = "MOVE";
                boolean bl8 = ((String)object).equals(object2);
                if (!bl8) break;
                bl8 = this.s;
                if (!bl8 && (bl2 = ((b)(object = ii.b.a)).a((String)(object2 = this.d)))) {
                    this.a.k.showAd();
                    object2 = this.d;
                    ii.b.g((b)object, (String)object2, null, n8, null);
                    this.u = n9;
                    this.s = n9;
                }
                this.a.d.setTranslationY(f9);
                object = this.a.b;
                object2 = CustomSwipeRefreshLayout.Companion;
                boolean bl3 = ((CustomSwipeRefreshLayout$a)object2).b();
                ((SecondFloorArcCoverView)object).setAbMode(bl3);
                ((View)object).setTranslationY(f9);
                ((View)object).setAlpha(f10);
                Intrinsics.e(object);
                jg.c.k((View)object);
                break;
            }
            case 2242516: {
                String string8 = "IDLE";
                boolean bl9 = ((String)object).equals(string8);
                if (!bl9) break;
                this.r = n9;
                SecondFloorHelper.H(this, false, n9, null);
                object = ii.b.a;
                string8 = this.d;
                ii.b.d((b)object, string8, false, n8, null);
                break;
            }
            case 2104482: {
                String string9 = "DOWN";
                boolean bl10 = ((String)object).equals(string9);
                if (!bl10) break;
                this.f0();
                break;
            }
            case 2715: {
                String string10 = "UP";
                boolean bl11 = ((String)object).equals(string10);
                if (!bl11) break;
                this.s = false;
                break;
            }
            case -659833836: {
                String string11 = "REFRESH_TRIGGER";
                boolean bl12 = ((String)object).equals(string11);
                if (!bl12) break;
                object = this.a.b;
                ((SecondFloorArcCoverView)object).refreshTrigger();
                break;
            }
            case -1294619603: {
                String string2 = "IDLE_TRIGGER";
                boolean bl4 = ((String)object).equals(string2);
                if (!bl4) break;
                object = this.a.b;
                ((SecondFloorArcCoverView)object).idleTrigger();
                break;
            }
            case -1435393951: {
                String string3 = "SECOND_FLOOR";
                boolean bl5 = ((String)object).equals(string3);
                if (!bl5) break;
                this.a.k.adClick();
                this.t = n9;
                n0 n03 = this.l;
                SecondFloorHelper$onAction$4 secondFloorHelper$onAction$4 = new SecondFloorHelper$onAction$4(this, null);
                int n11 = 3;
                this.p = object = kotlinx.coroutines.i.d(n03, null, null, secondFloorHelper$onAction$4, n11, null);
            }
        }
    }

    public final void Y(String string2) {
        Intrinsics.h(string2, "state");
        this.k = string2;
        Function1 function1 = this.j;
        if (function1 != null) {
            function1.invoke(string2);
        }
    }

    public final void Z(Function0 function0) {
        this.A = function0;
    }

    public final void a0(Function1 function1) {
        this.j = function1;
    }

    public final void b0() {
        boolean bl = this.q;
        if (!bl) {
            return;
        }
        Object object = ii.b.a;
        String string2 = this.d;
        bl = ((b)object).a(string2);
        if (!bl) {
            this.W();
            return;
        }
        object = this.m;
        string2 = null;
        if (object != null) {
            int n8 = 1;
            t1$a.b((t1)object, null, n8, null);
        }
        n0 n02 = this.l;
        SecondFloorHelper$showGuide$1 secondFloorHelper$showGuide$1 = new SecondFloorHelper$showGuide$1(this, null);
        this.m = object = kotlinx.coroutines.i.d(n02, null, null, secondFloorHelper$showGuide$1, 3, null);
    }
}

