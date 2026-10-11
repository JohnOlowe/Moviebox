package com.transsion.search.ad;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.blankj.utilcode.util.a0;
import com.google.android.material.card.MaterialCardView;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.R$color;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$drawable;
import com.transsion.wrapperad.R$id;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import y0.h;

/* compiled from: source */
public final class SearchHotAdHelper {

    /* renamed from: n  reason: collision with root package name */
    public static final a f60766n = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleCoroutineScope f60767a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingSspNativeManager f60768b;

    /* renamed from: c  reason: collision with root package name */
    private List f60769c;

    /* renamed from: d  reason: collision with root package name */
    private List f60770d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingNativeManager f60771e;

    /* renamed from: f  reason: collision with root package name */
    private NativeWrapperAdView f60772f;

    /* renamed from: g  reason: collision with root package name */
    private SearchHotAdContainerView f60773g;

    /* renamed from: h  reason: collision with root package name */
    private Function1 f60774h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f60775i;

    /* renamed from: j  reason: collision with root package name */
    private ObjectAnimator f60776j;

    /* renamed from: k  reason: collision with root package name */
    private Runnable f60777k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final c f60778l = new c(this);
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final b f60779m = new b(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchHotAdHelper f60780d;

        b(SearchHotAdHelper searchHotAdHelper) {
            this.f60780d = searchHotAdHelper;
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f60780d.n(biddingIntermediateMaterialBean);
        }
    }

    /* compiled from: source */
    public static final class c extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchHotAdHelper f60781d;

        c(SearchHotAdHelper searchHotAdHelper) {
            this.f60781d = searchHotAdHelper;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f60781d.t();
        }

