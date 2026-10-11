/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.ad;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.R$color;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.search.ad.SearchHotAdContainerView;
import com.transsion.search.ad.SearchHotAdHelper$a;
import com.transsion.search.ad.SearchHotAdHelper$b;
import com.transsion.search.ad.SearchHotAdHelper$c;
import com.transsion.search.ad.SearchHotAdHelper$loadBiddingAd$1;
import com.transsion.search.ad.SearchHotAdHelper$loadHiAd$1;
import com.transsion.search.ad.a;
import com.transsion.wrapperad.R$drawable;
import com.transsion.wrapperad.R$id;
import cy.b;
import cy.s;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import y0.h;

public final class SearchHotAdHelper {
    public static final SearchHotAdHelper$a n;
    private final LifecycleCoroutineScope a;
    private BiddingSspNativeManager b;
    private List c;
    private List d;
    private BiddingNativeManager e;
    private NativeWrapperAdView f;
    private SearchHotAdContainerView g;
    private Function1 h;
    private boolean i;
    private ObjectAnimator j;
    private Runnable k;
    private final SearchHotAdHelper$c l;
    private final SearchHotAdHelper$b m;

    static {
        SearchHotAdHelper$a searchHotAdHelper$a;
        n = searchHotAdHelper$a = new SearchHotAdHelper$a(null);
    }

    public SearchHotAdHelper(LifecycleCoroutineScope object) {
        Intrinsics.h(object, "lifecycleScope");
        this.a = object;
        this.l = object = new SearchHotAdHelper$c(this);
        this.m = object = new SearchHotAdHelper$b(this);
    }

    public static /* synthetic */ void a(SearchHotAdHelper searchHotAdHelper) {
        SearchHotAdHelper.l(searchHotAdHelper);
    }

    public static final /* synthetic */ void b(SearchHotAdHelper searchHotAdHelper, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        searchHotAdHelper.n(biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void c(SearchHotAdHelper searchHotAdHelper, List list2) {
        searchHotAdHelper.o(list2);
    }

    public static final /* synthetic */ SearchHotAdHelper$b d(SearchHotAdHelper searchHotAdHelper) {
        return searchHotAdHelper.m;
    }

    public static final /* synthetic */ SearchHotAdHelper$c e(SearchHotAdHelper searchHotAdHelper) {
        return searchHotAdHelper.l;
    }

    public static final /* synthetic */ BiddingNativeManager f(SearchHotAdHelper searchHotAdHelper) {
        return searchHotAdHelper.e;
    }

    public static final /* synthetic */ BiddingSspNativeManager g(SearchHotAdHelper searchHotAdHelper) {
        return searchHotAdHelper.b;
    }

    public static final /* synthetic */ void h(SearchHotAdHelper searchHotAdHelper) {
        searchHotAdHelper.t();
    }

    public static final /* synthetic */ void i(SearchHotAdHelper searchHotAdHelper, BiddingNativeManager biddingNativeManager) {
        searchHotAdHelper.e = biddingNativeManager;
    }

    public static final /* synthetic */ void j(SearchHotAdHelper searchHotAdHelper, BiddingSspNativeManager biddingSspNativeManager) {
        searchHotAdHelper.b = biddingSspNativeManager;
    }

    private final void k() {
        a a9 = new a(this);
        this.k = a9;
        NativeWrapperAdView nativeWrapperAdView = this.f;
        if (nativeWrapperAdView != null) {
            long l8 = 3000L;
            nativeWrapperAdView.postDelayed(a9, l8);
        }
    }

    private static final void l(SearchHotAdHelper object) {
        int n8;
        int n9;
        object = ((SearchHotAdHelper)object).f;
        if (object != null) {
            n9 = R$id.native_ad_action;
            object = (AppCompatTextView)((View)object).findViewById(n9);
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            int n10;
            Object object2;
            Object object3 = ((View)object).getContext();
            int n11 = R$color.gray_dark_00;
            n9 = androidx.core.content.b.getColor((Context)object3, n11);
            n11 = ((TextView)object).getCurrentTextColor();
            object3 = new int[]{n11, n9};
            object3 = ObjectAnimator.ofArgb(object, "textColor", (int[])object3);
            long l8 = 300L;
            object3 = ((ObjectAnimator)object3).setDuration(l8);
            Intrinsics.g(object3, "setDuration(...)");
            Object object4 = ((View)object).getBackground();
            if (object4 == null) {
                object4 = ((View)object).getContext().getResources();
                object2 = ((View)object).getContext().getTheme();
                n10 = 17170445;
                object4 = y0.h.e((Resources)object4, n10, (Resources.Theme)object2);
            }
            object2 = ((View)object).getContext().getResources();
            n10 = R$drawable.bg_gradient_brand_4;
            Drawable[] drawableArray = ((View)object).getContext().getTheme();
            object2 = y0.h.e((Resources)object2, n10, (Resources.Theme)drawableArray);
            int n12 = 2;
            drawableArray = new Drawable[n12];
            drawableArray[0] = object4;
            n11 = 1;
            drawableArray[n11] = object2;
            TransitionDrawable transitionDrawable = new TransitionDrawable(drawableArray);
            ((View)object).setBackground(transitionDrawable);
            n8 = 300;
            transitionDrawable.startTransition(n8);
            ((ObjectAnimator)object3).start();
        }
    }

    private final void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null && (viewGroup = ((SearchHotAdContainerView)viewGroup).getNativeWrapperAdView()) != null) {
            this.f = viewGroup;
            Object object = cy.b.a;
            Object object2 = viewGroup.getContext();
            Intrinsics.g(object2, "getContext(...)");
            String string2 = "SearchHotNativeScene";
            object = ((b)object).a((Context)object2, string2);
            object2 = this.e;
            ((NativeWrapperAdView)viewGroup).bindNativeView((BiddingNativeManager)object2, (r)object, biddingIntermediateMaterialBean);
            this.x();
            this.v();
        }
    }

