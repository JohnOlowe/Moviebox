/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.strategy.r;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$1;
import com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$2$1;
import com.transsion.wrapperad.view.NativeSlideshowView$loadTopAd$1;
import com.transsion.wrapperad.view.NativeSlideshowView$loadTopAd$2$1;
import com.transsion.wrapperad.view.k;
import com.transsion.wrapperad.view.l;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class NativeSlideshowView
extends FrameLayout {
    private String a;
    private View b;
    private Map c;
    private BiddingNativeManager d;
    private BiddingNativeManager e;
    private final Handler f;
    private long g;
    private final Function0 h;
    private NativeWrapperAdView i;
    private NativeWrapperAdView j;

    public NativeSlideshowView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public NativeSlideshowView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public NativeSlideshowView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        Looper looper = Looper.getMainLooper();
        this.f = object2 = new Handler(looper);
        this.g = 1L;
        this.h = object2 = new k(this);
        object = LayoutInflater.from((Context)object);
        int n9 = R$layout.view_native_slideshow_layout;
        object = ((LayoutInflater)object).inflate(n9, (ViewGroup)this, false);
        n9 = R$id.vTop;
        this.j = object2 = (NativeWrapperAdView)((View)object).findViewById(n9);
        n9 = R$id.vBottom;
        this.i = object2 = (NativeWrapperAdView)((View)object).findViewById(n9);
        this.addView((View)object);
    }

    public /* synthetic */ NativeSlideshowView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ Unit a(NativeSlideshowView nativeSlideshowView) {
        return NativeSlideshowView.h(nativeSlideshowView);
    }

    public static final /* synthetic */ BiddingNativeManager access$getBottomNative$p(NativeSlideshowView nativeSlideshowView) {
        return nativeSlideshowView.e;
    }

    public static final /* synthetic */ Handler access$getMHandler$p(NativeSlideshowView nativeSlideshowView) {
        return nativeSlideshowView.f;
    }

    public static final /* synthetic */ BiddingNativeManager access$getTopNative$p(NativeSlideshowView nativeSlideshowView) {
        return nativeSlideshowView.d;
    }

    public static final /* synthetic */ NativeWrapperAdView access$getVBottom$p(NativeSlideshowView nativeSlideshowView) {
        return nativeSlideshowView.i;
    }

    public static final /* synthetic */ NativeWrapperAdView access$getVTop$p(NativeSlideshowView nativeSlideshowView) {
        return nativeSlideshowView.j;
    }

    public static final /* synthetic */ void access$postDelayedLoadAd(NativeSlideshowView nativeSlideshowView, boolean bl) {
        nativeSlideshowView.i(bl);
    }

    public static final /* synthetic */ void access$setBottomNative$p(NativeSlideshowView nativeSlideshowView, BiddingNativeManager biddingNativeManager) {
        nativeSlideshowView.e = biddingNativeManager;
    }

    public static final /* synthetic */ void access$setTopNative$p(NativeSlideshowView nativeSlideshowView, BiddingNativeManager biddingNativeManager) {
        nativeSlideshowView.d = biddingNativeManager;
    }

    public static /* synthetic */ void b(Function0 function0) {
        NativeSlideshowView.k(function0);
    }

    private final long c(boolean bl) {
        long l8;
        long l9 = 1L;
        this.g = bl ? (l8 = this.g + l9) : l9;
        a a9 = com.transsion.ad.scene.a.a;
        String string2 = this.getSceneId();
        l9 = a9.n(string2) * 1000;
        l8 = this.g;
        l8 *= l8;
        return l9 * l8;
    }

    private final void d() {
        boolean bl;
        Object object = this.e;
        if (object == null) {
            this.e = object = new BiddingNativeManager();
            Object object2 = this.getSceneId();
            ((AbsAdBidding)object).O0((String)object2);
            object = this.d;
            if (object != null) {
                object2 = this.getCtxMap();
                ((AbsAdBidding)object).M0((Map)object2);
            }
            if ((object = this.e) != null) {
                object2 = new NativeSlideshowView$loadBottomAd$1(this);
                ((AbsAdBidding)object).N0((di.a)object2);
            }
        }
        if ((object = (bl = (object = this.getContext()) instanceof AppCompatActivity) ? (AppCompatActivity)object : null) != null) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object);
            NativeSlideshowView$loadBottomAd$2$1 nativeSlideshowView$loadBottomAd$2$1 = new NativeSlideshowView$loadBottomAd$2$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, nativeSlideshowView$loadBottomAd$2$1, n8, null);
        }
    }

    private final void e(boolean n8) {
        r r8 = r.a;
        int n9 = r8.j(this);
        if (n9 == 0 && n8 == 0) {
            NativeSlideshowView.j(this, false, 1, null);
            return;
        }
        NativeWrapperAdView nativeWrapperAdView = this.j;
        if (nativeWrapperAdView != null && (n8 = nativeWrapperAdView.getVisibility()) == (n9 = 8)) {
            this.g();
        } else {
            this.d();
        }
    }

    static /* synthetic */ void f(NativeSlideshowView nativeSlideshowView, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        nativeSlideshowView.e(bl);
    }

    private final void g() {
        boolean bl;
        Object object = this.d;
        if (object == null) {
            this.d = object = new BiddingNativeManager();
            Object object2 = this.getSceneId();
            ((AbsAdBidding)object).O0((String)object2);
            object = this.d;
            if (object != null) {
                object2 = this.getCtxMap();
                ((AbsAdBidding)object).M0((Map)object2);
            }
            if ((object = this.d) != null) {
                object2 = new NativeSlideshowView$loadTopAd$1(this);
                ((AbsAdBidding)object).N0((di.a)object2);
            }
        }
        if ((object = (bl = (object = this.getContext()) instanceof AppCompatActivity) ? (AppCompatActivity)object : null) != null) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object);
            NativeSlideshowView$loadTopAd$2$1 nativeSlideshowView$loadTopAd$2$1 = new NativeSlideshowView$loadTopAd$2$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, nativeSlideshowView$loadTopAd$2$1, n8, null);
        }
    }

    private final String getClassTag() {
        String string2 = NativeSlideshowView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private static final Unit h(NativeSlideshowView nativeSlideshowView) {
        NativeSlideshowView.f(nativeSlideshowView, false, 1, null);
        return Unit.a;
    }

    private final void i(boolean bl) {
        Handler handler = this.f;
        Function0 function0 = this.h;
        l l8 = new l(function0);
        long l9 = this.c(bl);
        handler.postDelayed(l8, l9);
    }

    static /* synthetic */ void j(NativeSlideshowView nativeSlideshowView, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        nativeSlideshowView.i(bl);
    }

    private static final void k(Function0 function0) {
        function0.invoke();
    }

    public final void affirm() {
    }

    public final void destroy() {
        BiddingNativeManager biddingNativeManager = this.d;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        if ((biddingNativeManager = this.e) != null) {
            biddingNativeManager.V();
        }
        this.f.removeCallbacksAndMessages(null);
    }

    public final Map getCtxMap() {
        Map map2 = this.c;
        if (map2 == null) {
            map2 = MapsKt.h();
        }
        return map2;
    }

    public final View getReferenceView() {
        return this.b;
    }

    public final String getSceneId() {
        return this.a;
    }

    public final void initAd() {
        this.e(true);
    }

    public final void setCtxMap(Map map2) {
        this.c = map2;
    }

    public final void setReferenceView(View view) {
        this.b = view;
    }

    public final void setSceneId(String string2) {
        this.a = string2;
    }
}