        public void k(List list) {
            super.k(list);
            this.f60781d.o(list);
        }
    }

    public SearchHotAdHelper(LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.h(lifecycleCoroutineScope, "lifecycleScope");
        this.f60767a = lifecycleCoroutineScope;
    }

    private final void k() {
        a aVar = new a(this);
        this.f60777k = aVar;
        NativeWrapperAdView nativeWrapperAdView = this.f60772f;
        if (nativeWrapperAdView != null) {
            nativeWrapperAdView.postDelayed(aVar, 3000);
        }
    }

    /* access modifiers changed from: private */
    public static final void l(SearchHotAdHelper searchHotAdHelper) {
        AppCompatTextView appCompatTextView;
        NativeWrapperAdView nativeWrapperAdView = searchHotAdHelper.f60772f;
        if (nativeWrapperAdView != null) {
            appCompatTextView = (AppCompatTextView) nativeWrapperAdView.findViewById(R$id.native_ad_action);
        } else {
            appCompatTextView = null;
        }
        if (appCompatTextView != null) {
            ObjectAnimator duration = ObjectAnimator.ofArgb(appCompatTextView, "textColor", new int[]{appCompatTextView.getCurrentTextColor(), androidx.core.content.b.getColor(appCompatTextView.getContext(), R$color.gray_dark_00)}).setDuration(300);
            Intrinsics.g(duration, "setDuration(...)");
            Drawable background = appCompatTextView.getBackground();
            if (background == null) {
                background = h.e(appCompatTextView.getContext().getResources(), 17170445, appCompatTextView.getContext().getTheme());
            }
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{background, h.e(appCompatTextView.getContext().getResources(), R$drawable.bg_gradient_brand_4, appCompatTextView.getContext().getTheme())});
            appCompatTextView.setBackground(transitionDrawable);
            transitionDrawable.startTransition(300);
            duration.start();
        }
    }

    /* access modifiers changed from: private */
    public final void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        NativeWrapperAdView nativeWrapperAdView;
        SearchHotAdContainerView searchHotAdContainerView = this.f60773g;
        if (searchHotAdContainerView != null && (nativeWrapperAdView = searchHotAdContainerView.getNativeWrapperAdView()) != null) {
            this.f60772f = nativeWrapperAdView;
            cy.b bVar = cy.b.f72870a;
            Context context = nativeWrapperAdView.getContext();
            Intrinsics.g(context, "getContext(...)");
            nativeWrapperAdView.bindNativeView(this.f60771e, bVar.a(context, "SearchHotNativeScene"), biddingIntermediateMaterialBean);
            x();
            v();
        }
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x001e: MOVE  (r2v4 java.util.Collection) = (r13v1 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public final void o(java.util.List r13) {
        /*
            r12 = this;
            com.transsion.search.ad.SearchHotAdContainerView r0 = r12.f60773g
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.util.List r1 = r0.getHiNativeAdViews()
            r12.f60769c = r1
            if (r13 == 0) goto L_0x0010
            r12.f60770d = r13
            goto L_0x0011
        L_0x0010:
            r13 = 0
        L_0x0011:
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x0066
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x001d
            goto L_0x0066
        L_0x001d:
            r2 = r13
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x0066
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0029
            goto L_0x0066
        L_0x0029:
            com.transsion.ad.bidding.nativead.BiddingSspNativeManager r2 = r12.f60768b
            if (r2 != 0) goto L_0x002e
            return
        L_0x002e:
            int r3 = r1.size()
            int r4 = r13.size()
            int r10 = java.lang.Math.min(r3, r4)
            r3 = 0
            r11 = r3
        L_0x003c:
            if (r11 >= r10) goto L_0x0063
            cy.s r6 = new cy.s
            android.content.Context r3 = r0.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r6.<init>(r3)
            java.lang.Object r3 = r1.get(r11)
            com.transsion.ad.view.native_ad.NativeWrapperAdView r3 = (com.transsion.ad.view.native_ad.NativeWrapperAdView) r3
            java.lang.Object r4 = r13.get(r11)
            r7 = r4
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r7 = (com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean) r7
            r8 = 2
            r9 = 0
            r5 = 0
            r4 = r2
            com.transsion.ad.view.native_ad.NativeWrapperAdView.bindSspNativeView$default(r3, r4, r5, r6, r7, r8, r9)
            int r11 = r11 + 1
            goto L_0x003c
        L_0x0063:
            r12.x()
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.ad.SearchHotAdHelper.o(java.util.List):void");
    }

    private final void q() {
        NativeWrapperAdView nativeWrapperAdView;
        ObjectAnimator objectAnimator = this.f60776j;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f60776j = null;
        Runnable runnable = this.f60777k;
        if (!(runnable == null || (nativeWrapperAdView = this.f60772f) == null)) {
            nativeWrapperAdView.removeCallbacks(runnable);
        }
        this.f60777k = null;
    }

    private final void r() {
        BiddingNativeManager biddingNativeManager = this.f60771e;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f60771e = null;
        q();
    }

    private final void s() {
        List<NativeWrapperAdView> list = this.f60769c;
        if (list != null) {
            for (NativeWrapperAdView removeAllViews : list) {
                removeAllViews.removeAllViews();
            }
        }
        this.f60769c = null;
        BiddingSspNativeManager biddingSspNativeManager = this.f60768b;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.V();
        }
        this.f60768b = null;
    }

    /* access modifiers changed from: private */
    public final void t() {
        r();
        t1 unused = k.d(this.f60767a, y0.b(), (CoroutineStart) null, new SearchHotAdHelper$loadBiddingAd$1(this, (Continuation<? super SearchHotAdHelper$loadBiddingAd$1>) null), 2, (Object) null);
    }

    private final void u() {
        s();
        t1 unused = k.d(this.f60767a, y0.b(), (CoroutineStart) null, new SearchHotAdHelper$loadHiAd$1(this, (Continuation<? super SearchHotAdHelper$loadHiAd$1>) null), 2, (Object) null);
    }

    private final void v() {
        w();
        k();
    }

    private final void w() {
        ImageView imageView;
        NativeWrapperAdView nativeWrapperAdView = this.f60772f;
        if (nativeWrapperAdView != null) {
            imageView = (ImageView) nativeWrapperAdView.findViewWithTag("adVolumeImage");
        } else {
            imageView = null;
        }
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
            int a11 = a0.a(8.0f);
            layoutParams2.setMarginStart(a11);
            layoutParams2.bottomMargin = a11;
            int a12 = a0.a(26.0f);
            layoutParams2.width = a12;
            layoutParams2.height = a12;
        }
    }

    private final void x() {
        this.f60775i = true;
        Function1 function1 = this.f60774h;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public final void m(SearchHotAdContainerView searchHotAdContainerView) {
        this.f60773g = searchHotAdContainerView;
        u();
    }

    public final void p() {
        s();
        r();
        this.f60774h = null;
        SearchHotAdContainerView searchHotAdContainerView = this.f60773g;
        if (searchHotAdContainerView != null) {
            searchHotAdContainerView.destroy();
        }
        this.f60773g = null;
    }

    public final void y(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f60774h = function1;
        if (this.f60775i) {
            function1.invoke(Boolean.TRUE);
        }
    }
}
