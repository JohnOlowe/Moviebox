/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.blankj.utilcode.util.a0;
import com.cloud.hisavana.sdk.common.util.l0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.mediation.ad.TAdChoicesView;
import com.hisavana.mediation.ad.TMediaView;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$Companion;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager$Companion;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baseui.R$mipmap;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.gslb.GslbSdk;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberSource;
import com.transsion.postdetail.ad.AdInterceptTimerView;
import com.transsion.postdetail.ad.BaseVideoAdHelper$a;
import com.transsion.postdetail.ad.BaseVideoAdHelper$b;
import com.transsion.postdetail.ad.BaseVideoAdHelper$c;
import com.transsion.postdetail.ad.BaseVideoAdHelper$closeSceneAd$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$d;
import com.transsion.postdetail.ad.BaseVideoAdHelper$loadLandPauseAd$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$loadNativeAd$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$onAdLoad$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$showSceneAd$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$wrapperAdListener$1;
import com.transsion.postdetail.ad.VideoFloatingView;
import com.transsion.postdetail.ad.a;
import com.transsion.postdetail.ad.b;
import com.transsion.postdetail.ad.c;
import com.transsion.postdetail.ad.d;
import com.transsion.postdetail.ad.e;
import com.transsion.postdetail.ad.f;
import com.transsion.postdetail.ad.g;
import com.transsion.postdetail.ad.h;
import com.transsion.postdetail.ad.i;
import com.transsion.postdetail.ad.j;
import com.transsion.postdetail.ad.k;
import com.transsion.postdetail.ad.l;
import com.transsion.postdetail.ad.m;
import com.transsion.postdetail.ad.n;
import com.transsion.postdetail.ad.o;
import com.transsion.postdetail.ad.p;
import com.transsion.postdetail.ad.q;
import com.transsion.postdetail.ad.r;
import com.transsion.postdetail.ad.s;
import com.transsion.postdetail.ad.t;
import com.transsion.postdetail.ad.u;
import com.transsion.postdetail.ad.v;
import com.transsion.postdetail.ui.view.AdCountDownView;
import com.transsion.wrapperad.R$id;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.n0;
import so.q0;

public abstract class BaseVideoAdHelper {
    public static final BaseVideoAdHelper$a R;
    private final String A;
    private final String B;
    private BubbleTextView C;
    private AnimatorSet D;
    private int E;
    private int F;
    private final Lazy G;
    private final Lazy H;
    private final Lazy I;
    private final Lazy J;
    private final Lazy K;
    private int L;
    private final Lazy M;
    private g4.a N;
    private VideoFloatingView O;
    private String P;
    private boolean Q;
    private LifecycleCoroutineScope a;
    private String b;
    private Function1 c;
    private Function0 d;
    private BiddingNativeManager e;
    private BiddingInterstitialManager f;
    private String g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private long l;
    private boolean m;
    private int n;
    private boolean o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private CountDownTimer t;
    private CountDownTimer u;
    private long v;
    private long w;
    private long x;
    private long y;
    private final String z;

    static {
        BaseVideoAdHelper$a baseVideoAdHelper$a;
        R = baseVideoAdHelper$a = new BaseVideoAdHelper$a(null);
    }

    public BaseVideoAdHelper() {
        String string2;
        this.g = string2 = "";
        this.z = "bubble_tip_video_start";
        this.A = "bubble_tip_interpolate";
        this.B = "floating_show_time";
        Object object = new q(this);
        this.G = object = LazyKt.b((Function0)object);
        object = new r(this);
        this.H = object = LazyKt.b((Function0)object);
        object = new s(this);
        this.I = object = LazyKt.b((Function0)object);
        object = new t(this);
        this.J = object = LazyKt.b((Function0)object);
        object = new u(this);
        this.K = object = LazyKt.b((Function0)object);
        object = new v();
        this.M = object = LazyKt.b((Function0)object);
        this.P = string2;
    }

    public static final /* synthetic */ void A(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.c1();
    }

