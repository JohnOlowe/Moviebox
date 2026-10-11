/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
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
import com.blankj.utilcode.util.y;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.ScrollDetectFrameLayout$ScrollDirection;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.view.DownloadTopIrregularView$a;
import com.transsion.wrapperad.view.DownloadTopIrregularView$loadAd$1;
import com.transsion.wrapperad.view.DownloadTopIrregularView$onScroll$1;
import com.transsion.wrapperad.view.DownloadTopIrregularView$onScroll$2;
import com.transsion.wrapperad.view.j;
import cy.b;
import di.a;
import jg.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import ti.q;

public final class DownloadTopIrregularView
extends FrameLayout {
    private t1 a;
    private final ImageView b;
    private ViewGroup c;
    private ScrollDetectFrameLayout$ScrollDirection d;
    private LifecycleCoroutineScope e;
    private final NativeWrapperAdView f;
    private r g;
    private BiddingIntermediateMaterialBean h;
    private BiddingNativeManager i;
    private final DownloadTopIrregularView$a j;

    public DownloadTopIrregularView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public DownloadTopIrregularView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.b = object2 = new ImageView((Context)object);
        this.f = object2 = new NativeWrapperAdView((Context)object, null, 2, null);
        this.j = object = new DownloadTopIrregularView$a(this);
    }

    public /* synthetic */ DownloadTopIrregularView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(DownloadTopIrregularView downloadTopIrregularView, View view) {
        DownloadTopIrregularView.c(downloadTopIrregularView, view);
    }

    public static final /* synthetic */ BiddingNativeManager access$getAdManager$p(DownloadTopIrregularView downloadTopIrregularView) {
        return downloadTopIrregularView.i;
    }

    public static final /* synthetic */ ImageView access$getCloseImg$p(DownloadTopIrregularView downloadTopIrregularView) {
        return downloadTopIrregularView.b;
    }

    public static final /* synthetic */ ViewGroup access$getMGeminiViewGroup$p(DownloadTopIrregularView downloadTopIrregularView) {
        return downloadTopIrregularView.c;
    }

    public static final /* synthetic */ NativeWrapperAdView access$getNativeWrapperAdView$p(DownloadTopIrregularView downloadTopIrregularView) {
        return downloadTopIrregularView.f;
    }

    public static final /* synthetic */ void access$setDefaultHeight(DownloadTopIrregularView downloadTopIrregularView) {
        downloadTopIrregularView.f();
    }

    public static final /* synthetic */ void access$setMMaxEcpmObject$p(DownloadTopIrregularView downloadTopIrregularView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        downloadTopIrregularView.h = biddingIntermediateMaterialBean;
    }

    private final void b() {
        Object object = q.a;
        Object object2 = this.f;
        ((q)object).a((View)object2);
        object2 = this.f;
        this.addView((View)object2);
        object2 = this.b;
        int n8 = R$mipmap.ad_irregular_close;
        ((ImageView)object2).setImageResource(n8);
        float f9 = 20.0f;
        int n9 = a0.a(f9);
        n8 = a0.a(f9);
        object2 = new FrameLayout.LayoutParams(n9, n8);
        ((FrameLayout.LayoutParams)object2).gravity = 8388629;
        n8 = a0.a(12.0f);
        ((ViewGroup.MarginLayoutParams)object2).setMarginEnd(n8);
        ImageView imageView = this.b;
        j j8 = new j(this);
        imageView.setOnClickListener(j8);
        imageView = this.b;
        ((q)object).a(imageView);
        object = this.b;
        this.addView((View)object, (ViewGroup.LayoutParams)object2);
    }

    private static final void c(DownloadTopIrregularView downloadTopIrregularView, View view) {
        downloadTopIrregularView.destroy();
    }

    private final void d() {
        BiddingNativeManager biddingNativeManager = this.i;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.i = null;
    }

    private final void e() {
        Object object = this.getContext();
        int n8 = ImmersionBar.getStatusBarHeight((Context)object);
        Object object2 = this.c;
        Object object3 = null;
        boolean bl = (object2 = object2 != null ? ((View)object2).getLayoutParams() : null) instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object3 = object2;
            object3 = (ViewGroup.MarginLayoutParams)object2;
        }
        if (object3 != null) {
            ((ViewGroup.MarginLayoutParams)object3).topMargin = n8;
            object = this.c;
            if (object != null) {
                ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
            }
        }
    }

    private final void f() {
        int n8 = y.e() * 3 / 10;
        Object object = new FrameLayout.LayoutParams(-1, n8);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
        jg.c.k(this.f);
        object = this.c;
        Object object2 = null;
        object = object != null ? ((View)object).getLayoutParams() : null;
        boolean bl = object instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object2 = object;
            object2 = (ViewGroup.MarginLayoutParams)object;
        }
        if (object2 != null) {
            ((ViewGroup.MarginLayoutParams)object2).topMargin = n8;
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setLayoutParams((ViewGroup.LayoutParams)object2);
            }
        }
    }

    public final void destroy() {
        this.d();
        this.h = null;
        this.removeAllViews();
        this.e();
    }

    public final void loadAd() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        boolean bl;
        Object object = this.h;
        if (object != null) {
            return;
        }
        object = this.i;
        if (object == null) {
            this.i = object = new BiddingNativeManager();
            Object object2 = "TabDownloadTopIrregularScene";
            ((AbsAdBidding)object).O0((String)object2);
            object = this.i;
            if (object != null) {
                object2 = this.j;
                ((AbsAdBidding)object).N0((a)object2);
            }
            this.b();
        }
        if ((object = (bl = (object = this.getContext()) instanceof AppCompatActivity) ? (AppCompatActivity)object : null) != null && (lifecycleCoroutineScope = v.a((u)object)) != null) {
            DownloadTopIrregularView$loadAd$1 downloadTopIrregularView$loadAd$1 = new DownloadTopIrregularView$loadAd$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadTopIrregularView$loadAd$1, n8, null);
        }
    }

    public final void onScroll(float f9, float f10, ScrollDetectFrameLayout$ScrollDirection object) {
        int n8;
        Object object2;
        int n9;
        int n10;
        Intrinsics.h(object, "direction");
        Object object3 = this.h;
        if (object3 == null) {
            return;
        }
        object3 = this.d;
        if (object3 == object) {
            return;
        }
        this.d = object;
        object3 = this.a;
        Object object4 = null;
        if (object3 != null) {
            n10 = 1;
            t1$a.b((t1)object3, null, n10, null);
        }
        if ((object3 = this.c) != null) {
            object3 = ((View)object3).getLayoutParams();
        } else {
            n9 = 0;
            object3 = null;
        }
        n10 = object3 instanceof ViewGroup.MarginLayoutParams;
        if (n10 != 0) {
            object2 = object3 = (ViewGroup.MarginLayoutParams)object3;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 == null) {
            return;
        }
        object3 = this.getContext();
        int n11 = ImmersionBar.getStatusBarHeight((Context)object3);
        n9 = this.getHeight();
        int n12 = ((ViewGroup.MarginLayoutParams)object2).topMargin;
        if (n12 <= 0) {
            return;
        }
        Object object5 = ScrollDetectFrameLayout$ScrollDirection.UP;
        if (object == object5) {
            object3 = this.e;
            if (object3 != null) {
                DownloadTopIrregularView$onScroll$1 downloadTopIrregularView$onScroll$1;
                object5 = downloadTopIrregularView$onScroll$1;
                downloadTopIrregularView$onScroll$1 = new DownloadTopIrregularView$onScroll$1(n12, n11, this, (ViewGroup.MarginLayoutParams)object2, null);
                int n13 = 3;
                object4 = kotlinx.coroutines.i.d((n0)object3, null, null, downloadTopIrregularView$onScroll$1, n13, null);
            }
            this.a = (t1)object4;
        } else {
            object = this.e;
            if (object != null) {
                object5 = object4;
                n11 = n9;
                object4 = new DownloadTopIrregularView$onScroll$2(this, n9, n12, (ViewGroup.MarginLayoutParams)object2, null);
                n8 = 3;
                n11 = 0;
                object5 = object;
                object4 = kotlinx.coroutines.i.d((n0)object, null, null, (Function2)object4, n8, null);
            }
            this.a = (t1)object4;
        }
    }

    public final void setViewGroup(ViewGroup viewGroup, LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.h(lifecycleCoroutineScope, "lifecycleScope");
        this.c = viewGroup;
        this.e = lifecycleCoroutineScope;
        this.e();
    }

    public final void showAd() {
        Object object;
        Object object2;
        Object object3 = this.g;
        if (object3 == null) {
            object3 = cy.b.a;
            object2 = this.getContext();
            Intrinsics.g(object2, "getContext(...)");
            object = "TabDownloadTopIrregularScene";
            this.g = object3 = ((b)object3).a((Context)object2, (String)object);
        }
        object3 = this.f;
        object2 = this.i;
        object = this.g;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.h;
        ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object2, (r)object, biddingIntermediateMaterialBean);
    }
}

