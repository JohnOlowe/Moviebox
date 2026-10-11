/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.cardview.widget.CardView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.memberapi.AdModule;
import com.transsion.player.longvideo.member.ResolutionAdView$a;
import com.transsion.player.longvideo.member.ResolutionAdView$loadAd$1;
import com.transsion.player.longvideo.member.e;
import com.transsion.player.longvideo.member.f;
import com.transsion.player.longvideo.member.i;
import com.transsion.player.longvideo.member.j;
import di.a;
import ho.s;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ok.b;

public final class ResolutionAdView
extends CardView {
    private Function1 j;
    private b k;
    private String l;
    private AdModule m;
    private final s n;
    private AtomicBoolean o;
    private final e p;
    private BiddingIntermediateMaterialBean q;
    private final Lazy r;
    private BiddingNativeManager s;
    private final ResolutionAdView$a t;

    public ResolutionAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public ResolutionAdView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public ResolutionAdView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = ho.s.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object2, "inflate(...)");
        this.n = object2;
        Object object3 = ((s)object2).f;
        View.OnClickListener onClickListener = new f(this);
        ((View)object3).setOnClickListener(onClickListener);
        object3 = ((s)object2).g;
        super(this);
        ((View)object3).setOnClickListener(onClickListener);
        object3 = ((s)object2).i;
        super(this);
        ((View)object3).setOnClickListener(onClickListener);
        object2 = ((s)object2).j;
        object3 = new i(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        this.o = object2 = new AtomicBoolean(false);
        this.p = object2 = new e((Context)object);
        object = new j(this);
        this.r = object = LazyKt.b((Function0)object);
        this.t = object = new ResolutionAdView$a(this);
    }

    public /* synthetic */ ResolutionAdView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static final /* synthetic */ Function1 access$getAdCallback$p(ResolutionAdView resolutionAdView) {
        return resolutionAdView.j;
    }

    public static final /* synthetic */ s access$getBinding$p(ResolutionAdView resolutionAdView) {
        return resolutionAdView.n;
    }

    public static final /* synthetic */ b access$getListener$p(ResolutionAdView resolutionAdView) {
        return resolutionAdView.k;
    }

    public static final /* synthetic */ BiddingNativeManager access$getNativeManager$p(ResolutionAdView resolutionAdView) {
        return resolutionAdView.s;
    }

    public static final /* synthetic */ e access$getViewBinder$p(ResolutionAdView resolutionAdView) {
        return resolutionAdView.p;
    }

    public static final /* synthetic */ AtomicBoolean access$isLoading$p(ResolutionAdView resolutionAdView) {
        return resolutionAdView.o;
    }

    public static final /* synthetic */ void access$setMaxEcpmObject$p(ResolutionAdView resolutionAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        resolutionAdView.q = biddingIntermediateMaterialBean;
    }

    public static final /* synthetic */ void access$stopRefreshAnimation(ResolutionAdView resolutionAdView) {
        resolutionAdView.m();
    }

    public static /* synthetic */ ObjectAnimator b(ResolutionAdView resolutionAdView) {
        return ResolutionAdView.k(resolutionAdView);
    }

    public static /* synthetic */ void c(ResolutionAdView resolutionAdView, View view) {
        ResolutionAdView.h(resolutionAdView, view);
    }

    public static /* synthetic */ void d(ResolutionAdView resolutionAdView, View view) {
        ResolutionAdView.i(resolutionAdView, view);
    }

    public static /* synthetic */ void e(ResolutionAdView resolutionAdView, View view) {
        ResolutionAdView.g(resolutionAdView, view);
    }

    public static /* synthetic */ void f(ResolutionAdView resolutionAdView, View view) {
        ResolutionAdView.j(resolutionAdView, view);
    }

    private static final void g(ResolutionAdView resolutionAdView, View view) {
        resolutionAdView.loadAd();
    }

    private final ObjectAnimator getRefreshAnimator() {
        Object object = this.r.getValue();
        Intrinsics.g(object, "getValue(...)");
        return (ObjectAnimator)object;
    }

    private static final void h(ResolutionAdView resolutionAdView, View view) {
        resolutionAdView.loadAd();
    }

    private static final void i(ResolutionAdView resolutionAdView, View view) {
        NativeWrapperAdView nativeWrapperAdView = resolutionAdView.n.h;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = resolutionAdView.q;
        e e9 = resolutionAdView.p;
        NativeWrapperAdView.simulatingClick$default(nativeWrapperAdView, biddingIntermediateMaterialBean, e9, null, 4, null);
    }

    private static final void j(ResolutionAdView resolutionAdView, View view) {
        NativeWrapperAdView nativeWrapperAdView = resolutionAdView.n.h;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = resolutionAdView.q;
        e e9 = resolutionAdView.p;
        NativeWrapperAdView.simulatingClick$default(nativeWrapperAdView, biddingIntermediateMaterialBean, e9, null, 4, null);
    }

    private static final ObjectAnimator k(ResolutionAdView object) {
        object = ((ResolutionAdView)object).n.b;
        Object object2 = new float[]{0.0f, 360.0f};
        object = ObjectAnimator.ofFloat(object, "rotation", object2);
        ((ObjectAnimator)object).setDuration(800L);
        object2 = new LinearInterpolator;
        object2();
        ((Animator)object).setInterpolator((TimeInterpolator)object2);
        ((ValueAnimator)object).setRepeatCount(-1);
        return object;
    }

    private final void l() {
        ObjectAnimator objectAnimator = this.getRefreshAnimator();
        boolean bl = ((Animator)objectAnimator).isRunning();
        if (!bl) {
            objectAnimator = this.getRefreshAnimator();
            objectAnimator.start();
        }
    }

    private final void m() {
        ((Animator)this.getRefreshAnimator()).cancel();
        this.n.b.setRotation(0.0f);
    }

    public final void loadAd() {
        boolean bl;
        Object object;
        Object object2 = this.s;
        if (object2 == null) {
            this.s = object2 = new BiddingNativeManager();
            object = "TreasureNativeAdScene";
            ((AbsAdBidding)object2).O0((String)object);
            object2 = this.s;
            if (object2 != null) {
                object = d.a;
                String string2 = this.l;
                object = ((d)object).a(string2);
                ((AbsAdBidding)object2).M0((Map)object);
            }
            if ((object2 = this.s) != null) {
                object = this.t;
                ((AbsAdBidding)object2).N0((a)object);
            }
        }
        if (bl = ((AtomicBoolean)(object2 = this.o)).get()) {
            return;
        }
        this.o.set(true);
        this.l();
        object = o0.a(y0.b());
        ResolutionAdView$loadAd$1 resolutionAdView$loadAd$1 = new ResolutionAdView$loadAd$1(this, null);
        kotlinx.coroutines.i.d((n0)object, null, null, resolutionAdView$loadAd$1, 3, null);
    }

    public final void onDestroy() {
        ((Animator)this.getRefreshAnimator()).cancel();
        BiddingNativeManager biddingNativeManager = this.s;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
    }

    public final void setAdCallback(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.j = function1;
    }

    public final void setAdModule(AdModule object) {
        boolean bl;
        this.m = object;
        if (object != null) {
            object = ((AdModule)object).getAdStyle();
        } else {
            bl = false;
            object = null;
        }
        String string2 = "THREE_IN_ONE_AD_BUTTON_STYLE_VERTICAL";
        boolean bl2 = Intrinsics.c(object, string2);
        if (bl2) {
            object = this.n.e;
            ((View)object).setVisibility(0);
        } else {
            string2 = "THREE_IN_ONE_AD_BUTTON_STYLE_SMALL";
            bl = Intrinsics.c(object, string2);
            if (bl) {
                object = this.n.d;
                ((View)object).setVisibility(0);
            }
        }
    }

    public final void setGenre(String string2) {
        this.l = string2;
    }

    public final void setListener(b b9) {
        this.k = b9;
    }
}