    public static final /* synthetic */ void B(BaseVideoAdHelper baseVideoAdHelper, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        baseVideoAdHelper.L1(biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void C(BaseVideoAdHelper baseVideoAdHelper, String string2, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        baseVideoAdHelper.M1(string2, biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void D(BaseVideoAdHelper baseVideoAdHelper, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        baseVideoAdHelper.V1(biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void E(BaseVideoAdHelper baseVideoAdHelper, String string2) {
        baseVideoAdHelper.Z1(string2);
    }

    private final void E1(ViewGroup object, boolean bl) {
        float f9;
        int n8;
        Object object2 = null;
        if (object != null) {
            String string2 = "adVolumeImage";
            object = (ImageView)((View)object).findViewWithTag(string2);
        } else {
            n8 = 0;
            object = null;
            f9 = 0.0f;
        }
        if (object != null) {
            boolean bl2 = (object = ((View)object).getLayoutParams()) instanceof FrameLayout.LayoutParams;
            if (bl2) {
                object2 = object;
                object2 = (FrameLayout.LayoutParams)object;
            }
            if (object2 != null) {
                n8 = 8388691;
                f9 = 1.175506E-38f;
                ((FrameLayout.LayoutParams)object2).gravity = n8;
                if (bl) {
                    ((FrameLayout.LayoutParams)object2).leftMargin = n8 = a0.a(8.0f);
                    ((FrameLayout.LayoutParams)object2).bottomMargin = n8;
                    f9 = 20.0f;
                    ((FrameLayout.LayoutParams)object2).width = n8 = a0.a(f9);
                    ((FrameLayout.LayoutParams)object2).height = n8;
                } else {
                    n8 = this.h ? 1 : 0;
                    int n9 = 1098907648;
                    float f10 = 16.0f;
                    if (n8 != 0) {
                        n8 = n9;
                        f9 = f10;
                    } else {
                        n8 = 0x41400000;
                        f9 = 12.0f;
                    }
                    ((FrameLayout.LayoutParams)object2).leftMargin = n8 = a0.a(f9);
                    n8 = this.h ? 1 : 0;
                    if (n8 == 0) {
                        int n10 = 1092616192;
                        f10 = 10.0f;
                    }
                    ((FrameLayout.LayoutParams)object2).bottomMargin = n8 = a0.a(f10);
                    n8 = this.h ? 1 : 0;
                    if (n8 != 0) {
                        n8 = 1110441984;
                        f9 = 44.0f;
                    } else {
                        n8 = 1105199104;
                        f9 = 28.0f;
                    }
                    ((FrameLayout.LayoutParams)object2).width = n8 = a0.a(f9);
                    ((FrameLayout.LayoutParams)object2).height = n8;
                }
            }
        }
    }

    public static final /* synthetic */ void F(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.e2();
    }

    private final void F0() {
        AdCountDownView adCountDownView = this.W();
        if (adCountDownView != null) {
            d d9 = new d(this);
            adCountDownView.setOnClickListener(d9);
        }
    }

    public static final /* synthetic */ BaseVideoAdHelper$wrapperAdListener$1 G(BaseVideoAdHelper baseVideoAdHelper, String string2, Function0 function0, Function0 function02) {
        return baseVideoAdHelper.g2(string2, function0, function02);
    }

    private static final void G0(BaseVideoAdHelper baseVideoAdHelper, View view) {
        BaseVideoAdHelper.M(baseVideoAdHelper, false, null, 2, null);
    }

    private static final void G1(BaseVideoAdHelper baseVideoAdHelper) {
        int n8;
        baseVideoAdHelper.b2();
        baseVideoAdHelper.E = n8 = baseVideoAdHelper.E + 1;
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = baseVideoAdHelper.z;
        int n9 = baseVideoAdHelper.E;
        mMKV.putInt(string2, n9);
    }

    private static final int H0(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.k0();
    }

    private static final void H1(BaseVideoAdHelper baseVideoAdHelper) {
        int n8;
        baseVideoAdHelper.b2();
        baseVideoAdHelper.F = n8 = baseVideoAdHelper.F + 1;
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = baseVideoAdHelper.A;
        int n9 = baseVideoAdHelper.F;
        mMKV.putInt(string2, n9);
    }

    private static final int I0(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.l0();
    }

    private final void I1() {
        boolean bl = this.o;
        if (!bl && !(bl = this.s) && (bl = this.O0())) {
            this.o = bl = true;
            g g9 = new g(this);
            h h9 = new h(this);
            this.U0(g9, h9);
        }
    }

    private static final int J(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.X("VideoInterpolateBidScene");
    }

    private static final int J0(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.m0();
    }

    private static final Unit J1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.c2();
        return Unit.a;
    }

    private static final int K(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.X("VideoStartBidScene");
    }

    private static final Unit K1(BaseVideoAdHelper baseVideoAdHelper) {
        long l8;
        baseVideoAdHelper.o = false;
        baseVideoAdHelper.v = 0L;
        baseVideoAdHelper.w = l8 = System.currentTimeMillis();
        return Unit.a;
    }

    private final void L1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        boolean bl = this.h;
        if (bl && !(bl = this.q)) {
            BiddingInterstitialManager biddingInterstitialManager;
            bl = true;
            this.H(bl);
            this.k = bl;
            this.r = bl;
            Object object = this.f0();
            if (object != null && (object = ((View)object).getContext()) != null && (biddingInterstitialManager = this.f) != null) {
                Object object2 = object;
                object2 = (AppCompatActivity)object;
                int n8 = 4;
                AbsAdBidding.R0(biddingInterstitialManager, (Activity)object2, biddingIntermediateMaterialBean, false, n8, null);
            }
            this.R();
        }
    }

    public static /* synthetic */ void M(BaseVideoAdHelper object, boolean bl, Function0 function0, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                function0 = null;
            }
            ((BaseVideoAdHelper)object).L(bl, function0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkMember");
        throw object;
    }

    private final void M1(String string2, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        long l8;
        this.P = string2;
        boolean bl = true;
        this.H(bl);
        this.m = bl;
        this.l = l8 = System.currentTimeMillis();
        Object object = this.f0();
        if (object != null && (object = ((View)object).getContext()) != null) {
            Object object2 = cy.b.a;
            Object object3 = this.e;
            object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
            object = ((cy.b)object2).a((Context)object, (String)object3);
            object2 = this.e0();
            if (object2 != null) {
                object3 = this.e;
                ((NativeWrapperAdView)object2).bindNativeView((BiddingNativeManager)object3, (com.transsion.ad.bidding.base.r)object, biddingIntermediateMaterialBean);
            }
        }
        biddingIntermediateMaterialBean = null;
        this.g1(false);
        object = this.f0();
        if (object != null) {
            ((View)object).setVisibility(0);
        }
        this.I(string2);
        this.R0();
    }

    private final boolean N0(int n8, long l8) {
        long l9;
        l8 = Math.abs(System.currentTimeMillis() - l8);
        long l10 = l8 - (l9 = (long)n8);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        n8 = n8 > 0 ? 1 : 0;
        return n8 != 0;
    }

    private static final Unit O1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.H(false);
        return Unit.a;
    }

    private static final Unit P1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.H(false);
        return Unit.a;
    }

    private final void Q1(String string2, Function0 function0, Function0 function02) {
        LifecycleCoroutineScope lifecycleCoroutineScope = this.a;
        if (lifecycleCoroutineScope != null) {
            BaseVideoAdHelper$showSceneAd$1 baseVideoAdHelper$showSceneAd$1 = new BaseVideoAdHelper$showSceneAd$1(string2, this, function0, function02, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, baseVideoAdHelper$showSceneAd$1, n8, null);
        }
    }

    static /* synthetic */ void R1(BaseVideoAdHelper object, String string2, Function0 function0, Function0 function02, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 2;
            if (n9 != 0) {
                function0 = null;
            }
            if ((n8 &= 4) != 0) {
                function02 = null;
            }
            super.Q1(string2, function0, function02);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSceneAd");
        throw object;
    }

    private static final int S() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoFloatingNativeScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "showMax")) != null ? ((JsonElement)object).getAsInt() : 10;
        return n8;
    }

    private final boolean S0() {
        int n8 = this.n;
        int n9 = this.p0();
        n8 = n8 < n9 ? 1 : 0;
        return n8 != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final int T(String object) {
        int n8 = ((String)object).hashCode();
        int n9 = -172473003;
        int n10 = 10;
        if (n8 != n9) {
            n9 = -73588874;
            if (n8 != n9) {
                String string2;
                boolean bl;
                n9 = 2049503279;
                if (n8 != n9 || !(bl = ((String)object).equals(string2 = "VideoEndBidScene"))) return 0;
                object = com.transsion.ad.scene.d.a.b(string2);
                if (object == null) return n10;
                string2 = "videoEndAdCountdownTime";
                if ((object = ((JsonObject)object).get(string2)) == null) return n10;
                return ((JsonElement)object).getAsInt();
            }
            String string3 = "VideoStartBidScene";
            boolean bl = ((String)object).equals(string3);
            if (!bl) return 0;
            object = com.transsion.ad.scene.d.a.b(string3);
            if (object == null) return n10;
            string3 = "videoStartAdCountdownTime";
            if ((object = ((JsonObject)object).get(string3)) == null) return n10;
            return ((JsonElement)object).getAsInt();
        }
        String string4 = "VideoInterpolateBidScene";
        boolean bl = ((String)object).equals(string4);
        if (!bl) {
            return 0;
        }
        object = com.transsion.ad.scene.d.a.b(string4);
        if (object == null) return n10;
        string4 = "videoInterpolateAdCountdownTime";
        if ((object = ((JsonObject)object).get(string4)) == null) return n10;
        return ((JsonElement)object).getAsInt();
    }

    private static final Unit T1() {
        return Unit.a;
    }

    private final void U0(Function0 function0, Function0 function02) {
        m m8 = new m(function0);
        function0 = new n(this, function02);
        this.Q1("VideoInterpolateBidScene", m8, function0);
    }

    private static final Unit U1(BaseVideoAdHelper baseVideoAdHelper) {
        Function1 function1 = baseVideoAdHelper.c;
        if (function1 != null) {
            Boolean bl = Boolean.FALSE;
            function1.invoke(bl);
        }
        baseVideoAdHelper.b1();
        return Unit.a;
    }

    private static final Unit V0(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    private final void V1(BiddingIntermediateMaterialBean object) {
        e e9;
        boolean bl = this.h;
        if (bl) {
            return;
        }
        bl = true;
        this.H(bl);
        this.k = bl;
        Object object2 = this.e0();
        if (object2 != null && (object2 = ((View)object2).getContext()) != null) {
            Object object3 = cy.b.a;
            Object object4 = this.e;
            object4 = object4 != null ? ((AbsAdBidding)object4).getSceneId() : null;
            object2 = ((cy.b)object3).a((Context)object2, (String)object4);
            object3 = this.V();
            if (object3 != null) {
                object4 = this.e;
                ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object4, (com.transsion.ad.bidding.base.r)object2, (BiddingIntermediateMaterialBean)object);
            }
        }
        this.g1(bl);
        object = this.g0();
        if (object != null) {
            bl = false;
            e9 = null;
            ((View)object).setVisibility(0);
        }
        if ((object = this.s0()) != null) {
            e9 = new e(this);
            ((View)object).setOnClickListener(e9);
        }
        this.R();
    }

    private static final Unit W0(BaseVideoAdHelper baseVideoAdHelper, Function0 function0) {
        baseVideoAdHelper.H(false);
        function0.invoke();
        return Unit.a;
    }

    private static final void W1(BaseVideoAdHelper baseVideoAdHelper, View view) {
        baseVideoAdHelper.O();
    }

    private final int X(String object) {
        Object object2 = com.transsion.ad.scene.d.a;
        int n8 = (object = ((com.transsion.ad.scene.d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "bubbleFrequency"))) != null ? ((JsonElement)object).getAsInt() : 3;
        return n8;
    }

    private static final Unit Y1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.H(false);
        baseVideoAdHelper.b1();
        return Unit.a;
    }

    private final void Z0(String string2, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.g = string2;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.a;
        if (lifecycleCoroutineScope != null) {
            BaseVideoAdHelper$onAdLoad$1 baseVideoAdHelper$onAdLoad$1 = new BaseVideoAdHelper$onAdLoad$1(string2, this, biddingIntermediateMaterialBean, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, baseVideoAdHelper$onAdLoad$1, n8, null);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void Z1(String object) {
        block9: {
            Throwable throwable2;
            Object object2;
            block8: {
                block7: {
                    VideoFloatingView videoFloatingView;
                    int n8;
                    if (object == null) return;
                    int n9 = this.h;
                    if (n9 == 0) {
                        return;
                    }
                    object2 = "VideoStartBidScene";
                    n9 = Intrinsics.c(object, object2);
                    if (n9 == 0 && (n8 = (int)(Intrinsics.c(object, object2 = "VideoInterpolateBidScene") ? 1 : 0)) == 0) {
                        return;
                    }
                    n8 = this.L;
                    n9 = this.h0();
                    if (n8 >= n9) {
                        return;
                    }
                    try {
                        object = Result.Companion;
                        object = this.N;
                        n9 = 0;
                        object2 = null;
                        if (object == null) break block7;
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                    boolean bl = (object = object.getRoot()) instanceof ConstraintLayout;
                    if (!bl) return;
                    object = (ConstraintLayout)object;
                    if (object == null) {
                        return;
                    }
                    Object object3 = GslbSdk.context;
                    String string2 = "context";
                    Intrinsics.g(object3, string2);
                    int n10 = 2;
                    this.O = videoFloatingView = new VideoFloatingView((Context)object3, null, n10, null);
                    object2 = this.a;
                    object3 = new p(this);
                    videoFloatingView.show((LifecycleCoroutineScope)object2, (ConstraintLayout)object, (Function0)object3);
                    object2 = Unit.a;
                }
                object = Result.constructor-impl(object2);
                break block9;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        Result.box-impl(object);
    }

    public static /* synthetic */ void a(BaseVideoAdHelper baseVideoAdHelper) {
        BaseVideoAdHelper.H1(baseVideoAdHelper);
    }

    private final String a0(long l8) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l8);
        stringBuilder.append("s");
        return stringBuilder.toString();
    }

    private static final Unit a2(BaseVideoAdHelper baseVideoAdHelper) {
        int n8;
        baseVideoAdHelper.L = n8 = baseVideoAdHelper.L + 1;
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = baseVideoAdHelper.B;
        int n9 = baseVideoAdHelper.L;
        mMKV.putInt(string2, n9);
        return Unit.a;
    }

    public static /* synthetic */ Unit b(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.Y1(baseVideoAdHelper);
    }

    private final void b1() {
        Function0 function0 = this.d;
        if (function0 != null) {
            function0.invoke();
        }
        this.d = null;
    }

    private final void b2() {
        int n8;
        View view = this.e0();
        if (view != null) {
            n8 = R$id.bubble_tip;
            view = (BubbleTextView)view.findViewById(n8);
        } else {
            view = null;
        }
        this.C = view;
        if (view != null) {
            n8 = 3;
            Object object = new float[n8];
            float[] fArray = object;
            object[0] = -35.0f;
            fArray[1] = 15.0f;
            fArray[2] = -35.0f;
            object = ObjectAnimator.ofFloat((Object)view, "translationY", (float[])object);
            long l8 = 900L;
            ((ObjectAnimator)object).setDuration(l8);
            Object object2 = new AccelerateDecelerateInterpolator();
            ((Animator)object).setInterpolator((TimeInterpolator)object2);
            ((ValueAnimator)object).setRepeatCount(-1);
            int n9 = 1;
            ((ValueAnimator)object).setRepeatMode(n9);
            object2 = new AnimatorSet();
            ((AnimatorSet)object2).play((Animator)object);
            ((AnimatorSet)object2).start();
            jg.c.k(view);
            this.D = object2;
        }
    }

    public static /* synthetic */ void c(TMediaView tMediaView, BaseVideoAdHelper baseVideoAdHelper) {
        BaseVideoAdHelper.m1(tMediaView, baseVideoAdHelper);
    }

    private final void c1() {
        long l8;
        this.v = 0L;
        this.w = l8 = System.currentTimeMillis();
    }

    private final void c2() {
        Object object;
        int n8 = this.s;
        if (n8 != 0) {
            this.o = false;
            return;
        }
        this.R();
        n8 = this.o0();
        long l8 = n8;
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        int n9 = 1000;
        long l9 = n9;
        ref$LongRef.element = l9 = l8 / l9;
        Object object2 = this.d0();
        if (object2 != null) {
            jg.c.k((View)object2);
        }
        if ((object2 = this.d0()) != null && (object2 = ((AdInterceptTimerView)object2).getBind()) != null && (object2 = ((so.f)object2).d) != null) {
            long l10 = ref$LongRef.element;
            object = this.a0(l10);
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object2 = this.d0()) != null && (object2 = ((AdInterceptTimerView)object2).getBind()) != null && (object2 = ((so.f)object2).f) != null) {
            object = new k(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        this.u = object2 = new BaseVideoAdHelper$d(l8, this, ref$LongRef);
        ((CountDownTimer)object2).start();
    }

    public static /* synthetic */ int d() {
        return BaseVideoAdHelper.S();
    }

    private final void d1() {
        int n8;
        Object object = this.e0();
        View view = null;
        if (object != null) {
            n8 = R$id.adChoicesViewCard;
            object = (CardView)object.findViewById(n8);
        } else {
            object = null;
        }
        if (object != null) {
            float f9;
            ViewGroup.LayoutParams layoutParams = object.getLayoutParams();
            int n9 = layoutParams instanceof ConstraintLayout$b;
            if (n9 != 0) {
                layoutParams = (ConstraintLayout$b)layoutParams;
            } else {
                n8 = 0;
                layoutParams = null;
            }
            if (layoutParams != null) {
                n9 = this.h;
                if (n9 != 0) {
                    n9 = 1098907648;
                    f9 = 16.0f;
                } else {
                    n9 = 0x41400000;
                    f9 = 12.0f;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).leftMargin = n9 = a0.a(f9);
                ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n9;
            }
            n8 = 0;
            layoutParams = null;
            n9 = (object = object.getChildAt(0)) instanceof TAdChoicesView;
            object = n9 != 0 ? (TAdChoicesView)object : null;
            if ((object = object != null ? object.getChildAt(0) : null) != null) {
                layoutParams = object.getLayoutParams();
                n9 = this.h ? 1 : 0;
                if (n9 != 0) {
                    n9 = 1104150528;
                    f9 = 26.0f;
                } else {
                    n9 = 1102053376;
                    f9 = 22.0f;
                }
                layoutParams.width = n9 = a0.a(f9);
                layoutParams.height = n9;
                n8 = object instanceof ImageView;
                if (n8 != 0) {
                    view = object;
                    view = (ImageView)object;
                }
                if (view != null) {
                    object = ImageView.ScaleType.FIT_CENTER;
                    ((ImageView)view).setScaleType((ImageView.ScaleType)((Object)object));
                }
                this.f1();
            } else {
                this.f1();
            }
        }
    }

    private static final void d2(BaseVideoAdHelper baseVideoAdHelper, View view) {
        BaseVideoAdHelper.M(baseVideoAdHelper, false, null, 2, null);
    }

    public static /* synthetic */ Unit e() {
        return BaseVideoAdHelper.T1();
    }

    private final void e2() {
        boolean bl;
        Object object = this.D;
        if (object != null && (bl = ((AnimatorSet)object).isRunning())) {
            ((AnimatorSet)object).cancel();
        }
        if ((object = this.C) != null) {
            jg.c.g((View)object);
        }
        this.D = null;
    }

    public static /* synthetic */ Unit f(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.O1(baseVideoAdHelper);
    }

    private final void f1() {
        Object object = this.W();
        if (object != null) {
            float f9;
            int n8;
            Object object2 = ((View)object).getLayoutParams();
            int n9 = object2 instanceof FrameLayout.LayoutParams;
            if (n9 != 0) {
                object2 = (FrameLayout.LayoutParams)object2;
            } else {
                n8 = 0;
                f9 = 0.0f;
                object2 = null;
            }
            n9 = 0x41400000;
            float f10 = 12.0f;
            if (object2 != null) {
                float f11;
                int n10 = this.h;
                if (n10 != 0) {
                    n10 = 1098907648;
                    f11 = 16.0f;
                } else {
                    n10 = n9;
                    f11 = f10;
                }
                ((FrameLayout.LayoutParams)object2).topMargin = n10 = a0.a(f11);
                ((FrameLayout.LayoutParams)object2).rightMargin = n10;
            }
            if ((n8 = this.h) != 0) {
                n9 = 1096810496;
                f10 = 14.0f;
            }
            if ((object2 = ((AdCountDownView)object).getBind()) != null && (object2 = ((q0)object2).d) != null) {
                float f12;
                ViewGroup.LayoutParams layoutParams = ((View)object2).getLayoutParams();
                int n11 = this.h;
                if (n11 != 0) {
                    n11 = 1105199104;
                    f12 = 28.0f;
                } else {
                    n11 = 1103101952;
                    f12 = 24.0f;
                }
                layoutParams.height = n11 = a0.a(f12);
                ((TextView)object2).setTextSize(f10);
            }
            if ((object2 = ((AdCountDownView)object).getBind()) != null && (object2 = ((q0)object2).e) != null) {
                ((TextView)object2).setTextSize(f10);
            }
            if ((object = ((AdCountDownView)object).getBind()) != null && (object = ((q0)object).b) != null) {
                object = ((View)object).getLayoutParams();
                n8 = this.h;
                if (n8 != 0) {
                    n8 = 1099956224;
                    f9 = 18.0f;
                } else {
                    n8 = 1097859072;
                    f9 = 15.0f;
                }
                ((ViewGroup.LayoutParams)object).width = n8 = a0.a(f9);
                ((ViewGroup.LayoutParams)object).height = n8;
            }
        }
    }

    public static /* synthetic */ Unit g(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.U1(baseVideoAdHelper);
    }

    private final BaseVideoAdHelper$wrapperAdListener$1 g2(String string2, Function0 function0, Function0 function02) {
        BaseVideoAdHelper$wrapperAdListener$1 baseVideoAdHelper$wrapperAdListener$1 = new BaseVideoAdHelper$wrapperAdListener$1(this, function0, string2, function02);
        return baseVideoAdHelper$wrapperAdListener$1;
    }

    public static /* synthetic */ int h(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.H0(baseVideoAdHelper);
    }

    private final void h1() {
        int n8;
        View view = this.e0();
        if (view != null) {
            n8 = R$id.bubble_tip;
            view = (BubbleTextView)view.findViewById(n8);
        } else {
            view = null;
        }
        this.C = view;
        if (view != null) {
            float f9;
            n8 = this.h ? 1 : 0;
            if (n8 != 0) {
                n8 = 1098907648;
                f9 = 16.0f;
            } else {
                n8 = 0x41400000;
                f9 = 12.0f;
            }
            ((TextView)view).setTextSize(f9);
            n8 = this.h ? 1 : 0;
            if (n8 != 0) {
                n8 = 1121714176;
                f9 = 110.0f;
            } else {
                n8 = 1119092736;
                f9 = 90.0f;
            }
            n8 = a0.a(f9);
            f9 = n8;
            ((BubbleTextView)view).setArrowPosition(f9);
        }
    }

    public static /* synthetic */ int i(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.I0(baseVideoAdHelper);
    }

    public static /* synthetic */ Unit j(BaseVideoAdHelper baseVideoAdHelper, Function0 function0) {
        return BaseVideoAdHelper.W0(baseVideoAdHelper, function0);
    }

    private final void j1() {
        AdInterceptTimerView adInterceptTimerView = this.d0();
        if (adInterceptTimerView != null) {
            float f9;
            int n8;
            int n9;
            ViewGroup.LayoutParams layoutParams = adInterceptTimerView.getLayoutParams();
            int n10 = layoutParams instanceof ConstraintLayout$b;
            if (n10 != 0) {
                layoutParams = (ConstraintLayout$b)layoutParams;
            } else {
                n9 = 0;
                layoutParams = null;
            }
            n10 = 0x41400000;
            float f10 = 12.0f;
            if (layoutParams != null) {
                n8 = this.h;
                if (n8 != 0) {
                    n8 = 1098907648;
                    f9 = 16.0f;
                } else {
                    n8 = n10;
                    f9 = f10;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n8 = a0.a(f9);
            }
            n9 = adInterceptTimerView.getChildCount();
            f9 = 0.0f;
            for (n8 = 0; n8 < n9; ++n8) {
                float f11;
                View view = adInterceptTimerView.getChildAt(n8);
                int n11 = view instanceof AppCompatTextView;
                if (n11 == 0) continue;
                view = (AppCompatTextView)view;
                n11 = this.h;
                if (n11 != 0) {
                    n11 = 1096810496;
                    f11 = 14.0f;
                } else {
                    n11 = n10;
                    f11 = f10;
                }
                ((TextView)view).setTextSize(f11);
            }
        }
    }

    public static /* synthetic */ void k(BaseVideoAdHelper baseVideoAdHelper, View view) {
        BaseVideoAdHelper.W1(baseVideoAdHelper, view);
    }

    private final void k1() {
        int n8;
        Object object = this.j0();
        if (object != null && (object = (n8 = (object = ((View)object).getLayoutParams()) instanceof ConstraintLayout$b) != 0 ? (ConstraintLayout$b)object : null) != null) {
            ((ViewGroup.MarginLayoutParams)object).width = n8 = -1;
            boolean bl = this.h;
            if (!bl) {
                ViewGroup viewGroup = this.B0();
                if (viewGroup != null) {
                    n8 = viewGroup.getHeight();
                } else {
                    double d9 = (double)((ViewGroup.MarginLayoutParams)object).width * 9.0;
                    int n9 = 16;
                    double d10 = n9;
                    n8 = (int)(d9 /= d10);
                }
            }
            ((ViewGroup.MarginLayoutParams)object).height = n8;
        }
    }

    public static /* synthetic */ int l(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.J0(baseVideoAdHelper);
    }

    private final void l1() {
        boolean bl;
        Object object = this.e;
        if (object != null && !(bl = ((BiddingNativeManager)object).U0())) {
            return;
        }
        object = this.e0();
        if (object != null) {
            int n8 = R$id.native_ad_media;
            object = (TMediaView)((View)object).findViewById(n8);
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            o o8 = new o((TMediaView)object, this);
            ((View)object).post(o8);
        }
    }

    public static /* synthetic */ void m(BaseVideoAdHelper baseVideoAdHelper, View view) {
        BaseVideoAdHelper.G0(baseVideoAdHelper, view);
    }

    private static final void m1(TMediaView view, BaseVideoAdHelper object) {
        boolean bl;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        boolean bl2 = layoutParams instanceof ConstraintLayout$b;
        layoutParams = bl2 ? (ConstraintLayout$b)layoutParams : null;
        bl2 = false;
        int n8 = -1;
        if (layoutParams != null) {
            bl = ((BaseVideoAdHelper)object).h;
            if (bl) {
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n8;
                ((ConstraintLayout$b)layoutParams).I = null;
            } else {
                ((ViewGroup.MarginLayoutParams)layoutParams).height = 0;
                ((ConstraintLayout$b)layoutParams).I = object = "H,16:9";
            }
        }
        if ((view = ((TMediaView)view).getMediaView()) != null) {
            object = view.getLayoutParams();
            ((ViewGroup.LayoutParams)object).height = n8;
            view.requestLayout();
            bl = view instanceof ViewGroup;
            if (bl) {
                if ((view = ((ViewGroup)view).getChildAt(0)) != null && (object = view.getLayoutParams()) != null) {
                    ((ViewGroup.LayoutParams)object).height = n8;
                }
                if (view != null) {
                    view.requestLayout();
                }
            }
        }
    }

    public static /* synthetic */ Unit n(Function0 function0) {
        return BaseVideoAdHelper.V0(function0);
    }

    public static /* synthetic */ Unit o(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.P1(baseVideoAdHelper);
    }

    public static /* synthetic */ void p(BaseVideoAdHelper baseVideoAdHelper) {
        BaseVideoAdHelper.G1(baseVideoAdHelper);
    }

    public static /* synthetic */ int q(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.J(baseVideoAdHelper);
    }

    private final void q1() {
        Object object = this.f0();
        if (object != null) {
            int n8;
            object = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object).width = n8 = -1;
            boolean bl = this.h;
            if (!bl) {
                ViewGroup viewGroup = this.B0();
                if (viewGroup != null) {
                    n8 = viewGroup.getHeight();
                } else {
                    double d9 = (double)((ViewGroup.LayoutParams)object).width * 9.0;
                    int n9 = 16;
                    double d10 = n9;
                    n8 = (int)(d9 /= d10);
                }
            }
            ((ViewGroup.LayoutParams)object).height = n8;
        }
    }

    public static /* synthetic */ void r(BaseVideoAdHelper baseVideoAdHelper, View view) {
        BaseVideoAdHelper.d2(baseVideoAdHelper, view);
    }

    private final void r1() {
        int n8;
        View view = this.e0();
        int n9 = 0;
        float f9 = 0.0f;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            n8 = R$id.native_ad_action;
            view = (AppCompatTextView)view.findViewById(n8);
        } else {
            view = null;
        }
        if (view != null) {
            float f10;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            int n10 = layoutParams2 instanceof ConstraintLayout$b;
            if (n10 != 0) {
                layoutParams = layoutParams2;
                layoutParams = (ConstraintLayout$b)layoutParams2;
            }
            n8 = 1098907648;
            float f11 = 16.0f;
            if (layoutParams != null) {
                n10 = this.h;
                if (n10 != 0) {
                    n10 = 1110441984;
                    f10 = 44.0f;
                } else {
                    n10 = 1105199104;
                    f10 = 28.0f;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n10 = a0.a(f10);
                n10 = this.h ? 1 : 0;
                if (n10 != 0) {
                    n10 = 1116864512;
                    f10 = 73.0f;
                } else {
                    n10 = 1112539136;
                    f10 = 52.0f;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).rightMargin = n10 = a0.a(f10);
                n10 = this.h ? 1 : 0;
                if (n10 != 0) {
                    n10 = n8;
                    f10 = f11;
                } else {
                    n10 = 1092616192;
                    f10 = 10.0f;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n10 = a0.a(f10);
            }
            if ((n9 = this.h) != 0) {
                n9 = n8;
                f9 = f11;
            } else {
                n9 = 0x41400000;
                f9 = 12.0f;
            }
            ((TextView)view).setTextSize(f9);
            n9 = this.h ? 1 : 0;
            if (n9 == 0) {
                n8 = 0x40C00000;
                f11 = 6.0f;
            }
            n9 = a0.a(f11);
            n8 = 3;
            f11 = 4.2E-45f;
            n10 = 4;
            f10 = 5.6E-45f;
            view.setPadding(n9, n8, n9, n10);
        }
    }

    public static /* synthetic */ Unit s(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.J1(baseVideoAdHelper);
    }

    public static /* synthetic */ Unit t(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.a2(baseVideoAdHelper);
    }

    public static /* synthetic */ int u(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.K(baseVideoAdHelper);
    }

    public static /* synthetic */ Unit v(BaseVideoAdHelper baseVideoAdHelper) {
        return BaseVideoAdHelper.K1(baseVideoAdHelper);
    }

    private final void v1() {
        View view = this.g0();
        if (view != null) {
            int n8;
            float f9;
            int n9;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                n9 = this.h;
                if (n9 != 0) {
                    n9 = 1138032640;
                    f9 = 426.0f;
                } else {
                    n9 = 1130037248;
                    f9 = 219.0f;
                }
                layoutParams.width = n9 = a0.a(f9);
                n9 = this.h ? 1 : 0;
                if (n9 != 0) {
                    n9 = 1131413504;
                    f9 = 240.0f;
                } else {
                    n9 = 1123418112;
                    f9 = 123.0f;
                }
                layoutParams.height = n9 = a0.a(f9);
            }
            if ((view = (AppCompatTextView)view.findViewById(n8 = R$id.native_ad_action)) != null) {
                float f10;
                layoutParams = view.getLayoutParams();
                n9 = layoutParams instanceof ConstraintLayout$b;
                if (n9 != 0) {
                    layoutParams = (ConstraintLayout$b)layoutParams;
                } else {
                    n8 = 0;
                    f10 = 0.0f;
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    n9 = this.h ? 1 : 0;
                    if (n9 != 0) {
                        n9 = 0x42000000;
                        f9 = 32.0f;
                    } else {
                        n9 = 1101004800;
                        f9 = 20.0f;
                    }
                    ((ViewGroup.MarginLayoutParams)layoutParams).height = n9 = a0.a(f9);
                    f9 = 8.0f;
                    ((ViewGroup.MarginLayoutParams)layoutParams).rightMargin = n9 = a0.a(f9);
                    ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n9;
                }
                if ((n8 = (int)(this.h ? 1 : 0)) != 0) {
                    n8 = 1096810496;
                    f10 = 14.0f;
                } else {
                    n8 = 0x41400000;
                    f10 = 12.0f;
                }
                ((TextView)view).setTextSize(f10);
            }
        }
    }

    public static final /* synthetic */ String w(BaseVideoAdHelper baseVideoAdHelper, long l8) {
        return baseVideoAdHelper.a0(l8);
    }

    public static final /* synthetic */ String x(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.P;
    }

    public static final /* synthetic */ void y(BaseVideoAdHelper baseVideoAdHelper, String string2, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        baseVideoAdHelper.Z0(string2, biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void z(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.b1();
    }

    private final int z0() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoStartBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "interval")) != null ? ((JsonElement)object).getAsInt() : 1440;
        return n8 * 60000;
    }

    private final void z1() {
        int n8;
        Object object = this.y0();
        if (object != null && (object = (n8 = (object = ((View)object).getLayoutParams()) instanceof FrameLayout.LayoutParams) != 0 ? (FrameLayout.LayoutParams)object : null) != null) {
            float f9;
            n8 = this.h;
            if (n8 != 0) {
                n8 = 1110441984;
                f9 = 44.0f;
            } else {
                n8 = 1105199104;
                f9 = 28.0f;
            }
            ((FrameLayout.LayoutParams)object).width = n8 = a0.a(f9);
            ((FrameLayout.LayoutParams)object).height = n8;
            n8 = this.h ? 1 : 0;
            int n9 = 1098907648;
            float f10 = 16.0f;
            if (n8 != 0) {
                n8 = n9;
                f9 = f10;
            } else {
                n8 = 0x41400000;
                f9 = 12.0f;
            }
            ((FrameLayout.LayoutParams)object).rightMargin = n8 = a0.a(f9);
            n8 = this.h ? 1 : 0;
            if (n8 == 0) {
                n9 = 1092616192;
                f10 = 10.0f;
            }
            ((FrameLayout.LayoutParams)object).bottomMargin = n8 = a0.a(f10);
        }
    }

    protected final long A0() {
        return this.w;
    }

    protected final void A1(boolean bl) {
        this.j = bl;
    }

    protected abstract ViewGroup B0();

    protected final void B1(boolean bl) {
        this.i = bl;
    }

    protected final void C0(long l8, long l9) {
        int n8;
        int n9 = this.z0();
        this.i = n8 = this.N0(n9, l8);
        n8 = this.c0();
        n8 = this.N0(n8, l9) ? 1 : 0;
        this.j = n8;
    }

    protected final void C1(long l8) {
        this.w = l8;
    }

    protected final void D0(g4.a object, String object2, Function1 function1) {
        this.N = object;
        LifecycleCoroutineScope lifecycleCoroutineScope = null;
        object = object != null && (object = object.getRoot()) != null ? ((View)object).getContext() : null;
        boolean bl = object instanceof AppCompatActivity;
        if ((object = bl ? (AppCompatActivity)object : null) != null) {
            lifecycleCoroutineScope = androidx.lifecycle.v.a((androidx.lifecycle.u)object);
        }
        this.a = lifecycleCoroutineScope;
        this.b = object2;
        this.c = function1;
        this.F0();
        object = BiddingIconAdManager.s;
        object2 = com.transsion.ad.strategy.d.a.a((String)object2);
        ((BiddingIconAdManager$Companion)object).a("VerticalPauseScene", (Map)object2);
    }

    public final void D1(long l8) {
        this.y = l8;
    }

    protected final void E0(String object) {
        Intrinsics.h(object, "scene");
        int n8 = this.T0((String)object, true);
        if (n8 != 0) {
            this.F = 0;
            object = com.transsion.baselib.report.launch.b.a;
            Object object2 = ((com.transsion.baselib.report.launch.b)object).b();
            String string2 = this.A;
            ((MMKV)object2).putInt(string2, 0);
            this.E = 0;
            object2 = ((com.transsion.baselib.report.launch.b)object).b();
            string2 = this.z;
            ((MMKV)object2).putInt(string2, 0);
            this.L = 0;
            object = ((com.transsion.baselib.report.launch.b)object).b();
            object2 = this.B;
            ((MMKV)object).putInt((String)object2, 0);
        } else {
            int n9;
            object = com.transsion.baselib.report.launch.b.a;
            Object object3 = ((com.transsion.baselib.report.launch.b)object).b();
            String string3 = this.A;
            this.F = n9 = ((MMKV)object3).getInt(string3, 0);
            object3 = ((com.transsion.baselib.report.launch.b)object).b();
            string3 = this.z;
            this.E = n9 = ((MMKV)object3).getInt(string3, 0);
            object = ((com.transsion.baselib.report.launch.b)object).b();
            object3 = this.B;
            this.L = n8 = ((MMKV)object).getInt((String)object3, 0);
        }
    }

    protected final void F1(String object) {
        Object object2 = "VideoStartBidScene";
        int n8 = Intrinsics.c(object, object2);
        long l8 = 2000L;
        if (n8 != 0) {
            int n9 = this.E;
            n8 = this.Z();
            if (n9 >= n8) {
                return;
            }
            object = this.e0();
            if (object != null) {
                object2 = new b(this);
                ((View)object).postDelayed((Runnable)object2, l8);
            }
        } else {
            object2 = "VideoInterpolateBidScene";
            int n10 = Intrinsics.c(object, object2);
            if (n10 != 0) {
                n10 = this.F;
                n8 = this.Y();
                if (n10 >= n8) {
                    return;
                }
                object = this.e0();
                if (object != null) {
                    object2 = new c(this);
                    ((View)object).postDelayed((Runnable)object2, l8);
                }
            }
        }
    }

    public void H(boolean bl) {
        Function1 function1 = this.c;
        if (function1 != null) {
            Boolean bl2 = bl;
            function1.invoke(bl2);
        }
        this.q = bl;
    }

    protected final void I(String string2) {
        Object object = "sceneId";
        Intrinsics.h(string2, (String)object);
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        int n8 = this.p;
        if (n8 == 0) {
            n8 = this.T(string2);
        }
        ref$IntRef.element = n8;
        object = this.W();
        if (object != null) {
            int n9 = ref$IntRef.element;
            ((AdCountDownView)object).refreshCountDown(n9);
        }
        this.Q();
        long l8 = (long)ref$IntRef.element * 1000L;
        this.t = object = new BaseVideoAdHelper$b(this, ref$IntRef, string2, l8);
        ((CountDownTimer)object).start();
    }

    protected final boolean K0() {
        return this.o;
    }

    protected final void L(boolean bl, Function0 function0) {
        Object object;
        Object object2;
        Object object3 = null;
        if (!bl && (object2 = (IInterceptReportApi)TheRouter.d(IInterceptReportApi.class, object = new Object[0])) != null) {
            object2.h();
        }
        object3 = new Object[]{};
        object2 = TheRouter.d(IMemberApi.class, object3);
        object3 = object2;
        object3 = (IMemberApi)object2;
        if (object3 != null) {
            object = com.blankj.utilcode.util.a.b();
            MemberSource memberSource = MemberSource.SOURCE_LANDSCAPE_PLAY;
            BaseVideoAdHelper$c baseVideoAdHelper$c = new BaseVideoAdHelper$c(this, function0);
            int n8 = 24;
            IMemberApi$a.c((IMemberApi)object3, (Activity)object, memberSource, baseVideoAdHelper$c, false, null, n8, null);
        }
    }

    protected final boolean L0() {
        return this.m;
    }

    protected final boolean M0() {
        return this.r;
    }

    public final void N(long l8, Function0 function0) {
        long l9;
        long l10;
        long l11;
        long l12;
        Object object = "callback";
        Intrinsics.h(function0, (String)object);
        int n8 = this.Q;
        if (n8 == 0 && (n8 = this.j) != 0 && (n8 = (l12 = (l11 = this.y - l8) - (l10 = 30000L)) == 0L ? 0 : (l12 < 0L ? -1 : 1)) <= 0) {
            n8 = 1;
            this.Q = n8;
            object = BiddingNativeManager.y;
            Object object2 = com.transsion.ad.strategy.d.a;
            String string2 = this.b;
            object2 = ((com.transsion.ad.strategy.d)object2).a(string2);
            string2 = "VideoEndBidScene";
            ((BiddingNativeManager$Companion)object).a(string2, (Map)object2);
        }
        if ((n8 = (l9 = (l11 = this.x) - (l10 = 0L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) == 0) {
            this.x = l8;
            return;
        }
        n8 = this.s;
        if (n8 == 0 && (n8 = (int)(this.q ? 1 : 0)) == 0 && (n8 = (int)(this.S0() ? 1 : 0)) != 0) {
            long l13;
            long l14;
            l11 = this.x;
            long l15 = (l11 = Math.abs(l8 - l11)) - (l10 = 5000L);
            n8 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
            if (n8 > 0) {
                this.x = l8;
                l8 = this.v;
                l11 = System.currentTimeMillis();
                l10 = this.w;
                this.v = l8 += (l11 -= l10);
                this.w = l8 = System.currentTimeMillis();
            }
            if ((l14 = (l13 = (l8 = this.v) - (l11 = (long)(n8 = this.n0()))) == 0L ? 0 : (l13 < 0L ? -1 : 1)) >= 0) {
                this.d = function0;
                this.I1();
            }
        }
    }

    protected final void N1() {
        boolean bl = this.h;
        if (bl) {
            a a9 = new a(this);
            int n8 = 2;
            String string2 = "LandscapePauseSceneNew";
            BaseVideoAdHelper.R1(this, string2, null, a9, n8, null);
        } else {
            l l8 = new l(this);
            int n9 = 2;
            String string3 = "VerticalPauseScene";
            BaseVideoAdHelper.R1(this, string3, null, l8, n9, null);
        }
    }

    protected final void O() {
        String string2 = this.g;
        String string3 = "LandscapePauseSceneNew";
        boolean bl = TextUtils.equals(string2, string3);
        if (bl || (bl = TextUtils.equals(string2 = this.g, string3 = "VerticalPauseScene"))) {
            this.P();
        }
    }

    public final boolean O0() {
        return ox.e.a.b().j() ^ true;
    }

    protected final void P() {
        LifecycleCoroutineScope lifecycleCoroutineScope = this.a;
        if (lifecycleCoroutineScope != null) {
            BaseVideoAdHelper$closeSceneAd$1 baseVideoAdHelper$closeSceneAd$1 = new BaseVideoAdHelper$closeSceneAd$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, baseVideoAdHelper$closeSceneAd$1, n8, null);
        }
    }

    protected final boolean P0() {
        return this.k;
    }

    protected final void Q() {
        CountDownTimer countDownTimer = this.t;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.t = null;
    }

    protected final boolean Q0() {
        return this.s;
    }

    protected final void R() {
        Object object = this.u;
        if (object != null) {
            ((CountDownTimer)object).cancel();
        }
        this.u = null;
        object = this.d0();
        if (object != null) {
            jg.c.g((View)object);
        }
    }

    protected final void R0() {
        boolean bl = this.h;
        if (bl) {
            ImageView imageView = this.y0();
            if (imageView != null) {
                int n8 = R$mipmap.ad_rotate;
                imageView.setImageResource(n8);
            }
        } else {
            ImageView imageView = this.y0();
            if (imageView != null) {
                int n9 = R$mipmap.ad_fullscreen;
                imageView.setImageResource(n9);
            }
        }
    }

    public final void S1(Function0 function0) {
        Object object = "callback";
        Intrinsics.h(function0, (String)object);
        this.d = function0;
        boolean bl = this.i;
        if (bl && (bl = this.O0())) {
            function0 = new i();
            object = new j(this);
            String string2 = "VideoStartBidScene";
            this.Q1(string2, function0, (Function0)object);
        } else {
            this.b1();
        }
    }

    public final boolean T0(String string2, boolean bl) {
        Intrinsics.h(string2, "scene");
        Object object = new StringBuilder();
        ((StringBuilder)object).append("zero_clock_timestamp_");
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        object = com.transsion.baselib.report.launch.b.a;
        MMKV mMKV = ((com.transsion.baselib.report.launch.b)object).b();
        long l8 = 0L;
        long l9 = mMKV.getLong(string2, l8);
        long l10 = System.currentTimeMillis();
        l9 = l10 - l9;
        long l11 = 86400000L;
        long l12 = l9 == l11 ? 0 : (l9 < l11 ? -1 : 1);
        if (l12 >= 0) {
            l12 = 1;
        } else {
            l12 = 0;
            mMKV = null;
        }
        if (bl && l12 != false) {
            l8 = l0.c(l10);
            MMKV mMKV2 = ((com.transsion.baselib.report.launch.b)object).b();
            mMKV2.putLong(string2, l8);
        }
        return (boolean)l12;
    }

    protected final int U() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoEndBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "threshold")) != null ? ((JsonElement)object).getAsInt() : 5;
        return n8 * 60000;
    }

    protected abstract NativeWrapperAdView V();

    protected abstract AdCountDownView W();

    protected final void X0(String string2, Function0 function0, Function0 function02) {
        Context context;
        Intrinsics.h(string2, "sceneId");
        Object object = this.g0();
        if (object != null && (context = ((View)object).getContext()) != null) {
            object = this.f;
            if (object != null) {
                ((AbsAdBidding)object).V();
            }
            this.f = null;
            object = this.a;
            if (object != null) {
                BaseVideoAdHelper$loadLandPauseAd$1 baseVideoAdHelper$loadLandPauseAd$1;
                BaseVideoAdHelper$loadLandPauseAd$1 baseVideoAdHelper$loadLandPauseAd$12 = baseVideoAdHelper$loadLandPauseAd$1;
                baseVideoAdHelper$loadLandPauseAd$1 = new BaseVideoAdHelper$loadLandPauseAd$1(context, this, string2, function0, function02, null);
                int n8 = 3;
                string2 = null;
                baseVideoAdHelper$loadLandPauseAd$1 = null;
                kotlinx.coroutines.i.d((n0)object, null, null, baseVideoAdHelper$loadLandPauseAd$12, n8, null);
            }
        }
    }

    protected final void X1(Function0 function0) {
        Object object = "callback";
        Intrinsics.h(function0, (String)object);
        long l8 = System.currentTimeMillis();
        long l9 = this.l;
        l8 -= l9;
        int n8 = this.U();
        l9 = n8;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            l10 = 1;
        } else {
            l10 = 0;
            object = null;
        }
        boolean bl = this.j;
        if (bl && l10 != false && (l10 = (long)this.O0()) != false) {
            object = new f(this);
            String string2 = "VideoEndBidScene";
            this.Q1(string2, function0, (Function0)object);
        } else {
            this.b1();
        }
    }

    protected final int Y() {
        return ((Number)this.H.getValue()).intValue();
    }

    protected final void Y0(String string2, Function0 function0, Function0 function02) {
        Context context;
        Intrinsics.h(string2, "sceneId");
        Object object = this.f0();
        if (object != null && (context = ((View)object).getContext()) != null) {
            object = this.e;
            if (object != null) {
                ((BiddingNativeManager)object).V();
            }
            this.e = null;
            object = this.a;
            if (object != null) {
                BaseVideoAdHelper$loadNativeAd$1 baseVideoAdHelper$loadNativeAd$1;
                BaseVideoAdHelper$loadNativeAd$1 baseVideoAdHelper$loadNativeAd$12 = baseVideoAdHelper$loadNativeAd$1;
                baseVideoAdHelper$loadNativeAd$1 = new BaseVideoAdHelper$loadNativeAd$1(context, this, string2, function0, function02, null);
                int n8 = 3;
                string2 = null;
                baseVideoAdHelper$loadNativeAd$1 = null;
                kotlinx.coroutines.i.d((n0)object, null, null, baseVideoAdHelper$loadNativeAd$12, n8, null);
            }
        }
    }

    protected final int Z() {
        return ((Number)this.G.getValue()).intValue();
    }

    public final void a1() {
        boolean bl = this.h;
        if (bl) {
            BiddingInterstitialManager$Companion biddingInterstitialManager$Companion = BiddingInterstitialManager.w;
            Object object = com.transsion.ad.strategy.d.a;
            String string2 = this.b;
            object = ((com.transsion.ad.strategy.d)object).a(string2);
            string2 = "LandscapePauseSceneNew";
            biddingInterstitialManager$Companion.a(string2, (Map)object);
        } else {
            VideoFloatingView videoFloatingView = this.O;
            if (videoFloatingView != null) {
                videoFloatingView.hide();
            }
        }
    }

    protected final String b0() {
        return this.g;
    }

    protected final int c0() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoEndBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "interval")) != null ? ((JsonElement)object).getAsInt() : 1440;
        return n8 * 60000;
    }

    protected abstract AdInterceptTimerView d0();

    protected abstract NativeWrapperAdView e0();

    protected final void e1(Function0 function0) {
        this.d = function0;
    }

    protected abstract ViewGroup f0();

    public abstract void f2();

    protected abstract ViewGroup g0();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final void g1(boolean bl) {
        Throwable throwable2;
        block5: {
            Object object;
            try {
                // empty try
            }
            catch (Throwable throwable2) {
                break block5;
            }
            if (bl) {
                this.k1();
                this.v1();
                object = this.V();
                boolean bl2 = true;
                this.E1((ViewGroup)object, bl2);
            } else {
                this.q1();
                this.l1();
                this.j1();
                this.r1();
                this.z1();
                object = this.e0();
                boolean bl3 = false;
                this.E1((ViewGroup)object, false);
                this.d1();
                this.h1();
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    protected final int h0() {
        return ((Number)this.M.getValue()).intValue();
    }

    protected final String i0() {
        return this.b;
    }

    protected final void i1(boolean bl) {
        this.o = bl;
    }

    protected abstract View j0();

    protected final int k0() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoInterpolateBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "enterCountdown")) != null ? ((JsonElement)object).getAsInt() : 10;
        return n8 * 1000;
    }

    protected final int l0() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoInterpolateBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "frequency")) != null ? ((JsonElement)object).getAsInt() : 2;
        return n8;
    }

    protected final int m0() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoInterpolateBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "interval")) != null ? ((JsonElement)object).getAsInt() : 15;
        return n8 * 60000;
    }

    public final int n0() {
        int n8 = this.q0();
        int n9 = this.o0();
        return n8 - n9;
    }

    protected final void n1(int n8) {
        this.n = n8;
    }

    protected final int o0() {
        return ((Number)this.J.getValue()).intValue();
    }

    protected final void o1(BiddingNativeManager biddingNativeManager) {
        this.e = biddingNativeManager;
    }

    protected final int p0() {
        return ((Number)this.K.getValue()).intValue();
    }

    protected final void p1(boolean bl) {
        this.m = bl;
    }

    protected final int q0() {
        return ((Number)this.I.getValue()).intValue();
    }

    protected final int r0() {
        return this.n;
    }

    protected abstract ImageView s0();

    protected final void s1(BiddingInterstitialManager biddingInterstitialManager) {
        this.f = biddingInterstitialManager;
    }

    protected final BiddingNativeManager t0() {
        return this.e;
    }

    protected final void t1(boolean bl) {
        this.r = bl;
    }

    protected final BiddingInterstitialManager u0() {
        return this.f;
    }

    protected final void u1(boolean bl) {
        this.h = bl;
    }

    protected final LifecycleCoroutineScope v0() {
        return this.a;
    }

    protected final long w0() {
        return this.v;
    }

    protected final void w1(boolean bl) {
        this.k = bl;
    }

    protected final int x0() {
        return this.p;
    }

    protected final void x1(long l8) {
        this.v = l8;
    }

    protected abstract ImageView y0();

    protected final void y1(int n8) {
        this.p = n8;
    }
}

