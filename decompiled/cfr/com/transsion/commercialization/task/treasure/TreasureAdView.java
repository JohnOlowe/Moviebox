/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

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
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.commercialization.task.treasure.TreasureAdView$a;
import com.transsion.commercialization.task.treasure.TreasureAdView$loadAd$1;
import com.transsion.commercialization.task.treasure.c;
import com.transsion.commercialization.task.treasure.d;
import com.transsion.commercialization.task.treasure.e;
import com.transsion.commercialization.task.treasure.f;
import com.transsion.commercialization.task.treasure.g;
import di.a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kk.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class TreasureAdView
extends CardView {
    private final k j;
    private Function1 k;
    private c l;
    private String m;
    private AtomicBoolean n;
    private final d o;
    private BiddingIntermediateMaterialBean p;
    private final Lazy q;
    private BiddingNativeManager r;
    private final TreasureAdView$a s;

    public TreasureAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public TreasureAdView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public TreasureAdView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = kk.k.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object2, "inflate(...)");
        this.j = object2;
        Object object3 = ((k)object2).c;
        e e9 = new e(this);
        ((View)object3).setOnClickListener(e9);
        object2 = ((k)object2).e;
        object3 = new f(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        this.n = object2 = new AtomicBoolean(false);
        this.o = object2 = new d((Context)object);
        object = new g(this);
        this.q = object = LazyKt.b((Function0)object);
        this.s = object = new TreasureAdView$a(this);
    }

    public /* synthetic */ TreasureAdView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static final /* synthetic */ Function1 access$getAdCallback$p(TreasureAdView treasureAdView) {
        return treasureAdView.k;
    }

    public static final /* synthetic */ k access$getBinding$p(TreasureAdView treasureAdView) {
        return treasureAdView.j;
    }

    public static final /* synthetic */ c access$getListener$p(TreasureAdView treasureAdView) {
        return treasureAdView.l;
    }

    public static final /* synthetic */ BiddingNativeManager access$getNativeManager$p(TreasureAdView treasureAdView) {
        return treasureAdView.r;
    }

    public static final /* synthetic */ d access$getViewBinder$p(TreasureAdView treasureAdView) {
        return treasureAdView.o;
    }

    public static final /* synthetic */ AtomicBoolean access$isLoading$p(TreasureAdView treasureAdView) {
        return treasureAdView.n;
    }

    public static final /* synthetic */ void access$setMaxEcpmObject$p(TreasureAdView treasureAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        treasureAdView.p = biddingIntermediateMaterialBean;
    }

    public static final /* synthetic */ void access$stopRefreshAnimation(TreasureAdView treasureAdView) {
        treasureAdView.i();
    }

    public static /* synthetic */ void b(TreasureAdView treasureAdView, View view) {
        TreasureAdView.e(treasureAdView, view);
    }

    public static /* synthetic */ void c(TreasureAdView treasureAdView, View view) {
        TreasureAdView.f(treasureAdView, view);
    }

    public static /* synthetic */ ObjectAnimator d(TreasureAdView treasureAdView) {
        return TreasureAdView.g(treasureAdView);
    }

    private static final void e(TreasureAdView object, View view) {
        ((TreasureAdView)object).loadAd();
        object = ((TreasureAdView)object).l;
        if (object != null) {
            object.b();
        }
    }

    private static final void f(TreasureAdView treasureAdView, View view) {
        NativeWrapperAdView nativeWrapperAdView = treasureAdView.j.d;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = treasureAdView.p;
        d d9 = treasureAdView.o;
        NativeWrapperAdView.simulatingClick$default(nativeWrapperAdView, biddingIntermediateMaterialBean, d9, null, 4, null);
    }

    private static final ObjectAnimator g(TreasureAdView object) {
        object = ((TreasureAdView)object).j.b;
        Object object2 = new float[]{0.0f, 360.0f};
        object = ObjectAnimator.ofFloat(object, "rotation", object2);
        ((ObjectAnimator)object).setDuration(800L);
        object2 = new LinearInterpolator;
        object2();
        ((Animator)object).setInterpolator((TimeInterpolator)object2);
        ((ValueAnimator)object).setRepeatCount(-1);
        return object;
    }

    private final ObjectAnimator getRefreshAnimator() {
        Object object = this.q.getValue();
        Intrinsics.g(object, "getValue(...)");
        return (ObjectAnimator)object;
    }

    private final void h() {
        ObjectAnimator objectAnimator = this.getRefreshAnimator();
        boolean bl = ((Animator)objectAnimator).isRunning();
        if (!bl) {
            objectAnimator = this.getRefreshAnimator();
            objectAnimator.start();
        }
    }

    private final void i() {
        ((Animator)this.getRefreshAnimator()).cancel();
        this.j.b.setRotation(0.0f);
    }

    public final void loadAd() {
        boolean bl;
        Object object;
        Object object2 = this.r;
        if (object2 == null) {
            this.r = object2 = new BiddingNativeManager();
            object = "TreasureNativeAdScene";
            ((AbsAdBidding)object2).O0((String)object);
            object2 = this.r;
            if (object2 != null) {
                object = com.transsion.ad.strategy.d.a;
                String string2 = this.m;
                object = ((com.transsion.ad.strategy.d)object).a(string2);
                ((AbsAdBidding)object2).M0((Map)object);
            }
            if ((object2 = this.r) != null) {
                object = this.s;
                ((AbsAdBidding)object2).N0((a)object);
            }
        }
        if (bl = ((AtomicBoolean)(object2 = this.n)).get()) {
            return;
        }
        this.n.set(true);
        this.h();
        object = o0.a(y0.b());
        TreasureAdView$loadAd$1 treasureAdView$loadAd$1 = new TreasureAdView$loadAd$1(this, null);
        i.d((n0)object, null, null, treasureAdView$loadAd$1, 3, null);
    }

    public final void onDestroy() {
        ((Animator)this.getRefreshAnimator()).cancel();
        BiddingNativeManager biddingNativeManager = this.r;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
    }

    public final void setAdCallback(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.k = function1;
    }

    public final void setGenre(String string2) {
        this.m = string2;
    }

    public final void setListener(c c9) {
        this.l = c9;
    }
}

