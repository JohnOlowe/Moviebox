package com.transsion.postdetail.ad;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.AttributeSet;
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
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.cloud.hisavana.sdk.common.util.l0;
import com.cloud.tmc.kernel.framework.FrameworkConstants;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.mediation.ad.TAdChoicesView;
import com.hisavana.mediation.ad.TMediaView;
import com.therouter.TheRouter;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baseui.R$mipmap;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.gslb.GslbSdk;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import com.transsion.postdetail.ui.view.AdCountDownView;
import com.transsion.wrapperad.R$id;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ox.e;
import so.f;
import so.q0;

/* compiled from: source */
public abstract class BaseVideoAdHelper {
    public static final a R = new a((DefaultConstructorMarker) null);
    private final String A = "bubble_tip_interpolate";
    private final String B = "floating_show_time";
    private BubbleTextView C;
    private AnimatorSet D;
    private int E;
    private int F;
    private final Lazy G = LazyKt.b(new q(this));
    private final Lazy H = LazyKt.b(new r(this));
    private final Lazy I = LazyKt.b(new s(this));
    private final Lazy J = LazyKt.b(new t(this));
    private final Lazy K = LazyKt.b(new u(this));
    private int L;
    private final Lazy M = LazyKt.b(new v());
    private g4.a N;
    private VideoFloatingView O;
    /* access modifiers changed from: private */
    public String P = "";
    private boolean Q;

    /* renamed from: a  reason: collision with root package name */
    private LifecycleCoroutineScope f57483a;

    /* renamed from: b  reason: collision with root package name */
    private String f57484b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f57485c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f57486d;

    /* renamed from: e  reason: collision with root package name */
    private BiddingNativeManager f57487e;

    /* renamed from: f  reason: collision with root package name */
    private BiddingInterstitialManager f57488f;

    /* renamed from: g  reason: collision with root package name */
    private String f57489g = "";

    /* renamed from: h  reason: collision with root package name */
    private boolean f57490h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f57491i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f57492j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f57493k;

    /* renamed from: l  reason: collision with root package name */
    private long f57494l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f57495m;

    /* renamed from: n  reason: collision with root package name */
    private int f57496n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f57497o;

    /* renamed from: p  reason: collision with root package name */
    private int f57498p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f57499q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f57500r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f57501s;

    /* renamed from: t  reason: collision with root package name */
    private CountDownTimer f57502t;

    /* renamed from: u  reason: collision with root package name */
    private CountDownTimer f57503u;

    /* renamed from: v  reason: collision with root package name */
    private long f57504v;

    /* renamed from: w  reason: collision with root package name */
    private long f57505w;

    /* renamed from: x  reason: collision with root package name */
    private long f57506x;

    /* renamed from: y  reason: collision with root package name */
    private long f57507y;

    /* renamed from: z  reason: collision with root package name */
    private final String f57508z = "bubble_tip_video_start";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseVideoAdHelper f57509a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f57510b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f57511c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(BaseVideoAdHelper baseVideoAdHelper, Ref.IntRef intRef, String str, long j11) {
            super(j11, 1000);
            this.f57509a = baseVideoAdHelper;
            this.f57510b = intRef;
            this.f57511c = str;
        }

        public void onFinish() {
            if (Intrinsics.c(this.f57511c, "VideoStartBidScene")) {
                this.f57509a.f2();
            }
            this.f57509a.y1(0);
            this.f57509a.P();
            this.f57509a.Q();
            this.f57509a.Z1(this.f57511c);
        }

