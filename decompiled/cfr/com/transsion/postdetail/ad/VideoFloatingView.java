/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.blankj.utilcode.util.a0;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo$Image;
import com.hisavana.mediation.ad.TIconView;
import com.hisavana.mediation.ad.TMediaView;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.postdetail.ad.VideoFloatingView$a;
import com.transsion.postdetail.ad.VideoFloatingView$addToParent$1$1;
import com.transsion.postdetail.ad.VideoFloatingView$loadAd$1;
import com.transsion.postdetail.ad.w;
import com.transsion.postdetail.ad.x;
import com.transsion.postdetail.ad.y;
import com.transsion.wrapperad.R$id;
import cy.b;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import ti.q;

public final class VideoFloatingView
extends FrameLayout {
    private final String a;
    private WeakReference b;
    private final ImageView c;
    private Function0 d;
    private LifecycleCoroutineScope e;
    private t1 f;
    private final Lazy g;
    private final NativeWrapperAdView h;
    private r i;
    private BiddingIntermediateMaterialBean j;
    private BiddingNativeManager k;
    private final VideoFloatingView$a l;

    public VideoFloatingView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public VideoFloatingView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.a = "VideoFloatingNativeScene";
        this.c = object2 = new ImageView((Context)object);
        object2 = new w(this);
        this.g = object2 = LazyKt.b((Function0)object2);
        this.h = object2 = new NativeWrapperAdView((Context)object, null, 2, null);
        this.l = object = new VideoFloatingView$a(this);
        int n8 = -1;
        object = new FrameLayout.LayoutParams(n8, n8);
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        this.d();
    }

    public /* synthetic */ VideoFloatingView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ long a(VideoFloatingView videoFloatingView) {
        return VideoFloatingView.i(videoFloatingView);
    }

    public static final /* synthetic */ void access$destroy(VideoFloatingView videoFloatingView) {
        videoFloatingView.g();
    }

    public static final /* synthetic */ BiddingNativeManager access$getAdManager$p(VideoFloatingView videoFloatingView) {
        return videoFloatingView.k;
    }

    public static final /* synthetic */ long access$getDisplayDuration(VideoFloatingView videoFloatingView) {
        return videoFloatingView.getDisplayDuration();
    }

    public static final /* synthetic */ void access$setMMaxEcpmObject$p(VideoFloatingView videoFloatingView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        videoFloatingView.j = biddingIntermediateMaterialBean;
    }

    public static final /* synthetic */ void access$showAd(VideoFloatingView videoFloatingView) {
        videoFloatingView.k();
    }

    public static /* synthetic */ void b(VideoFloatingView videoFloatingView, View view) {
        VideoFloatingView.e(videoFloatingView, view);
    }

    public static /* synthetic */ void c(VideoFloatingView videoFloatingView) {
        VideoFloatingView.l(videoFloatingView);
    }

    private final void d() {
        Object object = this.c;
        int n8 = R$mipmap.ad_irregular_close;
        ((ImageView)object).setImageResource(n8);
        float f9 = 16.0f;
        int n9 = a0.a(f9);
        n8 = a0.a(f9);
        object = new FrameLayout.LayoutParams(n9, n8);
        ((FrameLayout.LayoutParams)object).gravity = 8388661;
        this.c.setVisibility(8);
        Object object2 = this.c;
        Object object3 = new y(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = q.a;
        object3 = this.c;
        ((q)object2).a((View)object3);
        object2 = this.c;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
    }

    private static final void e(VideoFloatingView videoFloatingView, View view) {
        videoFloatingView.g();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void f() {
        Throwable throwable2;
        block6: {
            float f9;
            int n8;
            Object object;
            Object object2;
            block5: {
                try {
                    object2 = Result.Companion;
                    object2 = q.a;
                    ((q)object2).a(this);
                    int n9 = 1117782016;
                    float f10 = 80.0f;
                    n9 = a0.a(f10);
                    object = new ConstraintLayout$b(n9, n9);
                    n8 = 0;
                    f9 = 0.0f;
                    ((ConstraintLayout$b)object).v = 0;
                    ((ConstraintLayout$b)object).l = 0;
                    n8 = 1101004800;
                    f9 = 20.0f;
                    n8 = a0.a(f9);
                    ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n8);
                    ((ViewGroup.MarginLayoutParams)object).bottomMargin = n9;
                    this.setLayoutParams((ViewGroup.LayoutParams)object);
                    object2 = this.b;
                    if (object2 == null) break block5;
                    object2 = ((Reference)object2).get();
                    if ((object2 = (ConstraintLayout)object2) == null) break block5;
                    ((ViewGroup)object2).addView(this);
                }
                catch (Throwable throwable2) {
                    break block6;
                }
            }
            if ((object2 = this.d) != null) {
                object2.invoke();
            }
            object2 = this.f;
            object = null;
            if (object2 != null) {
                n8 = 1;
                f9 = Float.MIN_VALUE;
                t1$a.b((t1)object2, null, n8, null);
            }
            if ((object2 = this.e) != null) {
                VideoFloatingView$addToParent$1$1 videoFloatingView$addToParent$1$1 = new VideoFloatingView$addToParent$1$1(this, null);
                int n10 = 3;
                n8 = 0;
                f9 = 0.0f;
                object = object2;
                object = kotlinx.coroutines.i.d((n0)object2, null, null, videoFloatingView$addToParent$1$1, n10, null);
            }
            this.f = object;
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    private final void g() {
        t1 t12 = this.f;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.b = null;
        this.h();
        jg.c.g(this.c);
        jg.c.g(this);
        this.j = null;
        this.removeAllViews();
        q.a.a(this);
    }

    private final long getDisplayDuration() {
        return ((Number)this.g.getValue()).longValue();
    }

    private final void h() {
        BiddingNativeManager biddingNativeManager = this.k;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.k = null;
    }

    private static final long i(VideoFloatingView object) {
        a a9 = com.transsion.ad.scene.a.a;
        object = ((VideoFloatingView)object).a;
        return (long)RangesKt.f(a9.k((String)object), 30) * 1000L;
    }

    private final void j() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        BiddingNativeManager biddingNativeManager;
        this.h();
        this.k = biddingNativeManager = new BiddingNativeManager();
        Object object = this.a;
        biddingNativeManager.O0((String)object);
        biddingNativeManager = this.k;
        if (biddingNativeManager != null) {
            object = this.l;
            biddingNativeManager.N0((di.a)object);
        }
        if ((lifecycleCoroutineScope = this.e) != null) {
            i0 i02 = y0.b();
            biddingNativeManager = null;
            VideoFloatingView$loadAd$1 videoFloatingView$loadAd$1 = new VideoFloatingView$loadAd$1(this, null);
            int n8 = 2;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, i02, null, videoFloatingView$loadAd$1, n8, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void k() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        void var2_4;
        Object object4;
        block14: {
            block15: {
                object4 = this.k;
                if (object4 != null) {
                    boolean n9 = ((BiddingNativeManager)object4).U0();
                } else {
                    boolean bl = false;
                    object4 = null;
                }
                if (var2_4 == false) break block14;
                object3 = this.j;
                object2 = null;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null) {
                    object3 = ((TAdNativeInfo)object3).getIcon();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 == null) break block15;
                object3 = this.j;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null && (object3 = ((TAdNativeInfo)object3).getIcon()) != null) {
                    object2 = ((TAdNativeInfo$Image)object3).getUrl();
                }
                if (object2 != null) break block14;
            }
            this.g();
            return;
        }
        if ((object3 = this.i) == null) {
            object3 = cy.b.a;
            object2 = this.getContext();
            Intrinsics.g(object2, "getContext(...)");
            object = this.a;
            this.i = object3 = ((b)object3).a((Context)object2, (String)object);
        }
        object3 = this.h;
        object2 = this.k;
        object = this.i;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.j;
        ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object2, (r)object, biddingIntermediateMaterialBean);
        if (var2_4 != false) {
            object4 = this.h;
            n8 = R$id.ad_media;
            if ((object4 = (TMediaView)((View)object4).findViewById(n8)) != null) {
                jg.c.g((View)object4);
            }
        } else {
            object4 = this.h;
            n8 = R$id.ad_icon;
            if ((object4 = (TIconView)((View)object4).findViewById(n8)) != null) {
                jg.c.g((View)object4);
            }
        }
        object4 = com.transsion.ad.scene.a.a;
        object3 = this.a;
        int n9 = ((a)object4).e((String)object3);
        object3 = this.c;
        object2 = new x(this);
        long l8 = (long)n9 * 1000L;
        ((View)object3).postDelayed((Runnable)object2, l8);
        this.f();
    }

    private static final void l(VideoFloatingView videoFloatingView) {
        videoFloatingView.c.setVisibility(0);
    }

    public final void hide() {
        this.g();
    }

    public final void show(LifecycleCoroutineScope object, ConstraintLayout constraintLayout, Function0 function0) {
        String string2 = "parentView";
        Intrinsics.h(constraintLayout, string2);
        this.e = object;
        object = new WeakReference(constraintLayout);
        this.b = object;
        this.d = function0;
        object = this.j;
        if (object != null) {
            this.k();
            return;
        }
        this.j();
    }
}