    private final void o(List list2) {
        boolean bl;
        List list3;
        SearchHotAdContainerView searchHotAdContainerView = this.g;
        if (searchHotAdContainerView == null) {
            return;
        }
        this.c = list3 = searchHotAdContainerView.getHiNativeAdViews();
        if (list2 != null) {
            this.d = list2;
        } else {
            list2 = null;
        }
        Object object = list3;
        object = list3;
        if (object != null && !(bl = object.isEmpty())) {
            object = list2;
            object = list2;
            if (object != null && !(bl = object.isEmpty())) {
                object = this.b;
                if (object == null) {
                    return;
                }
                int n8 = list3.size();
                int n9 = list2.size();
                int n10 = Math.min(n8, n9);
                n8 = 0;
                Object object2 = null;
                for (int i8 = 0; i8 < n10; ++i8) {
                    Object object3;
                    object2 = searchHotAdContainerView.getContext();
                    Intrinsics.g(object2, "getContext(...)");
                    s s8 = new s((Context)object2);
                    object2 = (NativeWrapperAdView)list3.get(i8);
                    Object object4 = object3 = list2.get(i8);
                    object4 = (BiddingIntermediateMaterialBean)object3;
                    int n11 = 2;
                    object3 = object;
                    NativeWrapperAdView.bindSspNativeView$default((NativeWrapperAdView)object2, (BiddingSspNativeManager)object, null, s8, object4, n11, null);
                }
                this.x();
            }
        }
    }

    private final void q() {
        NativeWrapperAdView nativeWrapperAdView;
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null) {
            ((Animator)objectAnimator).cancel();
        }
        objectAnimator = null;
        this.j = null;
        Runnable runnable2 = this.k;
        if (runnable2 != null && (nativeWrapperAdView = this.f) != null) {
            nativeWrapperAdView.removeCallbacks(runnable2);
        }
        this.k = null;
    }

    private final void r() {
        BiddingNativeManager biddingNativeManager = this.e;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.e = null;
        this.q();
    }

    private final void s() {
        Object object;
        Object object2 = this.c;
        if (object2 != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                object = (NativeWrapperAdView)object2.next();
                ((ViewGroup)object).removeAllViews();
            }
        }
        object2 = null;
        this.c = null;
        object = this.b;
        if (object != null) {
            ((BiddingSspNativeManager)object).V();
        }
        this.b = null;
    }

    private final void t() {
        this.r();
        LifecycleCoroutineScope lifecycleCoroutineScope = this.a;
        i0 i02 = y0.b();
        SearchHotAdHelper$loadBiddingAd$1 searchHotAdHelper$loadBiddingAd$1 = new SearchHotAdHelper$loadBiddingAd$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, i02, null, searchHotAdHelper$loadBiddingAd$1, 2, null);
    }

    private final void u() {
        this.s();
        LifecycleCoroutineScope lifecycleCoroutineScope = this.a;
        i0 i02 = y0.b();
        SearchHotAdHelper$loadHiAd$1 searchHotAdHelper$loadHiAd$1 = new SearchHotAdHelper$loadHiAd$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, i02, null, searchHotAdHelper$loadHiAd$1, 2, null);
    }

    private final void v() {
        this.w();
        this.k();
    }

    private final void w() {
        String string2;
        Object object = this.f;
        if (object != null) {
            string2 = "adVolumeImage";
            object = (ImageView)((View)object).findViewWithTag(string2);
        } else {
            object = null;
        }
        if (object != null) {
            object = ((View)object).getLayoutParams();
            string2 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
            Intrinsics.f(object, string2);
            object = (FrameLayout.LayoutParams)object;
            ((FrameLayout.LayoutParams)object).gravity = 8388691;
            int n8 = a0.a(8.0f);
            ((ViewGroup.MarginLayoutParams)object).setMarginStart(n8);
            ((FrameLayout.LayoutParams)object).bottomMargin = n8;
            float f9 = 26.0f;
            ((FrameLayout.LayoutParams)object).width = n8 = a0.a(f9);
            ((FrameLayout.LayoutParams)object).height = n8;
        }
    }

    private final void x() {
        boolean bl;
        this.i = bl = true;
        Function1 function1 = this.h;
        if (function1 != null) {
            Boolean bl2 = Boolean.TRUE;
            function1.invoke(bl2);
        }
    }

    public final void m(SearchHotAdContainerView searchHotAdContainerView) {
        this.g = searchHotAdContainerView;
        this.u();
    }

    public final void p() {
        this.s();
        this.r();
        this.h = null;
        SearchHotAdContainerView searchHotAdContainerView = this.g;
        if (searchHotAdContainerView != null) {
            searchHotAdContainerView.destroy();
        }
        this.g = null;
    }

    public final void y(Function1 function1) {
        Object object = "callback";
        Intrinsics.h(function1, (String)object);
        this.h = function1;
        boolean bl = this.i;
        if (bl) {
            object = Boolean.TRUE;
            function1.invoke(object);
        }
    }
}

