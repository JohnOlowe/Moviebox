/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.secondfloor;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.view.secondfloor.TrendingTwoLevelIrregularView$a;
import com.transsion.wrapperad.view.secondfloor.TrendingTwoLevelIrregularView$b;
import com.transsion.wrapperad.view.secondfloor.TrendingTwoLevelIrregularView$loadAd$1;
import com.transsion.wrapperad.view.secondfloor.g;
import com.transsion.wrapperad.view.secondfloor.h;
import com.transsion.wrapperad.view.secondfloor.i;
import cy.b;
import ey.f;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class TrendingTwoLevelIrregularView
extends FrameLayout {
    private final Lazy a;
    private f b;
    private r c;
    private BiddingIntermediateMaterialBean d;
    private BiddingNativeManager e;
    private Function1 f;
    private Function0 g;
    private boolean h;
    private boolean i;
    private long j;
    private final Lazy k;
    private final TrendingTwoLevelIrregularView$a l;

    public TrendingTwoLevelIrregularView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public TrendingTwoLevelIrregularView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = new h((Context)object);
        this.a = object2 = LazyKt.b((Function0)object2);
        object = ey.f.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.b = object;
        object = new i();
        this.k = object = LazyKt.b((Function0)object);
        this.l = object = new TrendingTwoLevelIrregularView$a(this);
    }

    public /* synthetic */ TrendingTwoLevelIrregularView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ Unit a(CardView cardView) {
        return TrendingTwoLevelIrregularView.g(cardView);
    }

    public static final /* synthetic */ BiddingNativeManager access$getAdManager$p(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView) {
        return trendingTwoLevelIrregularView.e;
    }

    public static final /* synthetic */ Function0 access$getClickCallback$p(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView) {
        return trendingTwoLevelIrregularView.g;
    }

    public static final /* synthetic */ Function1 access$getLoadedCallback$p(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView) {
        return trendingTwoLevelIrregularView.f;
    }

    public static final /* synthetic */ void access$setAdLoading$p(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView, boolean bl) {
        trendingTwoLevelIrregularView.i = bl;
    }

    public static final /* synthetic */ void access$setMMaxEcpmObject$p(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        trendingTwoLevelIrregularView.d = biddingIntermediateMaterialBean;
    }

    public static /* synthetic */ int b() {
        return TrendingTwoLevelIrregularView.h();
    }

    public static /* synthetic */ float c(Context context) {
        return TrendingTwoLevelIrregularView.f(context);
    }

    private final void d(View object, float f9, long l8, Function0 function0) {
        Property<View, Float> property = View.ALPHA;
        float f10 = ((View)object).getAlpha();
        float[] fArray = new float[]{f10, f9};
        object = ObjectAnimator.ofFloat(object, property, fArray);
        ((ObjectAnimator)object).setDuration(l8);
        TrendingTwoLevelIrregularView$b trendingTwoLevelIrregularView$b = new TrendingTwoLevelIrregularView$b(function0);
        ((Animator)object).addListener(trendingTwoLevelIrregularView$b);
        ((ObjectAnimator)object).start();
    }

    static /* synthetic */ void e(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView, View view, float f9, long l8, Function0 function0, int n8, Object object) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            l8 = 400L;
        }
        long l9 = l8;
        int n10 = n8 & 8;
        if (n10 != 0) {
            function0 = null;
        }
        trendingTwoLevelIrregularView.d(view, f9, l9, function0);
    }

    private static final float f(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    private static final Unit g(CardView cardView) {
        Intrinsics.e(cardView);
        jg.c.g(cardView);
        return Unit.a;
    }

    private final float getDensity() {
        return ((Number)this.a.getValue()).floatValue();
    }

    private final int getLoadInterval() {
        return ((Number)this.k.getValue()).intValue();
    }

    private static final int h() {
        return com.transsion.ad.scene.a.a.n("TrendingTwoLevelloftScene") * 1000;
    }

    public static /* synthetic */ void loadAd$default(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        trendingTwoLevelIrregularView.loadAd(bl);
    }

    public final void adClick() {
        NativeWrapperAdView nativeWrapperAdView = this.b.d;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.d;
        r r8 = this.c;
        NativeWrapperAdView.simulatingClick$default(nativeWrapperAdView, biddingIntermediateMaterialBean, r8, null, 4, null);
    }

    public final void destroy() {
        this.destroyAd();
        this.f = null;
        this.g = null;
    }

    public final void destroyAd() {
        BiddingNativeManager biddingNativeManager = this.e;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.e = null;
    }

    public final f getBinding() {
        return this.b;
    }

    public final boolean hasAd() {
        boolean bl;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.d;
        if (biddingIntermediateMaterialBean != null) {
            bl = true;
        } else {
            bl = false;
            biddingIntermediateMaterialBean = null;
        }
        return bl;
    }

    public final void hoverHalfTrigger(float f9) {
        int n8;
        CardView cardView = this.b.c;
        Intrinsics.e(cardView);
        g g9 = new g(cardView);
        long l8 = 0L;
        TrendingTwoLevelIrregularView.e(this, cardView, 0.0f, l8, g9, 4, null);
        cardView = this.b.b;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        layoutParams = (ConstraintLayout$b)layoutParams;
        float f10 = ((ViewGroup.MarginLayoutParams)layoutParams).height;
        float f11 = this.getDensity() * 12.0f;
        ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n8 = (int)((f9 -= f10) - f11);
        cardView.setAlpha(0.0f);
        Intrinsics.e(cardView);
        jg.c.k(cardView);
        TrendingTwoLevelIrregularView.e(this, cardView, 1.0f, l8, null, 12, null);
    }

    public final void idleTrigger() {
        CardView cardView = this.b.c;
        Intrinsics.g(cardView, "adDetailBtn");
        jg.c.g(cardView);
        cardView = this.b.b;
        Intrinsics.g(cardView, "adDetailArrow");
        jg.c.g(cardView);
    }

    public final void loadAd(boolean n8) {
        Object object = null;
        this.h = false;
        boolean bl = this.i;
        if (!bl && !(bl = this.hasAd())) {
            LifecycleCoroutineScope lifecycleCoroutineScope;
            long l8;
            if (n8 == 0) {
                l8 = System.currentTimeMillis();
                long l9 = this.j;
                long l10 = (l8 -= l9) - (l9 = (long)this.getLoadInterval());
                n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (n8 < 0) {
                    a$a.f(lg.a.a, "SecondFloor", "--> The refresh interval has not arrived", false, 4, null);
                    return;
                }
            }
            this.j = l8 = System.currentTimeMillis();
            this.i = n8 = 1;
            this.destroyAd();
            Object object2 = new BiddingNativeManager();
            this.e = object2;
            object = "TrendingTwoLevelloftScene";
            ((AbsAdBidding)object2).O0((String)object);
            object2 = this.e;
            if (object2 != null) {
                object = this.l;
                ((AbsAdBidding)object2).N0((di.a)object);
            }
            if ((object2 = this.e) != null) {
                object = AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum.OVERRIDE_PENDING_TRANSITION_1;
                ((AbsAdBidding)object2).J0((AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum)((Object)object));
            }
            object2 = this.getContext();
            bl = object2 instanceof AppCompatActivity;
            Object var9_7 = null;
            if (bl) {
                object2 = (AppCompatActivity)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (object2 != null && (lifecycleCoroutineScope = v.a((u)object2)) != null) {
                TrendingTwoLevelIrregularView$loadAd$1 trendingTwoLevelIrregularView$loadAd$1 = new TrendingTwoLevelIrregularView$loadAd$1(this, null);
                int n9 = 3;
                kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, trendingTwoLevelIrregularView$loadAd$1, n9, null);
            }
            return;
        }
        a$a a$a = lg.a.a;
        n8 = this.i;
        bl = this.hasAd();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("--> isAdLoading: ");
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", hasAd: ");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "SecondFloor", string2, false, 4, null);
    }

    public final void refreshing() {
        CardView cardView = this.b.c;
        cardView.setAlpha(0.0f);
        Intrinsics.e(cardView);
        jg.c.k(cardView);
        TrendingTwoLevelIrregularView.e(this, cardView, 1.0f, 0L, null, 12, null);
        CardView cardView2 = this.b.b;
        Intrinsics.g(cardView2, "adDetailArrow");
        jg.c.g(cardView2);
    }

    public final void resetAd() {
        this.d = null;
    }

    public final void setBinding(f f9) {
        Intrinsics.h(f9, "<set-?>");
        this.b = f9;
    }

    public final void setClickCallback(Function0 function0) {
        this.g = function0;
    }

    public final void setLoadCallback(Function1 function1) {
        this.f = function1;
    }

    public final void showAd() {
        Object object;
        Object object2;
        boolean bl = this.h;
        if (bl) {
            return;
        }
        this.h = bl = true;
        Object object3 = this.c;
        if (object3 == null) {
            object3 = cy.b.a;
            object2 = this.getContext();
            Intrinsics.g(object2, "getContext(...)");
            object = "TrendingTwoLevelloftScene";
            this.c = object3 = ((b)object3).a((Context)object2, (String)object);
        }
        object3 = this.b.d;
        object2 = ImageView.ScaleType.CENTER_CROP;
        ((NativeWrapperAdView)object3).setScaleType((ImageView.ScaleType)((Object)object2));
        object3 = this.b.d;
        object2 = this.e;
        object = this.c;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.d;
        ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object2, (r)object, biddingIntermediateMaterialBean);
    }
}

