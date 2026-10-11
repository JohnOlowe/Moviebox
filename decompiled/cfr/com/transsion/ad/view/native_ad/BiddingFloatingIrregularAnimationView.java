/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView$a;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView$b;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView$c;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView$d;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView$e;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView$loadAd$1;
import com.transsion.ad.view.native_ad.b;
import com.transsion.ad.view.native_ad.c;
import di.a;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import ti.g;
import ti.q;

public final class BiddingFloatingIrregularAnimationView
extends AbsBiddingBuyOutView {
    private BiddingIntermediateMaterialBean p;
    private boolean q;
    private float r;
    private final FrameLayout s;
    private final ImageView t;
    private BiddingNativeManager u;
    private final BiddingFloatingIrregularAnimationView$a v;

    public BiddingFloatingIrregularAnimationView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingFloatingIrregularAnimationView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.s = object2 = new FrameLayout((Context)object);
        this.t = object2 = new ImageView((Context)object);
        this.v = object = new BiddingFloatingIrregularAnimationView$a(this);
    }

    public /* synthetic */ BiddingFloatingIrregularAnimationView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static final /* synthetic */ BiddingNativeManager access$getAdManager$p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        return biddingFloatingIrregularAnimationView.u;
    }

    public static final /* synthetic */ ImageView access$getCloseImg$p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        return biddingFloatingIrregularAnimationView.t;
    }

    public static final /* synthetic */ void access$setCurrentTranslationX$p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f9) {
        biddingFloatingIrregularAnimationView.r = f9;
    }

    public static final /* synthetic */ void access$setMMaxEcpmObject$p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        biddingFloatingIrregularAnimationView.p = biddingIntermediateMaterialBean;
    }

    public static /* synthetic */ void j(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        BiddingFloatingIrregularAnimationView.m(biddingFloatingIrregularAnimationView, view);
    }

    public static /* synthetic */ Unit k(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        return BiddingFloatingIrregularAnimationView.n(biddingFloatingIrregularAnimationView, view);
    }

    private final void l() {
        Object object = ti.q.a;
        Object object2 = this.s;
        ((q)object).a((View)object2);
        object2 = this.s;
        this.addView((View)object2);
        object2 = this.t;
        int n8 = R$mipmap.ad_irregular_close;
        ((ImageView)object2).setImageResource(n8);
        float f9 = 16.0f;
        int n9 = a0.a(f9);
        n8 = a0.a(f9);
        object2 = new FrameLayout.LayoutParams(n9, n8);
        ((FrameLayout.LayoutParams)object2).gravity = 8388661;
        this.t.setVisibility(8);
        Object object3 = this.t;
        b b9 = new b(this);
        ((View)object3).setOnClickListener(b9);
        object3 = this.t;
        ((q)object).a((View)object3);
        object = this.t;
        this.addView((View)object, (ViewGroup.LayoutParams)object2);
        c c9 = new c(this);
        object3 = object;
        object = new g(0L, c9, 1, null);
        this.setOnClickListener((View.OnClickListener)object);
    }

    private static final void m(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        biddingFloatingIrregularAnimationView.o();
    }

    private static final Unit n(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        String string2 = "it";
        Intrinsics.h(view, string2);
        boolean bl = biddingFloatingIrregularAnimationView.q;
        if (!bl) {
            biddingFloatingIrregularAnimationView.onAdClick();
        }
        return Unit.a;
    }

    private final void o() {
        float f9;
        int n8;
        Object object = this.getLayoutParams();
        int n9 = object instanceof ViewGroup.MarginLayoutParams;
        if (n9 != 0) {
            object = (ViewGroup.MarginLayoutParams)object;
        } else {
            n8 = 0;
            object = null;
            f9 = 0.0f;
        }
        if (object != null) {
            n8 = ((ViewGroup.MarginLayoutParams)object).getMarginEnd();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object = null;
        }
        n9 = this.getWidth();
        float f10 = n9;
        f9 = n8;
        float f11 = this.r;
        object = new TranslateAnimation(f11, f10 += f9, 0.0f, 0.0f);
        long l8 = 300L;
        ((Animation)object).setDuration(l8);
        boolean bl = true;
        f11 = Float.MIN_VALUE;
        ((Animation)object).setFillAfter(bl);
        BiddingFloatingIrregularAnimationView$b biddingFloatingIrregularAnimationView$b = new BiddingFloatingIrregularAnimationView$b(this, f10);
        ((Animation)object).setAnimationListener(biddingFloatingIrregularAnimationView$b);
        this.startAnimation((Animation)object);
        this.destroy();
        object = this.u;
        if (object != null) {
            ((BiddingNativeManager)object).V();
        }
        this.u = null;
        this.s.removeAllViews();
        this.p = null;
        this.q = bl;
    }

    private final void p() {
        float f9 = (float)(this.getWidth() * 4) / 5.0f;
        float f10 = this.r;
        TranslateAnimation translateAnimation = new TranslateAnimation(f10, f9, 0.0f, 0.0f);
        translateAnimation.setDuration(300L);
        boolean bl = true;
        translateAnimation.setFillAfter(bl);
        BiddingFloatingIrregularAnimationView$c biddingFloatingIrregularAnimationView$c = new BiddingFloatingIrregularAnimationView$c(this, f9);
        translateAnimation.setAnimationListener(biddingFloatingIrregularAnimationView$c);
        this.startAnimation(translateAnimation);
        this.q = bl;
        this.setAlpha(0.4f);
    }

    private final void q() {
        float f9 = this.r;
        TranslateAnimation translateAnimation = new TranslateAnimation(f9, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        BiddingFloatingIrregularAnimationView$d biddingFloatingIrregularAnimationView$d = new BiddingFloatingIrregularAnimationView$d(this);
        translateAnimation.setAnimationListener(biddingFloatingIrregularAnimationView$d);
        this.startAnimation(translateAnimation);
        this.q = false;
        this.setAlpha(1.0f);
    }

    public final void changeState(boolean bl) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.p;
        if (biddingIntermediateMaterialBean == null) {
            return;
        }
        boolean bl2 = this.q;
        if (bl == bl2) {
            return;
        }
        if (bl) {
            this.p();
        } else {
            this.q();
        }
    }

    public String getLogTag() {
        return "ad_fb";
    }

    public FrameLayout getMediaContainer() {
        return this.s;
    }

    public boolean isShowVolumeIcon() {
        return false;
    }

    public final void loadAd() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Object object = this.p;
        if (object != null) {
            return;
        }
        object = this.u;
        if (object == null) {
            this.u = object = new BiddingNativeManager();
            Object object2 = this.getSceneId();
            ((AbsAdBidding)object).O0((String)object2);
            object = this.u;
            if (object != null) {
                object2 = this.v;
                ((AbsAdBidding)object).N0((a)object2);
            }
            object = this.u;
            this.setListener((a)object);
        }
        this.l();
        this.q();
        object = this.getContext();
        boolean bl = object instanceof AppCompatActivity;
        object = bl ? (AppCompatActivity)object : null;
        if (object != null && (lifecycleCoroutineScope = androidx.lifecycle.v.a((u)object)) != null) {
            BiddingFloatingIrregularAnimationView$loadAd$1 biddingFloatingIrregularAnimationView$loadAd$1 = new BiddingFloatingIrregularAnimationView$loadAd$1(this, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, biddingFloatingIrregularAnimationView$loadAd$1, n8, null);
        }
    }

    public final void onAdViewDestroy() {
        BiddingNativeManager biddingNativeManager = this.u;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.removeAllViews();
        this.destroy();
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            BiddingFloatingIrregularAnimationView$e biddingFloatingIrregularAnimationView$e = new BiddingFloatingIrregularAnimationView$e(this);
            recyclerView.addOnScrollListener(biddingFloatingIrregularAnimationView$e);
        }
    }
}

