/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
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
import com.transsion.ad.scene.a;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.view.BiddingFloatingIrregularView$a;
import com.transsion.wrapperad.view.BiddingFloatingIrregularView$loadAd$1;
import com.transsion.wrapperad.view.f;
import com.transsion.wrapperad.view.g;
import com.transsion.wrapperad.view.h;
import cy.b;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;
import ti.q;

public final class BiddingFloatingIrregularView
extends FrameLayout {
    private final String a;
    private final NativeWrapperAdView b;
    private r c;
    private BiddingIntermediateMaterialBean d;
    private boolean e;
    private boolean f;
    private final ImageView g;
    private BiddingNativeManager h;
    private long i;
    private final Lazy j;
    private final BiddingFloatingIrregularView$a k;

    public BiddingFloatingIrregularView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingFloatingIrregularView(Context object, AttributeSet object2) {
        boolean bl;
        ImageView imageView;
        boolean bl2;
        NativeWrapperAdView nativeWrapperAdView;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.a = object2 = "TrendingFloatIrregularAd";
        int n8 = 2;
        this.b = nativeWrapperAdView = new NativeWrapperAdView((Context)object, null, n8, null);
        this.e = bl2 = true;
        this.f = bl2;
        this.g = imageView = new ImageView((Context)object);
        object = new f(this);
        this.j = object = LazyKt.b((Function0)object);
        this.k = object = new BiddingFloatingIrregularView$a(this);
        this.e = bl = com.transsion.ad.scene.c.b(com.transsion.ad.scene.c.a, (String)object2, false, n8, null);
        this.f = bl = TextUtils.isEmpty(com.transsion.ad.scene.a.a.h((String)object2));
        int n9 = -1;
        object = new FrameLayout.LayoutParams(n9, n9);
        this.addView((View)nativeWrapperAdView, (ViewGroup.LayoutParams)object);
        this.d();
    }

    public /* synthetic */ BiddingFloatingIrregularView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        BiddingFloatingIrregularView.i(biddingFloatingIrregularView);
    }

    public static final /* synthetic */ BiddingNativeManager access$getAdManager$p(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        return biddingFloatingIrregularView.h;
    }

    public static final /* synthetic */ void access$hideAdView(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        biddingFloatingIrregularView.g();
    }

    public static final /* synthetic */ void access$setLastRefreshTime$p(BiddingFloatingIrregularView biddingFloatingIrregularView, long l8) {
        biddingFloatingIrregularView.i = l8;
    }

    public static final /* synthetic */ void access$setMMaxEcpmObject$p(BiddingFloatingIrregularView biddingFloatingIrregularView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        biddingFloatingIrregularView.d = biddingIntermediateMaterialBean;
    }

    public static /* synthetic */ void b(BiddingFloatingIrregularView biddingFloatingIrregularView, View view) {
        BiddingFloatingIrregularView.e(biddingFloatingIrregularView, view);
    }

    public static /* synthetic */ int c(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        return BiddingFloatingIrregularView.h(biddingFloatingIrregularView);
    }

    private final void d() {
        Object object = this.g;
        int n8 = R$mipmap.ad_irregular_close;
        ((ImageView)object).setImageResource(n8);
        float f9 = 16.0f;
        int n9 = a0.a(f9);
        n8 = a0.a(f9);
        object = new FrameLayout.LayoutParams(n9, n8);
        ((FrameLayout.LayoutParams)object).gravity = 8388661;
        this.g.setVisibility(8);
        Object object2 = this.g;
        Object object3 = new h(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = q.a;
        object3 = this.g;
        ((q)object2).a((View)object3);
        object2 = this.g;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
    }

    private static final void e(BiddingFloatingIrregularView biddingFloatingIrregularView, View view) {
        biddingFloatingIrregularView.destroy();
        biddingFloatingIrregularView.i = 0L;
    }

    private final void f() {
        BiddingNativeManager biddingNativeManager = this.h;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.h = null;
    }

    private final void g() {
        this.d = null;
        int n8 = 8;
        this.setVisibility(n8);
        this.g.setVisibility(n8);
    }

    private final int getLoadInterval() {
        return ((Number)this.j.getValue()).intValue();
    }

    private static final int h(BiddingFloatingIrregularView object) {
        a a9 = com.transsion.ad.scene.a.a;
        object = ((BiddingFloatingIrregularView)object).a;
        return a9.n((String)object) * 1000;
    }

    private static final void i(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        biddingFloatingIrregularView.g.setVisibility(0);
    }

    public final void destroy() {
        this.f();
        this.g();
    }

    public final void loadAd() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Object object;
        int n8 = this.e;
        if ((n8 != 0 || (n8 = this.f) != 0) && (object = this.d) != null) {
            return;
        }
        long l8 = System.currentTimeMillis();
        long l9 = this.i;
        int n9 = this.getLoadInterval();
        long l10 = (l8 -= l9) - (l9 = (long)n9);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 < 0) {
            a$a.f(lg.a.a, "Floating", "--> The refresh interval has not arrived", false, 4, null);
            return;
        }
        this.i = l8 = System.currentTimeMillis();
        this.f();
        this.h = object = new BiddingNativeManager();
        Object object2 = this.a;
        ((AbsAdBidding)object).O0((String)object2);
        object = this.h;
        if (object != null) {
            object2 = this.k;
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
            BiddingFloatingIrregularView$loadAd$1 biddingFloatingIrregularView$loadAd$1 = new BiddingFloatingIrregularView$loadAd$1(this, null);
            int n10 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, biddingFloatingIrregularView$loadAd$1, n10, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void showAd() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        void var2_4;
        Object object4;
        block14: {
            block15: {
                object4 = this.h;
                if (object4 != null) {
                    boolean n9 = ((BiddingNativeManager)object4).U0();
                } else {
                    boolean bl = false;
                    object4 = null;
                }
                if (var2_4 == false) break block14;
                object3 = this.d;
                object2 = null;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null) {
                    object3 = ((TAdNativeInfo)object3).getIcon();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 == null) break block15;
                object3 = this.d;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null && (object3 = ((TAdNativeInfo)object3).getIcon()) != null) {
                    object2 = ((TAdNativeInfo$Image)object3).getUrl();
                }
                if (object2 != null) break block14;
            }
            this.g();
            return;
        }
        if ((object3 = this.c) == null) {
            object3 = cy.b.a;
            object2 = this.getContext();
            Intrinsics.g(object2, "getContext(...)");
            object = this.a;
            this.c = object3 = ((b)object3).a((Context)object2, (String)object);
        }
        object3 = this.b;
        object2 = this.h;
        object = this.c;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.d;
        ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object2, (r)object, biddingIntermediateMaterialBean);
        if (var2_4 != false) {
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
        object4 = com.transsion.ad.scene.a.a;
        object3 = this.a;
        int n9 = ((a)object4).e((String)object3);
        object3 = this.g;
        object2 = new g(this);
        long l8 = (long)n9 * 1000L;
        ((View)object3).postDelayed((Runnable)object2, l8);
        this.setVisibility(0);
    }
}

