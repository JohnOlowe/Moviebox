package com.transsion.search_pugc.ad;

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
    public static final a f61089n = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleCoroutineScope f61090a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingSspNativeManager f61091b;

    /* renamed from: c  reason: collision with root package name */
    private List f61092c;

    /* renamed from: d  reason: collision with root package name */
    private List f61093d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingNativeManager f61094e;

    /* renamed from: f  reason: collision with root package name */
    private NativeWrapperAdView f61095f;

    /* renamed from: g  reason: collision with root package name */
    private SearchHotAdContainerView f61096g;

    /* renamed from: h  reason: collision with root package name */
    private Function1 f61097h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f61098i;

    /* renamed from: j  reason: collision with root package name */
    private ObjectAnimator f61099j;

    /* renamed from: k  reason: collision with root package name */
    private Runnable f61100k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final c f61101l = new c(this);
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final b f61102m = new b(this);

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
        final /* synthetic */ SearchHotAdHelper f61103d;

        b(SearchHotAdHelper searchHotAdHelper) {
            this.f61103d = searchHotAdHelper;
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f61103d.n(biddingIntermediateMaterialBean);
        }
    }

    /* compiled from: source */
    public static final class c extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchHotAdHelper f61104d;

        c(SearchHotAdHelper searchHotAdHelper) {
            this.f61104d = searchHotAdHelper;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f61104d.t();
        }

        public void k(List list) {
            super.k(list);
            this.f61104d.o(list);
        }
    }

    public SearchHotAdHelper(LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.h(lifecycleCoroutineScope, "lifecycleScope");
        this.f61090a = lifecycleCoroutineScope;
    }

    private final void k() {
        a aVar = new a(this);
        this.f61100k = aVar;
        NativeWrapperAdView nativeWrapperAdView = this.f61095f;
        if (nativeWrapperAdView != null) {
            nativeWrapperAdView.postDelayed(aVar, 3000);
        }
    }

    /* access modifiers changed from: private */
    public static final void l(SearchHotAdHelper searchHotAdHelper) {
        AppCompatTextView appCompatTextView;
        NativeWrapperAdView nativeWrapperAdView = searchHotAdHelper.f61095f;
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
        SearchHotAdContainerView searchHotAdContainerView = this.f61096g;
        if (searchHotAdContainerView != null && (nativeWrapperAdView = searchHotAdContainerView.getNativeWrapperAdView()) != null) {
            this.f61095f = nativeWrapperAdView;
            cy.b bVar = cy.b.f72870a;
            Context context = nativeWrapperAdView.getContext();
            Intrinsics.g(context, "getContext(...)");
            nativeWrapperAdView.bindNativeView(this.f61094e, bVar.a(context, "SearchHotNativeScene"), biddingIntermediateMaterialBean);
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
            com.transsion.search_pugc.ad.SearchHotAdContainerView r0 = r12.f61096g
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.util.List r1 = r0.getHiNativeAdViews()
            r12.f61092c = r1
            if (r13 == 0) goto L_0x0010
            r12.f61093d = r13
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
            com.transsion.ad.bidding.nativead.BiddingSspNativeManager r2 = r12.f61091b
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.ad.SearchHotAdHelper.o(java.util.List):void");
    }

    private final void q() {
        NativeWrapperAdView nativeWrapperAdView;
        ObjectAnimator objectAnimator = this.f61099j;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f61099j = null;
        Runnable runnable = this.f61100k;
        if (!(runnable == null || (nativeWrapperAdView = this.f61095f) == null)) {
            nativeWrapperAdView.removeCallbacks(runnable);
        }
        this.f61100k = null;
    }

    private final void r() {
        BiddingNativeManager biddingNativeManager = this.f61094e;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f61094e = null;
        q();
    }

    private final void s() {
        List<NativeWrapperAdView> list = this.f61092c;
        if (list != null) {
            for (NativeWrapperAdView removeAllViews : list) {
                removeAllViews.removeAllViews();
            }
        }
        this.f61092c = null;
        BiddingSspNativeManager biddingSspNativeManager = this.f61091b;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.V();
        }
        this.f61091b = null;
    }

    /* access modifiers changed from: private */
    public final void t() {
        r();
        t1 unused = k.d(this.f61090a, y0.b(), (CoroutineStart) null, new SearchHotAdHelper$loadBiddingAd$1(this, (Continuation<? super SearchHotAdHelper$loadBiddingAd$1>) null), 2, (Object) null);
    }

    private final void u() {
        s();
        t1 unused = k.d(this.f61090a, y0.b(), (CoroutineStart) null, new SearchHotAdHelper$loadHiAd$1(this, (Continuation<? super SearchHotAdHelper$loadHiAd$1>) null), 2, (Object) null);
    }

    private final void v() {
        w();
        k();
    }

    private final void w() {
        ImageView imageView;
        NativeWrapperAdView nativeWrapperAdView = this.f61095f;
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
        this.f61098i = true;
        Function1 function1 = this.f61097h;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public final void m(SearchHotAdContainerView searchHotAdContainerView) {
        this.f61096g = searchHotAdContainerView;
        u();
    }

    public final void p() {
        s();
        r();
        this.f61097h = null;
        SearchHotAdContainerView searchHotAdContainerView = this.f61096g;
        if (searchHotAdContainerView != null) {
            searchHotAdContainerView.destroy();
        }
        this.f61096g = null;
    }
}
