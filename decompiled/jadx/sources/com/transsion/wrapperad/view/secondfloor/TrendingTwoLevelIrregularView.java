package com.transsion.wrapperad.view.secondfloor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import ey.f;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0005*\u0001X\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001aJ\r\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001aJ2\u0010$\u001a\u00020\u000f2#\u0010#\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001f¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u000f2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010\u001aJ\r\u0010,\u001a\u00020\u000f¢\u0006\u0004\b,\u0010\u001aR\u001b\u00101\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR3\u0010G\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0016\u0010R\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\bT\u0010.\u001a\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"Lcom/transsion/wrapperad/view/secondfloor/TrendingTwoLevelIrregularView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "view", "", "targetAlpha", "", "duration", "Lkotlin/Function0;", "", "onEnd", "d", "(Landroid/view/View;FJLkotlin/jvm/functions/Function0;)V", "", "hasAd", "()Z", "ignoreInterval", "loadAd", "(Z)V", "showAd", "()V", "adClick", "resetAd", "destroyAd", "destroy", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "success", "callback", "setLoadCallback", "(Lkotlin/jvm/functions/Function1;)V", "setClickCallback", "(Lkotlin/jvm/functions/Function0;)V", "adHoverHalfHeight", "hoverHalfTrigger", "(F)V", "refreshing", "idleTrigger", "a", "Lkotlin/Lazy;", "getDensity", "()F", "density", "Ley/f;", "b", "Ley/f;", "getBinding", "()Ley/f;", "setBinding", "(Ley/f;)V", "binding", "Lcom/transsion/ad/bidding/base/r;", "c", "Lcom/transsion/ad/bidding/base/r;", "nativeViewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "mMaxEcpmObject", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "e", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adManager", "f", "Lkotlin/jvm/functions/Function1;", "loadedCallback", "g", "Lkotlin/jvm/functions/Function0;", "clickCallback", "h", "Z", "isAdBind", "i", "isAdLoading", "j", "J", "lastRefreshTime", "", "k", "getLoadInterval", "()I", "loadInterval", "com/transsion/wrapperad/view/secondfloor/TrendingTwoLevelIrregularView$a", "l", "Lcom/transsion/wrapperad/view/secondfloor/TrendingTwoLevelIrregularView$a;", "adListener", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TrendingTwoLevelIrregularView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f70482a;

    /* renamed from: b  reason: collision with root package name */
    private f f70483b;

    /* renamed from: c  reason: collision with root package name */
    private r f70484c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f70485d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingNativeManager f70486e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Function1 f70487f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Function0 f70488g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f70489h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f70490i;

    /* renamed from: j  reason: collision with root package name */
    private long f70491j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f70492k;

    /* renamed from: l  reason: collision with root package name */
    private final a f70493l;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TrendingTwoLevelIrregularView f70494d;

        a(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView) {
            this.f70494d = trendingTwoLevelIrregularView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f70494d.f70485d = null;
            this.f70494d.f70490i = false;
            Function1 access$getLoadedCallback$p = this.f70494d.f70487f;
            if (access$getLoadedCallback$p != null) {
                access$getLoadedCallback$p.invoke(Boolean.FALSE);
            }
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f70494d.f70485d = biddingIntermediateMaterialBean;
            this.f70494d.f70490i = false;
            Function1 access$getLoadedCallback$p = this.f70494d.f70487f;
            if (access$getLoadedCallback$p != null) {
                access$getLoadedCallback$p.invoke(Boolean.TRUE);
            }
        }

        public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.l(biddingIntermediateMaterialBean);
            Function0 access$getClickCallback$p = this.f70494d.f70488g;
            if (access$getClickCallback$p != null) {
                access$getClickCallback$p.invoke();
            }
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f70494d.f70485d = null;
        }
    }

    /* compiled from: source */
    public static final class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f70495a;

        b(Function0 function0) {
            this.f70495a = function0;
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            super.onAnimationEnd(animator);
            Function0 function0 = this.f70495a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrendingTwoLevelIrregularView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void d(View view, float f11, long j11, Function0 function0) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, new float[]{view.getAlpha(), f11});
        ofFloat.setDuration(j11);
        ofFloat.addListener(new b(function0));
        ofFloat.start();
    }

    static /* synthetic */ void e(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView, View view, float f11, long j11, Function0 function0, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j11 = 400;
        }
        long j12 = j11;
        if ((i11 & 8) != 0) {
            function0 = null;
        }
        trendingTwoLevelIrregularView.d(view, f11, j12, function0);
    }

    /* access modifiers changed from: private */
    public static final float f(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* access modifiers changed from: private */
    public static final Unit g(CardView cardView) {
        Intrinsics.e(cardView);
        c.g(cardView);
        return Unit.f74408a;
    }

    private final float getDensity() {
        return ((Number) this.f70482a.getValue()).floatValue();
    }

    private final int getLoadInterval() {
        return ((Number) this.f70492k.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public static final int h() {
        return com.transsion.ad.scene.a.f51559a.n("TrendingTwoLevelloftScene") * 1000;
    }

    public static /* synthetic */ void loadAd$default(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        trendingTwoLevelIrregularView.loadAd(z10);
    }

    public final void adClick() {
        NativeWrapperAdView.simulatingClick$default(this.f70483b.f73064d, this.f70485d, this.f70484c, (u) null, 4, (Object) null);
    }

    public final void destroy() {
        destroyAd();
        this.f70487f = null;
        this.f70488g = null;
    }

    public final void destroyAd() {
        BiddingNativeManager biddingNativeManager = this.f70486e;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f70486e = null;
    }

    public final f getBinding() {
        return this.f70483b;
    }

    public final boolean hasAd() {
        if (this.f70485d != null) {
            return true;
        }
        return false;
    }

    public final void hoverHalfTrigger(float f11) {
        CardView cardView = this.f70483b.f73063c;
        Intrinsics.e(cardView);
        e(this, cardView, 0.0f, 0, new g(cardView), 4, (Object) null);
        CardView cardView2 = this.f70483b.f73062b;
        ViewGroup.LayoutParams layoutParams = cardView2.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.topMargin = (int) ((f11 - ((float) bVar.height)) - (getDensity() * 12.0f));
        cardView2.setAlpha(0.0f);
        Intrinsics.e(cardView2);
        c.k(cardView2);
        e(this, cardView2, 1.0f, 0, (Function0) null, 12, (Object) null);
    }

    public final void idleTrigger() {
        CardView cardView = this.f70483b.f73063c;
        Intrinsics.g(cardView, "adDetailBtn");
        c.g(cardView);
        CardView cardView2 = this.f70483b.f73062b;
        Intrinsics.g(cardView2, "adDetailArrow");
        c.g(cardView2);
    }

    public final void loadAd(boolean z10) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        this.f70489h = false;
        if (this.f70490i || hasAd()) {
            a.C0299a.f(lg.a.f27369a, CustomSwipeRefreshLayout.TAG, "--> isAdLoading: " + this.f70490i + ", hasAd: " + hasAd(), false, 4, (Object) null);
        } else if (z10 || System.currentTimeMillis() - this.f70491j >= ((long) getLoadInterval())) {
            this.f70491j = System.currentTimeMillis();
            this.f70490i = true;
            destroyAd();
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f70486e = biddingNativeManager;
            biddingNativeManager.O0("TrendingTwoLevelloftScene");
            BiddingNativeManager biddingNativeManager2 = this.f70486e;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.N0(this.f70493l);
            }
            BiddingNativeManager biddingNativeManager3 = this.f70486e;
            if (biddingNativeManager3 != null) {
                biddingNativeManager3.J0(AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum.OVERRIDE_PENDING_TRANSITION_1);
            }
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new TrendingTwoLevelIrregularView$loadAd$1(this, (Continuation<? super TrendingTwoLevelIrregularView$loadAd$1>) null), 3, (Object) null);
            }
        } else {
            a.C0299a.f(lg.a.f27369a, CustomSwipeRefreshLayout.TAG, "--> The refresh interval has not arrived", false, 4, (Object) null);
        }
    }

    public final void refreshing() {
        CardView cardView = this.f70483b.f73063c;
        cardView.setAlpha(0.0f);
        Intrinsics.e(cardView);
        c.k(cardView);
        e(this, cardView, 1.0f, 0, (Function0) null, 12, (Object) null);
        CardView cardView2 = this.f70483b.f73062b;
        Intrinsics.g(cardView2, "adDetailArrow");
        c.g(cardView2);
    }

    public final void resetAd() {
        this.f70485d = null;
    }

    public final void setBinding(f fVar) {
        Intrinsics.h(fVar, "<set-?>");
        this.f70483b = fVar;
    }

    public final void setClickCallback(Function0<Unit> function0) {
        this.f70488g = function0;
    }

    public final void setLoadCallback(Function1<? super Boolean, Unit> function1) {
        this.f70487f = function1;
    }

    public final void showAd() {
        if (!this.f70489h) {
            this.f70489h = true;
            if (this.f70484c == null) {
                cy.b bVar = cy.b.f72870a;
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                this.f70484c = bVar.a(context, "TrendingTwoLevelloftScene");
            }
            this.f70483b.f73064d.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f70483b.f73064d.bindNativeView(this.f70486e, this.f70484c, this.f70485d);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TrendingTwoLevelIrregularView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrendingTwoLevelIrregularView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f70482a = LazyKt.b(new h(context));
        f c11 = f.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f70483b = c11;
        this.f70492k = LazyKt.b(new i());
        this.f70493l = new a(this);
    }
}
