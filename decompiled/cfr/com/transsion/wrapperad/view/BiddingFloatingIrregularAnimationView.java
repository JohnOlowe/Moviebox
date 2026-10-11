/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo$Image;
import com.hisavana.mediation.ad.TIconView;
import com.hisavana.mediation.ad.TMediaView;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView$a;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView$b;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView$loadAd$1;
import com.transsion.wrapperad.view.a;
import com.transsion.wrapperad.view.b;
import com.transsion.wrapperad.view.c;
import com.transsion.wrapperad.view.d;
import com.transsion.wrapperad.view.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;
import ti.q;

public final class BiddingFloatingIrregularAnimationView
extends FrameLayout {
    private final String a;
    private final NativeWrapperAdView b;
    private r c;
    private BiddingIntermediateMaterialBean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private float h;
    private final ImageView i;
    private BiddingNativeManager j;
    private long k;
    private final Lazy l;
    private final BiddingFloatingIrregularAnimationView$a m;

    public BiddingFloatingIrregularAnimationView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingFloatingIrregularAnimationView(Context object, AttributeSet object2) {
        boolean bl;
        ImageView imageView;
        boolean bl2;
        NativeWrapperAdView nativeWrapperAdView;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.a = object2 = "TabDownloadIrregularFloatingScene";
        int n8 = 2;
        this.b = nativeWrapperAdView = new NativeWrapperAdView((Context)object, null, n8, null);
        this.f = bl2 = true;
        this.g = bl2;
        this.i = imageView = new ImageView((Context)object);
        object = new c(this);
        this.l = object = LazyKt.b((Function0)object);
        this.m = object = new BiddingFloatingIrregularAnimationView$a(this);
        this.f = bl = com.transsion.ad.scene.c.b(com.transsion.ad.scene.c.a, (String)object2, false, n8, null);
        this.g = bl = TextUtils.isEmpty(com.transsion.ad.scene.a.a.h((String)object2));
        int n9 = -1;
        object = new FrameLayout.LayoutParams(n9, n9);
        this.addView((View)nativeWrapperAdView, (ViewGroup.LayoutParams)object);
        this.f();
        this.l();
    }

    public /* synthetic */ BiddingFloatingIrregularAnimationView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ int a(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        return BiddingFloatingIrregularAnimationView.p(biddingFloatingIrregularAnimationView);
    }

    public static final /* synthetic */ BiddingNativeManager access$getAdManager$p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        return biddingFloatingIrregularAnimationView.j;
    }

    public static final /* synthetic */ void access$hideAdView(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        biddingFloatingIrregularAnimationView.o();
    }

    public static final /* synthetic */ void access$setLastRefreshTime$p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, long l8) {
        biddingFloatingIrregularAnimationView.k = l8;
    }

    public static final /* synthetic */ void access$setMMaxEcpmObject$p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        biddingFloatingIrregularAnimationView.d = biddingIntermediateMaterialBean;
    }

    public static /* synthetic */ void b(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f9) {
        BiddingFloatingIrregularAnimationView.i(biddingFloatingIrregularAnimationView, f9);
    }

    public static /* synthetic */ void c(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        BiddingFloatingIrregularAnimationView.g(biddingFloatingIrregularAnimationView, view);
    }

    public static /* synthetic */ void d(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f9) {
        BiddingFloatingIrregularAnimationView.k(biddingFloatingIrregularAnimationView, f9);
    }

    public static /* synthetic */ void e(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        BiddingFloatingIrregularAnimationView.m(biddingFloatingIrregularAnimationView);
    }

    private final void f() {
        Object object = this.i;
        int n8 = R$mipmap.ad_irregular_close;
        ((ImageView)object).setImageResource(n8);
        float f9 = 16.0f;
        int n9 = a0.a(f9);
        n8 = a0.a(f9);
        object = new FrameLayout.LayoutParams(n9, n8);
        ((FrameLayout.LayoutParams)object).gravity = 8388661;
        this.i.setVisibility(8);
        Object object2 = this.i;
        Object object3 = new d(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = q.a;
        object3 = this.i;
        ((q)object2).a((View)object3);
        object2 = this.i;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
    }

    private static final void g(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        biddingFloatingIrregularAnimationView.h();
        biddingFloatingIrregularAnimationView.k = 0L;
    }

    private final int getLoadInterval() {
        return ((Number)this.l.getValue()).intValue();
    }

    private final void h() {
        float f9;
        int n8;
        Object object = this.getLayoutParams();
        boolean bl = object instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object = (ViewGroup.MarginLayoutParams)object;
        } else {
            n8 = 0;
            f9 = 0.0f;
            object = null;
        }
        if (object != null) {
            n8 = ((ViewGroup.MarginLayoutParams)object).getMarginEnd();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object = null;
        }
        float f10 = this.getWidth();
        f9 = n8;
        object = this.animate().translationX(f10 += f9).setDuration(300L);
        e e9 = new e(this, f10);
        ((ViewPropertyAnimator)object).withEndAction(e9).start();
    }

    private static final void i(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f9) {
        biddingFloatingIrregularAnimationView.h = f9;
        biddingFloatingIrregularAnimationView.destroy();
    }

    private final void j() {
        float f9 = (float)(this.getWidth() * 4) / 5.0f;
        ViewPropertyAnimator viewPropertyAnimator = this.animate().translationX(f9).setDuration(300L);
        a a9 = new a(this, f9);
        viewPropertyAnimator.withEndAction(a9).start();
        this.e = true;
        this.setAlpha(0.4f);
    }

    private static final void k(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f9) {
        biddingFloatingIrregularAnimationView.h = f9;
    }

    private final void l() {
        ViewPropertyAnimator viewPropertyAnimator = this.animate().translationX(0.0f).setDuration(300L);
        b b9 = new b(this);
        viewPropertyAnimator.withEndAction(b9).start();
        this.e = false;
        this.setAlpha(1.0f);
    }

    private static final void m(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        biddingFloatingIrregularAnimationView.h = 0.0f;
    }

    private final void n() {
        BiddingNativeManager biddingNativeManager = this.j;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.j = null;
    }

    private final void o() {
        this.d = null;
        int n8 = 8;
        this.setVisibility(n8);
        this.i.setVisibility(n8);
    }

    private static final int p(BiddingFloatingIrregularAnimationView object) {
        com.transsion.ad.scene.a a9 = com.transsion.ad.scene.a.a;
        object = ((BiddingFloatingIrregularAnimationView)object).a;
        return a9.n((String)object) * 1000;
    }

    public final void changeState(boolean bl) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.d;
        if (biddingIntermediateMaterialBean == null) {
            return;
        }
        boolean bl2 = this.e;
        if (bl == bl2) {
            return;
        }
        if (bl) {
            this.j();
        } else {
            this.l();
        }
    }

    public final void destroy() {
        this.n();
        this.o();
        this.e = true;
    }

    public final void loadAd() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Object object;
        int n8 = this.f;
        if ((n8 != 0 || (n8 = this.g) != 0) && (object = this.d) != null) {
            return;
        }
        long l8 = System.currentTimeMillis();
        long l9 = this.k;
        int n9 = this.getLoadInterval();
        long l10 = (l8 -= l9) - (l9 = (long)n9);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 < 0) {
            a$a.f(lg.a.a, "Floating", "--> The refresh interval has not arrived", false, 4, null);
            return;
        }
        this.k = l8 = System.currentTimeMillis();
        this.n();
        this.j = object = new BiddingNativeManager();
        Object object2 = this.a;
        ((AbsAdBidding)object).O0((String)object2);
        object = this.j;
        if (object != null) {
            object2 = this.m;
            ((AbsAdBidding)object).N0((di.a)object2);
        }
        object = this.getContext();
        boolean bl = object instanceof AppCompatActivity;
        n9 = 0;
        if (bl) {
            object = (AppCompatActivity)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (lifecycleCoroutineScope = v.a((u)object)) != null) {
            BiddingFloatingIrregularAnimationView$loadAd$1 biddingFloatingIrregularAnimationView$loadAd$1 = new BiddingFloatingIrregularAnimationView$loadAd$1(this, null);
            int n10 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, biddingFloatingIrregularAnimationView$loadAd$1, n10, null);
        }
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            BiddingFloatingIrregularAnimationView$b biddingFloatingIrregularAnimationView$b = new BiddingFloatingIrregularAnimationView$b(this);
            recyclerView.addOnScrollListener(biddingFloatingIrregularAnimationView$b);
        }
    }

    public final void showAd() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        boolean bl;
        Object object4;
        block15: {
            block16: {
                object4 = this.j;
                if (object4 != null) {
                    bl = ((BiddingNativeManager)object4).U0();
                } else {
                    bl = false;
                    object4 = null;
                }
                if (!bl) break block15;
                object3 = this.d;
                object2 = null;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null) {
                    object3 = ((TAdNativeInfo)object3).getIcon();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 == null) break block16;
                object3 = this.d;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null && (object3 = ((TAdNativeInfo)object3).getIcon()) != null) {
                    object2 = ((TAdNativeInfo$Image)object3).getUrl();
                }
                if (object2 != null) break block15;
            }
            this.o();
            return;
        }
        if ((object3 = this.c) == null) {
            object3 = cy.b.a;
            object2 = this.getContext();
            Intrinsics.g(object2, "getContext(...)");
            object = this.a;
            this.c = object3 = ((cy.b)object3).a((Context)object2, (String)object);
        }
        object3 = this.b;
        object2 = this.j;
        object = this.c;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.d;
        ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object2, (r)object, biddingIntermediateMaterialBean);
        if (bl) {
            object4 = this.b;
            n8 = R$id.ad_media;
            if ((object4 = (TMediaView)((View)object4).findViewById(n8)) != null) {
                jg.c.g((View)object4);
            }
        } else {
            object4 = this.b;
            n8 = R$id.ad_icon;
            if ((object4 = (TIconView)((View)object4).findViewById(n8)) != null) {
                jg.c.g((View)object4);
            }
        }
        object4 = this.i;
        ((ImageView)object4).setVisibility(0);
        this.setVisibility(0);
        bl = this.e;
        if (bl) {
            this.l();
        }
    }
}