        public void onTick(long j11) {
            BaseVideoAdHelper baseVideoAdHelper = this.f57509a;
            Ref.IntRef intRef = this.f57510b;
            int i11 = intRef.element;
            intRef.element = i11 - 1;
            baseVideoAdHelper.y1(i11);
            AdCountDownView W = this.f57509a.W();
            if (W != null) {
                W.refreshCountDown(this.f57509a.x0());
            }
        }
    }

    /* compiled from: source */
    public static final class d extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseVideoAdHelper f57514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f57515b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(long j11, BaseVideoAdHelper baseVideoAdHelper, Ref.LongRef longRef) {
            super(j11, 1000);
            this.f57514a = baseVideoAdHelper;
            this.f57515b = longRef;
        }

        public void onFinish() {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
            this.f57514a.R();
            if (!this.f57514a.Q0()) {
                this.f57514a.n1(this.f57514a.r0() + 1);
                BaseVideoAdHelper baseVideoAdHelper = this.f57514a;
                BiddingNativeManager t02 = baseVideoAdHelper.t0();
                if (t02 != null) {
                    biddingIntermediateMaterialBean = t02.n0();
                } else {
                    biddingIntermediateMaterialBean = null;
                }
                baseVideoAdHelper.M1("VideoInterpolateBidScene", biddingIntermediateMaterialBean);
                this.f57514a.F1("VideoInterpolateBidScene");
            }
        }

        public void onTick(long j11) {
            f bind;
            TextView textView;
            AdInterceptTimerView d02 = this.f57514a.d0();
            if (d02 != null && (bind = d02.getBind()) != null && (textView = bind.f63349d) != null) {
                BaseVideoAdHelper baseVideoAdHelper = this.f57514a;
                Ref.LongRef longRef = this.f57515b;
                long j12 = longRef.element;
                longRef.element = -1 + j12;
                textView.setText(baseVideoAdHelper.a0(j12));
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void E1(android.view.ViewGroup r3, boolean r4) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x000c
            java.lang.String r1 = "adVolumeImage"
            android.view.View r3 = r3.findViewWithTag(r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            goto L_0x000d
        L_0x000c:
            r3 = r0
        L_0x000d:
            if (r3 == 0) goto L_0x0066
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r1 = r3 instanceof android.widget.FrameLayout.LayoutParams
            if (r1 == 0) goto L_0x001a
            r0 = r3
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
        L_0x001a:
            if (r0 == 0) goto L_0x0066
            r3 = 8388691(0x800053, float:1.175506E-38)
            r0.gravity = r3
            if (r4 == 0) goto L_0x0038
            r3 = 1090519040(0x41000000, float:8.0)
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r0.leftMargin = r3
            r0.bottomMargin = r3
            r3 = 1101004800(0x41a00000, float:20.0)
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r0.width = r3
            r0.height = r3
            goto L_0x0066
        L_0x0038:
            boolean r3 = r2.f57490h
            r4 = 1098907648(0x41800000, float:16.0)
            if (r3 == 0) goto L_0x0040
            r3 = r4
            goto L_0x0042
        L_0x0040:
            r3 = 1094713344(0x41400000, float:12.0)
        L_0x0042:
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r0.leftMargin = r3
            boolean r3 = r2.f57490h
            if (r3 == 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r4 = 1092616192(0x41200000, float:10.0)
        L_0x004f:
            int r3 = com.blankj.utilcode.util.a0.a(r4)
            r0.bottomMargin = r3
            boolean r3 = r2.f57490h
            if (r3 == 0) goto L_0x005c
            r3 = 1110441984(0x42300000, float:44.0)
            goto L_0x005e
        L_0x005c:
            r3 = 1105199104(0x41e00000, float:28.0)
        L_0x005e:
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r0.width = r3
            r0.height = r3
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ad.BaseVideoAdHelper.E1(android.view.ViewGroup, boolean):void");
    }

    private final void F0() {
        AdCountDownView W = W();
        if (W != null) {
            W.setOnClickListener(new d(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(BaseVideoAdHelper baseVideoAdHelper, View view) {
        M(baseVideoAdHelper, false, (Function0) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void G1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.b2();
        baseVideoAdHelper.E++;
        com.transsion.baselib.report.launch.b.f1681a.b().putInt(baseVideoAdHelper.f57508z, baseVideoAdHelper.E);
    }

    /* access modifiers changed from: private */
    public static final int H0(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.k0();
    }

    /* access modifiers changed from: private */
    public static final void H1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.b2();
        baseVideoAdHelper.F++;
        com.transsion.baselib.report.launch.b.f1681a.b().putInt(baseVideoAdHelper.A, baseVideoAdHelper.F);
    }

    /* access modifiers changed from: private */
    public static final int I0(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.l0();
    }

    private final void I1() {
        if (!this.f57497o && !this.f57501s && O0()) {
            this.f57497o = true;
            U0(new g(this), new h(this));
        }
    }

    /* access modifiers changed from: private */
    public static final int J(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.X("VideoInterpolateBidScene");
    }

    /* access modifiers changed from: private */
    public static final int J0(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.m0();
    }

    /* access modifiers changed from: private */
    public static final Unit J1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.c2();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final int K(BaseVideoAdHelper baseVideoAdHelper) {
        return baseVideoAdHelper.X("VideoStartBidScene");
    }

    /* access modifiers changed from: private */
    public static final Unit K1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.f57497o = false;
        baseVideoAdHelper.f57504v = 0;
        baseVideoAdHelper.f57505w = System.currentTimeMillis();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void L1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Context context;
        BiddingInterstitialManager biddingInterstitialManager;
        if (this.f57490h && !this.f57499q) {
            H(true);
            this.f57493k = true;
            this.f57500r = true;
            ViewGroup f02 = f0();
            if (!(f02 == null || (context = f02.getContext()) == null || (biddingInterstitialManager = this.f57488f) == null)) {
                AbsAdBidding.R0(biddingInterstitialManager, (AppCompatActivity) context, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
            R();
        }
    }

    public static /* synthetic */ void M(BaseVideoAdHelper baseVideoAdHelper, boolean z10, Function0 function0, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                function0 = null;
            }
            baseVideoAdHelper.L(z10, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkMember");
    }

    /* access modifiers changed from: private */
    public final void M1(String str, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Context context;
        String str2;
        this.P = str;
        H(true);
        this.f57495m = true;
        this.f57494l = System.currentTimeMillis();
        ViewGroup f02 = f0();
        if (!(f02 == null || (context = f02.getContext()) == null)) {
            cy.b bVar = cy.b.f72870a;
            BiddingNativeManager biddingNativeManager = this.f57487e;
            if (biddingNativeManager != null) {
                str2 = biddingNativeManager.getSceneId();
            } else {
                str2 = null;
            }
            r a11 = bVar.a(context, str2);
            NativeWrapperAdView e02 = e0();
            if (e02 != null) {
                e02.bindNativeView(this.f57487e, a11, biddingIntermediateMaterialBean);
            }
        }
        g1(false);
        ViewGroup f03 = f0();
        if (f03 != null) {
            f03.setVisibility(0);
        }
        I(str);
        R0();
    }

    private final boolean N0(int i11, long j11) {
        if (Math.abs(System.currentTimeMillis() - j11) > ((long) i11)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit O1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.H(false);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.H(false);
        return Unit.f74408a;
    }

    private final void Q1(String str, Function0 function0, Function0 function02) {
        LifecycleCoroutineScope lifecycleCoroutineScope = this.f57483a;
        if (lifecycleCoroutineScope != null) {
            t1 unused = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$showSceneAd$1(str, this, function0, function02, (Continuation<? super BaseVideoAdHelper$showSceneAd$1>) null), 3, (Object) null);
        }
    }

    static /* synthetic */ void R1(BaseVideoAdHelper baseVideoAdHelper, String str, Function0 function0, Function0 function02, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                function0 = null;
            }
            if ((i11 & 4) != 0) {
                function02 = null;
            }
            baseVideoAdHelper.Q1(str, function0, function02);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSceneAd");
    }

    /* access modifiers changed from: private */
    public static final int S() {
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoFloatingNativeScene");
        if (b11 == null || (jsonElement = b11.get("showMax")) == null) {
            return 10;
        }
        return jsonElement.getAsInt();
    }

    private final boolean S0() {
        if (this.f57496n < p0()) {
            return true;
        }
        return false;
    }

    private final int T(String str) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        int hashCode = str.hashCode();
        if (hashCode != -172473003) {
            if (hashCode != -73588874) {
                if (hashCode == 2049503279 && str.equals("VideoEndBidScene")) {
                    JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoEndBidScene");
                    if (b11 == null || (jsonElement3 = b11.get("videoEndAdCountdownTime")) == null) {
                        return 10;
                    }
                    return jsonElement3.getAsInt();
                }
            } else if (str.equals("VideoStartBidScene")) {
                JsonObject b12 = com.transsion.ad.scene.d.f51562a.b("VideoStartBidScene");
                if (b12 == null || (jsonElement2 = b12.get("videoStartAdCountdownTime")) == null) {
                    return 10;
                }
                return jsonElement2.getAsInt();
            }
        } else if (str.equals("VideoInterpolateBidScene")) {
            JsonObject b13 = com.transsion.ad.scene.d.f51562a.b("VideoInterpolateBidScene");
            if (b13 == null || (jsonElement = b13.get("videoInterpolateAdCountdownTime")) == null) {
                return 10;
            }
            return jsonElement.getAsInt();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public static final Unit T1() {
        return Unit.f74408a;
    }

    private final void U0(Function0 function0, Function0 function02) {
        Q1("VideoInterpolateBidScene", new m(function0), new n(this, function02));
    }

    /* access modifiers changed from: private */
    public static final Unit U1(BaseVideoAdHelper baseVideoAdHelper) {
        Function1 function1 = baseVideoAdHelper.f57485c;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        baseVideoAdHelper.b1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V0(Function0 function0) {
        function0.invoke();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void V1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Context context;
        String str;
        if (!this.f57490h) {
            H(true);
            this.f57493k = true;
            NativeWrapperAdView e02 = e0();
            if (!(e02 == null || (context = e02.getContext()) == null)) {
                cy.b bVar = cy.b.f72870a;
                BiddingNativeManager biddingNativeManager = this.f57487e;
                if (biddingNativeManager != null) {
                    str = biddingNativeManager.getSceneId();
                } else {
                    str = null;
                }
                r a11 = bVar.a(context, str);
                NativeWrapperAdView V = V();
                if (V != null) {
                    V.bindNativeView(this.f57487e, a11, biddingIntermediateMaterialBean);
                }
            }
            g1(true);
            ViewGroup g02 = g0();
            if (g02 != null) {
                g02.setVisibility(0);
            }
            ImageView s02 = s0();
            if (s02 != null) {
                s02.setOnClickListener(new e(this));
            }
            R();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit W0(BaseVideoAdHelper baseVideoAdHelper, Function0 function0) {
        baseVideoAdHelper.H(false);
        function0.invoke();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void W1(BaseVideoAdHelper baseVideoAdHelper, View view) {
        baseVideoAdHelper.O();
    }

    private final int X(String str) {
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b(str);
        if (b11 == null || (jsonElement = b11.get("bubbleFrequency")) == null) {
            return 3;
        }
        return jsonElement.getAsInt();
    }

    /* access modifiers changed from: private */
    public static final Unit Y1(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.H(false);
        baseVideoAdHelper.b1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void Z0(String str, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f57489g = str;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.f57483a;
        if (lifecycleCoroutineScope != null) {
            t1 unused = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$onAdLoad$1(str, this, biddingIntermediateMaterialBean, (Continuation<? super BaseVideoAdHelper$onAdLoad$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void Z1(String str) {
        Object obj;
        ConstraintLayout constraintLayout;
        if (str != null && this.f57490h) {
            if ((Intrinsics.c(str, "VideoStartBidScene") || Intrinsics.c(str, "VideoInterpolateBidScene")) && this.L < h0()) {
                try {
                    Result.Companion companion = Result.Companion;
                    g4.a aVar = this.N;
                    Unit unit = null;
                    if (aVar != null) {
                        View root = aVar.getRoot();
                        if (root instanceof ConstraintLayout) {
                            constraintLayout = (ConstraintLayout) root;
                        } else {
                            constraintLayout = null;
                        }
                        if (constraintLayout != null) {
                            Context context = GslbSdk.context;
                            Intrinsics.g(context, "context");
                            VideoFloatingView videoFloatingView = new VideoFloatingView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
                            this.O = videoFloatingView;
                            videoFloatingView.show(this.f57483a, constraintLayout, new p(this));
                            unit = Unit.f74408a;
                        } else {
                            return;
                        }
                    }
                    obj = Result.m1constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Result.m0boximpl(obj);
            }
        }
    }

    /* access modifiers changed from: private */
    public final String a0(long j11) {
        return j11 + "s";
    }

    /* access modifiers changed from: private */
    public static final Unit a2(BaseVideoAdHelper baseVideoAdHelper) {
        baseVideoAdHelper.L++;
        com.transsion.baselib.report.launch.b.f1681a.b().putInt(baseVideoAdHelper.B, baseVideoAdHelper.L);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void b1() {
        Function0 function0 = this.f57486d;
        if (function0 != null) {
            function0.invoke();
        }
        this.f57486d = null;
    }

    private final void b2() {
        BubbleTextView bubbleTextView;
        NativeWrapperAdView e02 = e0();
        if (e02 != null) {
            bubbleTextView = (BubbleTextView) e02.findViewById(R$id.bubble_tip);
        } else {
            bubbleTextView = null;
        }
        this.C = bubbleTextView;
        if (bubbleTextView != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bubbleTextView, "translationY", new float[]{-35.0f, 15.0f, -35.0f});
            ofFloat.setDuration(900);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(ofFloat);
            animatorSet.start();
            jg.c.k(bubbleTextView);
            this.D = animatorSet;
        }
    }

    /* access modifiers changed from: private */
    public final void c1() {
        this.f57504v = 0;
        this.f57505w = System.currentTimeMillis();
    }

    private final void c2() {
        f bind;
        TextView textView;
        f bind2;
        TextView textView2;
        if (this.f57501s) {
            this.f57497o = false;
            return;
        }
        R();
        long o02 = (long) o0();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = o02 / ((long) 1000);
        AdInterceptTimerView d02 = d0();
        if (d02 != null) {
            jg.c.k(d02);
        }
        AdInterceptTimerView d03 = d0();
        if (!(d03 == null || (bind2 = d03.getBind()) == null || (textView2 = bind2.f63349d) == null)) {
            textView2.setText(a0(longRef.element));
        }
        AdInterceptTimerView d04 = d0();
        if (!(d04 == null || (bind = d04.getBind()) == null || (textView = bind.f63351f) == null)) {
            textView.setOnClickListener(new k(this));
        }
        d dVar = new d(o02, this, longRef);
        this.f57503u = dVar;
        dVar.start();
    }

    private final void d1() {
        CardView cardView;
        ConstraintLayout.b bVar;
        TAdChoicesView tAdChoicesView;
        View view;
        float f11;
        float f12;
        NativeWrapperAdView e02 = e0();
        ImageView imageView = null;
        if (e02 != null) {
            cardView = (CardView) e02.findViewById(R$id.adChoicesViewCard);
        } else {
            cardView = null;
        }
        if (cardView != null) {
            ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                if (this.f57490h) {
                    f12 = 16.0f;
                } else {
                    f12 = 12.0f;
                }
                int a11 = a0.a(f12);
                bVar.leftMargin = a11;
                bVar.topMargin = a11;
            }
            View childAt = cardView.getChildAt(0);
            if (childAt instanceof TAdChoicesView) {
                tAdChoicesView = (TAdChoicesView) childAt;
            } else {
                tAdChoicesView = null;
            }
            if (tAdChoicesView != null) {
                view = tAdChoicesView.getChildAt(0);
            } else {
                view = null;
            }
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (this.f57490h) {
                    f11 = 26.0f;
                } else {
                    f11 = 22.0f;
                }
                int a12 = a0.a(f11);
                layoutParams2.width = a12;
                layoutParams2.height = a12;
                if (view instanceof ImageView) {
                    imageView = (ImageView) view;
                }
                if (imageView != null) {
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
                f1();
                return;
            }
            f1();
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(BaseVideoAdHelper baseVideoAdHelper, View view) {
        M(baseVideoAdHelper, false, (Function0) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void e2() {
        AnimatorSet animatorSet = this.D;
        if (animatorSet != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        BubbleTextView bubbleTextView = this.C;
        if (bubbleTextView != null) {
            jg.c.g(bubbleTextView);
        }
        this.D = null;
    }

    private final void f1() {
        FrameLayout.LayoutParams layoutParams;
        ImageView imageView;
        float f11;
        TextView textView;
        TextView textView2;
        float f12;
        float f13;
        AdCountDownView W = W();
        if (W != null) {
            ViewGroup.LayoutParams layoutParams2 = W.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            float f14 = 12.0f;
            if (layoutParams != null) {
                if (this.f57490h) {
                    f13 = 16.0f;
                } else {
                    f13 = 12.0f;
                }
                int a11 = a0.a(f13);
                layoutParams.topMargin = a11;
                layoutParams.rightMargin = a11;
            }
            if (this.f57490h) {
                f14 = 14.0f;
            }
            q0 bind = W.getBind();
            if (!(bind == null || (textView2 = bind.f63525d) == null)) {
                ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                if (this.f57490h) {
                    f12 = 28.0f;
                } else {
                    f12 = 24.0f;
                }
                layoutParams3.height = a0.a(f12);
                textView2.setTextSize(f14);
            }
            q0 bind2 = W.getBind();
            if (!(bind2 == null || (textView = bind2.f63526e) == null)) {
                textView.setTextSize(f14);
            }
            q0 bind3 = W.getBind();
            if (bind3 != null && (imageView = bind3.f63523b) != null) {
                ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                if (this.f57490h) {
                    f11 = 18.0f;
                } else {
                    f11 = 15.0f;
                }
                int a12 = a0.a(f11);
                layoutParams4.width = a12;
                layoutParams4.height = a12;
            }
        }
    }

    /* access modifiers changed from: private */
    public final BaseVideoAdHelper$wrapperAdListener$1 g2(String str, Function0 function0, Function0 function02) {
        return new BaseVideoAdHelper$wrapperAdListener$1(this, function0, str, function02);
    }

    private final void h1() {
        BubbleTextView bubbleTextView;
        float f11;
        float f12;
        NativeWrapperAdView e02 = e0();
        if (e02 != null) {
            bubbleTextView = (BubbleTextView) e02.findViewById(R$id.bubble_tip);
        } else {
            bubbleTextView = null;
        }
        this.C = bubbleTextView;
        if (bubbleTextView != null) {
            if (this.f57490h) {
                f11 = 16.0f;
            } else {
                f11 = 12.0f;
            }
            bubbleTextView.setTextSize(f11);
            if (this.f57490h) {
                f12 = 110.0f;
            } else {
                f12 = 90.0f;
            }
            bubbleTextView.setArrowPosition((float) a0.a(f12));
        }
    }

    private final void j1() {
        ConstraintLayout.b bVar;
        float f11;
        float f12;
        AdInterceptTimerView d02 = d0();
        if (d02 != null) {
            ViewGroup.LayoutParams layoutParams = d02.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                if (this.f57490h) {
                    f12 = 16.0f;
                } else {
                    f12 = 12.0f;
                }
                bVar.topMargin = a0.a(f12);
            }
            int childCount = d02.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = d02.getChildAt(i11);
                if (childAt instanceof AppCompatTextView) {
                    AppCompatTextView appCompatTextView = (AppCompatTextView) childAt;
                    if (this.f57490h) {
                        f11 = 14.0f;
                    } else {
                        f11 = 12.0f;
                    }
                    appCompatTextView.setTextSize(f11);
                }
            }
        }
    }

    private final void k1() {
        ConstraintLayout.b bVar;
        View j02 = j0();
        if (j02 != null) {
            ViewGroup.LayoutParams layoutParams = j02.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                int i11 = -1;
                bVar.width = -1;
                if (!this.f57490h) {
                    ViewGroup B0 = B0();
                    if (B0 != null) {
                        i11 = B0.getHeight();
                    } else {
                        i11 = (int) ((((double) bVar.width) * 9.0d) / ((double) 16));
                    }
                }
                bVar.height = i11;
            }
        }
    }

    private final void l1() {
        TMediaView tMediaView;
        BiddingNativeManager biddingNativeManager = this.f57487e;
        if (biddingNativeManager == null || biddingNativeManager.U0()) {
            NativeWrapperAdView e02 = e0();
            if (e02 != null) {
                tMediaView = (TMediaView) e02.findViewById(R$id.native_ad_media);
            } else {
                tMediaView = null;
            }
            if (tMediaView != null) {
                tMediaView.post(new o(tMediaView, this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void m1(TMediaView tMediaView, BaseVideoAdHelper baseVideoAdHelper) {
        ConstraintLayout.b bVar;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = tMediaView.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.b) {
            bVar = (ConstraintLayout.b) layoutParams2;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            if (baseVideoAdHelper.f57490h) {
                bVar.height = -1;
                bVar.I = null;
            } else {
                bVar.height = 0;
                bVar.I = "H,16:9";
            }
        }
        View mediaView = tMediaView.getMediaView();
        if (mediaView != null) {
            mediaView.getLayoutParams().height = -1;
            mediaView.requestLayout();
            if (mediaView instanceof ViewGroup) {
                View childAt = ((ViewGroup) mediaView).getChildAt(0);
                if (!(childAt == null || (layoutParams = childAt.getLayoutParams()) == null)) {
                    layoutParams.height = -1;
                }
                if (childAt != null) {
                    childAt.requestLayout();
                }
            }
        }
    }

    private final void q1() {
        ViewGroup f02 = f0();
        if (f02 != null) {
            ViewGroup.LayoutParams layoutParams = f02.getLayoutParams();
            int i11 = -1;
            layoutParams.width = -1;
            if (!this.f57490h) {
                ViewGroup B0 = B0();
                if (B0 != null) {
                    i11 = B0.getHeight();
                } else {
                    i11 = (int) ((((double) layoutParams.width) * 9.0d) / ((double) 16));
                }
            }
            layoutParams.height = i11;
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void r1() {
        /*
            r4 = this;
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r4.e0()
            r1 = 0
            if (r0 == 0) goto L_0x0010
            int r2 = com.transsion.wrapperad.R$id.native_ad_action
            android.view.View r0 = r0.findViewById(r2)
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            if (r0 == 0) goto L_0x0069
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            boolean r3 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r3 == 0) goto L_0x001e
            r1 = r2
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
        L_0x001e:
            r2 = 1098907648(0x41800000, float:16.0)
            if (r1 == 0) goto L_0x004e
            boolean r3 = r4.f57490h
            if (r3 == 0) goto L_0x0029
            r3 = 1110441984(0x42300000, float:44.0)
            goto L_0x002b
        L_0x0029:
            r3 = 1105199104(0x41e00000, float:28.0)
        L_0x002b:
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r1.height = r3
            boolean r3 = r4.f57490h
            if (r3 == 0) goto L_0x0038
            r3 = 1116864512(0x42920000, float:73.0)
            goto L_0x003a
        L_0x0038:
            r3 = 1112539136(0x42500000, float:52.0)
        L_0x003a:
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r1.rightMargin = r3
            boolean r3 = r4.f57490h
            if (r3 == 0) goto L_0x0046
            r3 = r2
            goto L_0x0048
        L_0x0046:
            r3 = 1092616192(0x41200000, float:10.0)
        L_0x0048:
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r1.bottomMargin = r3
        L_0x004e:
            boolean r1 = r4.f57490h
            if (r1 == 0) goto L_0x0054
            r1 = r2
            goto L_0x0056
        L_0x0054:
            r1 = 1094713344(0x41400000, float:12.0)
        L_0x0056:
            r0.setTextSize(r1)
            boolean r1 = r4.f57490h
            if (r1 == 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r2 = 1086324736(0x40c00000, float:6.0)
        L_0x0060:
            int r1 = com.blankj.utilcode.util.a0.a(r2)
            r2 = 3
            r3 = 4
            r0.setPadding(r1, r2, r1, r3)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ad.BaseVideoAdHelper.r1():void");
    }

    private final void v1() {
        ConstraintLayout.b bVar;
        float f11;
        float f12;
        float f13;
        float f14;
        ViewGroup g02 = g0();
        if (g02 != null) {
            ViewGroup.LayoutParams layoutParams = g02.getLayoutParams();
            if (layoutParams != null) {
                if (this.f57490h) {
                    f13 = 426.0f;
                } else {
                    f13 = 219.0f;
                }
                layoutParams.width = a0.a(f13);
                if (this.f57490h) {
                    f14 = 240.0f;
                } else {
                    f14 = 123.0f;
                }
                layoutParams.height = a0.a(f14);
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) g02.findViewById(R$id.native_ad_action);
            if (appCompatTextView != null) {
                ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
                if (layoutParams2 instanceof ConstraintLayout.b) {
                    bVar = (ConstraintLayout.b) layoutParams2;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    if (this.f57490h) {
                        f12 = 32.0f;
                    } else {
                        f12 = 20.0f;
                    }
                    bVar.height = a0.a(f12);
                    int a11 = a0.a(8.0f);
                    bVar.rightMargin = a11;
                    bVar.bottomMargin = a11;
                }
                if (this.f57490h) {
                    f11 = 14.0f;
                } else {
                    f11 = 12.0f;
                }
                appCompatTextView.setTextSize(f11);
            }
        }
    }

    private final int z0() {
        int i11;
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoStartBidScene");
        if (b11 == null || (jsonElement = b11.get("interval")) == null) {
            i11 = 1440;
        } else {
            i11 = jsonElement.getAsInt();
        }
        return i11 * 60000;
    }

    private final void z1() {
        FrameLayout.LayoutParams layoutParams;
        float f11;
        float f12;
        ImageView y02 = y0();
        if (y02 != null) {
            ViewGroup.LayoutParams layoutParams2 = y02.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (this.f57490h) {
                    f11 = 44.0f;
                } else {
                    f11 = 28.0f;
                }
                int a11 = a0.a(f11);
                layoutParams.width = a11;
                layoutParams.height = a11;
                float f13 = 16.0f;
                if (this.f57490h) {
                    f12 = 16.0f;
                } else {
                    f12 = 12.0f;
                }
                layoutParams.rightMargin = a0.a(f12);
                if (!this.f57490h) {
                    f13 = 10.0f;
                }
                layoutParams.bottomMargin = a0.a(f13);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final long A0() {
        return this.f57505w;
    }

    /* access modifiers changed from: protected */
    public final void A1(boolean z10) {
        this.f57492j = z10;
    }

    /* access modifiers changed from: protected */
    public abstract ViewGroup B0();

    /* access modifiers changed from: protected */
    public final void B1(boolean z10) {
        this.f57491i = z10;
    }

    /* access modifiers changed from: protected */
    public final void C0(long j11, long j12) {
        this.f57491i = N0(z0(), j11);
        this.f57492j = N0(c0(), j12);
    }

    /* access modifiers changed from: protected */
    public final void C1(long j11) {
        this.f57505w = j11;
    }

    /* access modifiers changed from: protected */
    public final void D0(g4.a aVar, String str, Function1 function1) {
        Context context;
        AppCompatActivity appCompatActivity;
        View root;
        this.N = aVar;
        LifecycleCoroutineScope lifecycleCoroutineScope = null;
        if (aVar == null || (root = aVar.getRoot()) == null) {
            context = null;
        } else {
            context = root.getContext();
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            lifecycleCoroutineScope = v.a(appCompatActivity);
        }
        this.f57483a = lifecycleCoroutineScope;
        this.f57484b = str;
        this.f57485c = function1;
        F0();
        BiddingIconAdManager.f51295s.a("VerticalPauseScene", com.transsion.ad.strategy.d.f51589a.a(str));
    }

    public final void D1(long j11) {
        this.f57507y = j11;
    }

    /* access modifiers changed from: protected */
    public final void E0(String str) {
        Intrinsics.h(str, FrameworkConstants.GLOBAL_DATA_KEY_SCENE);
        if (T0(str, true)) {
            this.F = 0;
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            bVar.b().putInt(this.A, 0);
            this.E = 0;
            bVar.b().putInt(this.f57508z, 0);
            this.L = 0;
            bVar.b().putInt(this.B, 0);
            return;
        }
        com.transsion.baselib.report.launch.b bVar2 = com.transsion.baselib.report.launch.b.f1681a;
        this.F = bVar2.b().getInt(this.A, 0);
        this.E = bVar2.b().getInt(this.f57508z, 0);
        this.L = bVar2.b().getInt(this.B, 0);
    }

    /* access modifiers changed from: protected */
    public final void F1(String str) {
        NativeWrapperAdView e02;
        NativeWrapperAdView e03;
        if (Intrinsics.c(str, "VideoStartBidScene")) {
            if (this.E < Z() && (e03 = e0()) != null) {
                e03.postDelayed(new b(this), 2000);
            }
        } else if (Intrinsics.c(str, "VideoInterpolateBidScene") && this.F < Y() && (e02 = e0()) != null) {
            e02.postDelayed(new c(this), 2000);
        }
    }

    public void H(boolean z10) {
        Function1 function1 = this.f57485c;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
        this.f57499q = z10;
    }

    /* access modifiers changed from: protected */
    public final void I(String str) {
        Intrinsics.h(str, "sceneId");
        Ref.IntRef intRef = new Ref.IntRef();
        int i11 = this.f57498p;
        if (i11 == 0) {
            i11 = T(str);
        }
        intRef.element = i11;
        AdCountDownView W = W();
        if (W != null) {
            W.refreshCountDown(intRef.element);
        }
        Q();
        b bVar = new b(this, intRef, str, ((long) intRef.element) * 1000);
        this.f57502t = bVar;
        bVar.start();
    }

    /* access modifiers changed from: protected */
    public final boolean K0() {
        return this.f57497o;
    }

    /* access modifiers changed from: protected */
    public final void L(boolean z10, Function0 function0) {
        IInterceptReportApi iInterceptReportApi;
        if (!z10 && (iInterceptReportApi = (IInterceptReportApi) TheRouter.d(IInterceptReportApi.class, new Object[0])) != null) {
            iInterceptReportApi.h();
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.c(iMemberApi, com.blankj.utilcode.util.a.b(), MemberSource.SOURCE_LANDSCAPE_PLAY, new c(this, function0), false, (String) null, 24, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public final boolean L0() {
        return this.f57495m;
    }

    /* access modifiers changed from: protected */
    public final boolean M0() {
        return this.f57500r;
    }

    public final void N(long j11, Function0 function0) {
        Intrinsics.h(function0, "callback");
        if (!this.Q && this.f57492j && this.f57507y - j11 <= 30000) {
            this.Q = true;
            BiddingNativeManager.f51374y.a("VideoEndBidScene", com.transsion.ad.strategy.d.f51589a.a(this.f57484b));
        }
        if (this.f57506x == 0) {
            this.f57506x = j11;
        } else if (!this.f57501s && !this.f57499q && S0()) {
            if (Math.abs(j11 - this.f57506x) > 5000) {
                this.f57506x = j11;
                this.f57504v += System.currentTimeMillis() - this.f57505w;
                this.f57505w = System.currentTimeMillis();
            }
            if (this.f57504v >= ((long) n0())) {
                this.f57486d = function0;
                I1();
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void N1() {
        if (this.f57490h) {
            R1(this, "LandscapePauseSceneNew", (Function0) null, new a(this), 2, (Object) null);
            return;
        }
        R1(this, "VerticalPauseScene", (Function0) null, new l(this), 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void O() {
        if (TextUtils.equals(this.f57489g, "LandscapePauseSceneNew") || TextUtils.equals(this.f57489g, "VerticalPauseScene")) {
            P();
        }
    }

    public final boolean O0() {
        return !e.f76209a.b().j();
    }

    /* access modifiers changed from: protected */
    public final void P() {
        LifecycleCoroutineScope lifecycleCoroutineScope = this.f57483a;
        if (lifecycleCoroutineScope != null) {
            t1 unused = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$closeSceneAd$1(this, (Continuation<? super BaseVideoAdHelper$closeSceneAd$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public final boolean P0() {
        return this.f57493k;
    }

    /* access modifiers changed from: protected */
    public final void Q() {
        CountDownTimer countDownTimer = this.f57502t;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f57502t = null;
    }

    /* access modifiers changed from: protected */
    public final boolean Q0() {
        return this.f57501s;
    }

    /* access modifiers changed from: protected */
    public final void R() {
        CountDownTimer countDownTimer = this.f57503u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f57503u = null;
        AdInterceptTimerView d02 = d0();
        if (d02 != null) {
            jg.c.g(d02);
        }
    }

    /* access modifiers changed from: protected */
    public final void R0() {
        if (this.f57490h) {
            ImageView y02 = y0();
            if (y02 != null) {
                y02.setImageResource(R$mipmap.ad_rotate);
                return;
            }
            return;
        }
        ImageView y03 = y0();
        if (y03 != null) {
            y03.setImageResource(R$mipmap.ad_fullscreen);
        }
    }

    public final void S1(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f57486d = function0;
        if (!this.f57491i || !O0()) {
            b1();
        } else {
            Q1("VideoStartBidScene", new i(), new j(this));
        }
    }

    public final boolean T0(String str, boolean z10) {
        boolean z11;
        Intrinsics.h(str, FrameworkConstants.GLOBAL_DATA_KEY_SCENE);
        String str2 = "zero_clock_timestamp_" + str;
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        long j11 = bVar.b().getLong(str2, 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - j11 >= 86400000) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && z11) {
            bVar.b().putLong(str2, l0.c(currentTimeMillis));
        }
        return z11;
    }

    /* access modifiers changed from: protected */
    public final int U() {
        int i11;
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoEndBidScene");
        if (b11 == null || (jsonElement = b11.get("threshold")) == null) {
            i11 = 5;
        } else {
            i11 = jsonElement.getAsInt();
        }
        return i11 * 60000;
    }

    /* access modifiers changed from: protected */
    public abstract NativeWrapperAdView V();

    /* access modifiers changed from: protected */
    public abstract AdCountDownView W();

    /* access modifiers changed from: protected */
    public final void X0(String str, Function0 function0, Function0 function02) {
        Context context;
        Intrinsics.h(str, "sceneId");
        ViewGroup g02 = g0();
        if (g02 != null && (context = g02.getContext()) != null) {
            BiddingInterstitialManager biddingInterstitialManager = this.f57488f;
            if (biddingInterstitialManager != null) {
                biddingInterstitialManager.V();
            }
            this.f57488f = null;
            LifecycleCoroutineScope lifecycleCoroutineScope = this.f57483a;
            if (lifecycleCoroutineScope != null) {
                t1 unused = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$loadLandPauseAd$1(context, this, str, function0, function02, (Continuation<? super BaseVideoAdHelper$loadLandPauseAd$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void X1(Function0 function0) {
        boolean z10;
        Intrinsics.h(function0, "callback");
        if (System.currentTimeMillis() - this.f57494l > ((long) U())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!this.f57492j || !z10 || !O0()) {
            b1();
        } else {
            Q1("VideoEndBidScene", function0, new f(this));
        }
    }

    /* access modifiers changed from: protected */
    public final int Y() {
        return ((Number) this.H.getValue()).intValue();
    }

    /* access modifiers changed from: protected */
    public final void Y0(String str, Function0 function0, Function0 function02) {
        Context context;
        Intrinsics.h(str, "sceneId");
        ViewGroup f02 = f0();
        if (f02 != null && (context = f02.getContext()) != null) {
            BiddingNativeManager biddingNativeManager = this.f57487e;
            if (biddingNativeManager != null) {
                biddingNativeManager.V();
            }
            this.f57487e = null;
            LifecycleCoroutineScope lifecycleCoroutineScope = this.f57483a;
            if (lifecycleCoroutineScope != null) {
                t1 unused = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$loadNativeAd$1(context, this, str, function0, function02, (Continuation<? super BaseVideoAdHelper$loadNativeAd$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final int Z() {
        return ((Number) this.G.getValue()).intValue();
    }

    public final void a1() {
        if (this.f57490h) {
            BiddingInterstitialManager.f51323w.a("LandscapePauseSceneNew", com.transsion.ad.strategy.d.f51589a.a(this.f57484b));
            return;
        }
        VideoFloatingView videoFloatingView = this.O;
        if (videoFloatingView != null) {
            videoFloatingView.hide();
        }
    }

    /* access modifiers changed from: protected */
    public final String b0() {
        return this.f57489g;
    }

    /* access modifiers changed from: protected */
    public final int c0() {
        int i11;
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoEndBidScene");
        if (b11 == null || (jsonElement = b11.get("interval")) == null) {
            i11 = 1440;
        } else {
            i11 = jsonElement.getAsInt();
        }
        return i11 * 60000;
    }

    /* access modifiers changed from: protected */
    public abstract AdInterceptTimerView d0();

    /* access modifiers changed from: protected */
    public abstract NativeWrapperAdView e0();

    /* access modifiers changed from: protected */
    public final void e1(Function0 function0) {
        this.f57486d = function0;
    }

    /* access modifiers changed from: protected */
    public abstract ViewGroup f0();

    public abstract void f2();

    /* access modifiers changed from: protected */
    public abstract ViewGroup g0();

    /* access modifiers changed from: protected */
    public final void g1(boolean z10) {
        try {
            Result.Companion companion = Result.Companion;
            if (z10) {
                k1();
                v1();
                E1(V(), true);
            } else {
                q1();
                l1();
                j1();
                r1();
                z1();
                E1(e0(), false);
                d1();
                h1();
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: protected */
    public final int h0() {
        return ((Number) this.M.getValue()).intValue();
    }

    /* access modifiers changed from: protected */
    public final String i0() {
        return this.f57484b;
    }

    /* access modifiers changed from: protected */
    public final void i1(boolean z10) {
        this.f57497o = z10;
    }

    /* access modifiers changed from: protected */
    public abstract View j0();

    /* access modifiers changed from: protected */
    public final int k0() {
        int i11;
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoInterpolateBidScene");
        if (b11 == null || (jsonElement = b11.get("enterCountdown")) == null) {
            i11 = 10;
        } else {
            i11 = jsonElement.getAsInt();
        }
        return i11 * 1000;
    }

    /* access modifiers changed from: protected */
    public final int l0() {
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoInterpolateBidScene");
        if (b11 == null || (jsonElement = b11.get("frequency")) == null) {
            return 2;
        }
        return jsonElement.getAsInt();
    }

    /* access modifiers changed from: protected */
    public final int m0() {
        int i11;
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("VideoInterpolateBidScene");
        if (b11 == null || (jsonElement = b11.get("interval")) == null) {
            i11 = 15;
        } else {
            i11 = jsonElement.getAsInt();
        }
        return i11 * 60000;
    }

    public final int n0() {
        return q0() - o0();
    }

    /* access modifiers changed from: protected */
    public final void n1(int i11) {
        this.f57496n = i11;
    }

    /* access modifiers changed from: protected */
    public final int o0() {
        return ((Number) this.J.getValue()).intValue();
    }

    /* access modifiers changed from: protected */
    public final void o1(BiddingNativeManager biddingNativeManager) {
        this.f57487e = biddingNativeManager;
    }

    /* access modifiers changed from: protected */
    public final int p0() {
        return ((Number) this.K.getValue()).intValue();
    }

    /* access modifiers changed from: protected */
    public final void p1(boolean z10) {
        this.f57495m = z10;
    }

    /* access modifiers changed from: protected */
    public final int q0() {
        return ((Number) this.I.getValue()).intValue();
    }

    /* access modifiers changed from: protected */
    public final int r0() {
        return this.f57496n;
    }

    /* access modifiers changed from: protected */
    public abstract ImageView s0();

    /* access modifiers changed from: protected */
    public final void s1(BiddingInterstitialManager biddingInterstitialManager) {
        this.f57488f = biddingInterstitialManager;
    }

    /* access modifiers changed from: protected */
    public final BiddingNativeManager t0() {
        return this.f57487e;
    }

    /* access modifiers changed from: protected */
    public final void t1(boolean z10) {
        this.f57500r = z10;
    }

    /* access modifiers changed from: protected */
    public final BiddingInterstitialManager u0() {
        return this.f57488f;
    }

    /* access modifiers changed from: protected */
    public final void u1(boolean z10) {
        this.f57490h = z10;
    }

    /* access modifiers changed from: protected */
    public final LifecycleCoroutineScope v0() {
        return this.f57483a;
    }

    /* access modifiers changed from: protected */
    public final long w0() {
        return this.f57504v;
    }

    /* access modifiers changed from: protected */
    public final void w1(boolean z10) {
        this.f57493k = z10;
    }

    /* access modifiers changed from: protected */
    public final int x0() {
        return this.f57498p;
    }

    /* access modifiers changed from: protected */
    public final void x1(long j11) {
        this.f57504v = j11;
    }

    /* access modifiers changed from: protected */
    public abstract ImageView y0();

    /* access modifiers changed from: protected */
    public final void y1(int i11) {
        this.f57498p = i11;
    }

    /* compiled from: source */
    public static final class c implements zm.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseVideoAdHelper f57512a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f57513b;

        c(BaseVideoAdHelper baseVideoAdHelper, Function0 function0) {
            this.f57512a = baseVideoAdHelper;
            this.f57513b = function0;
        }

        public void onSuccess() {
            this.f57512a.P();
            Function0 function0 = this.f57513b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public void a() {
        }
    }
}
