package com.transsion.wrapperad.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.google.android.material.card.MaterialCardView;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.c;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import ti.q;

@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0005*\u00015\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0013\u001a\u00020\u00108\u0002XD¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/transsion/wrapperad/view/BiddingFloatingIrregularView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "d", "()V", "f", "g", "loadAd", "showAd", "destroy", "", "a", "Ljava/lang/String;", "sceneId", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "b", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "nativeWrapperAdView", "Lcom/transsion/ad/bidding/base/r;", "c", "Lcom/transsion/ad/bidding/base/r;", "nativeViewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "mMaxEcpmObject", "", "e", "Z", "hiSceneOff", "hiPlacementNon", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "closeImg", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "h", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adManager", "", "i", "J", "lastRefreshTime", "", "j", "Lkotlin/Lazy;", "getLoadInterval", "()I", "loadInterval", "com/transsion/wrapperad/view/BiddingFloatingIrregularView$a", "k", "Lcom/transsion/wrapperad/view/BiddingFloatingIrregularView$a;", "adListener", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingFloatingIrregularView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f70336a;

    /* renamed from: b  reason: collision with root package name */
    private final NativeWrapperAdView f70337b;

    /* renamed from: c  reason: collision with root package name */
    private r f70338c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f70339d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f70340e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f70341f;

    /* renamed from: g  reason: collision with root package name */
    private final ImageView f70342g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public BiddingNativeManager f70343h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public long f70344i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f70345j;

    /* renamed from: k  reason: collision with root package name */
    private final a f70346k;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularView f70347d;

        a(BiddingFloatingIrregularView biddingFloatingIrregularView) {
            this.f70347d = biddingFloatingIrregularView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f70347d.g();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f70347d.f70339d = biddingIntermediateMaterialBean;
            this.f70347d.showAd();
        }

        public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.l(biddingIntermediateMaterialBean);
            this.f70347d.f70339d = null;
            this.f70347d.f70344i = 0;
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f70347d.g();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingFloatingIrregularView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void d() {
        this.f70342g.setImageResource(R$mipmap.ad_irregular_close);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a0.a(16.0f), a0.a(16.0f));
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END;
        this.f70342g.setVisibility(8);
        this.f70342g.setOnClickListener(new h(this));
        q.f63668a.a(this.f70342g);
        addView(this.f70342g, layoutParams);
    }

    /* access modifiers changed from: private */
    public static final void e(BiddingFloatingIrregularView biddingFloatingIrregularView, View view) {
        biddingFloatingIrregularView.destroy();
        biddingFloatingIrregularView.f70344i = 0;
    }

    private final void f() {
        BiddingNativeManager biddingNativeManager = this.f70343h;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f70343h = null;
    }

    /* access modifiers changed from: private */
    public final void g() {
        this.f70339d = null;
        setVisibility(8);
        this.f70342g.setVisibility(8);
    }

    private final int getLoadInterval() {
        return ((Number) this.f70345j.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public static final int h(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        return com.transsion.ad.scene.a.f51559a.n(biddingFloatingIrregularView.f70336a) * 1000;
    }

    /* access modifiers changed from: private */
    public static final void i(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        biddingFloatingIrregularView.f70342g.setVisibility(0);
    }

    public final void destroy() {
        f();
        g();
    }

    public final void loadAd() {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        if ((!this.f70340e && !this.f70341f) || this.f70339d == null) {
            if (System.currentTimeMillis() - this.f70344i < ((long) getLoadInterval())) {
                a.C0299a.f(lg.a.f27369a, "Floating", "--> The refresh interval has not arrived", false, 4, (Object) null);
                return;
            }
            this.f70344i = System.currentTimeMillis();
            f();
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f70343h = biddingNativeManager;
            biddingNativeManager.O0(this.f70336a);
            BiddingNativeManager biddingNativeManager2 = this.f70343h;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.N0(this.f70346k);
            }
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new BiddingFloatingIrregularView$loadAd$1(this, (Continuation<? super BiddingFloatingIrregularView$loadAd$1>) null), 3, (Object) null);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r3 == null) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void showAd() {
        /*
            r8 = this;
            com.transsion.ad.bidding.nativead.BiddingNativeManager r0 = r8.f70343h
            r1 = 0
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.U0()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            if (r0 == 0) goto L_0x003a
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r2 = r8.f70339d
            r3 = 0
            if (r2 == 0) goto L_0x001d
            com.hisavana.common.bean.TAdNativeInfo r2 = r2.getNativeInfo()
            if (r2 == 0) goto L_0x001d
            com.hisavana.common.bean.TAdNativeInfo$Image r2 = r2.getIcon()
            goto L_0x001e
        L_0x001d:
            r2 = r3
        L_0x001e:
            if (r2 == 0) goto L_0x0036
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r2 = r8.f70339d
            if (r2 == 0) goto L_0x0034
            com.hisavana.common.bean.TAdNativeInfo r2 = r2.getNativeInfo()
            if (r2 == 0) goto L_0x0034
            com.hisavana.common.bean.TAdNativeInfo$Image r2 = r2.getIcon()
            if (r2 == 0) goto L_0x0034
            java.lang.String r3 = r2.getUrl()
        L_0x0034:
            if (r3 != 0) goto L_0x003a
        L_0x0036:
            r8.g()
            return
        L_0x003a:
            com.transsion.ad.bidding.base.r r2 = r8.f70338c
            if (r2 != 0) goto L_0x0051
            cy.b r2 = cy.b.f72870a
            android.content.Context r3 = r8.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            java.lang.String r4 = r8.f70336a
            com.transsion.ad.bidding.base.r r2 = r2.a(r3, r4)
            r8.f70338c = r2
        L_0x0051:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r2 = r8.f70337b
            com.transsion.ad.bidding.nativead.BiddingNativeManager r3 = r8.f70343h
            com.transsion.ad.bidding.base.r r4 = r8.f70338c
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r5 = r8.f70339d
            r2.bindNativeView(r3, r4, r5)
            if (r0 == 0) goto L_0x006e
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r8.f70337b
            int r2 = com.transsion.wrapperad.R$id.ad_media
            android.view.View r0 = r0.findViewById(r2)
            com.hisavana.mediation.ad.TMediaView r0 = (com.hisavana.mediation.ad.TMediaView) r0
            if (r0 == 0) goto L_0x007d
            jg.c.g(r0)
            goto L_0x007d
        L_0x006e:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r8.f70337b
            int r2 = com.transsion.wrapperad.R$id.ad_icon
            android.view.View r0 = r0.findViewById(r2)
            com.hisavana.mediation.ad.TIconView r0 = (com.hisavana.mediation.ad.TIconView) r0
            if (r0 == 0) goto L_0x007d
            jg.c.g(r0)
        L_0x007d:
            com.transsion.ad.scene.a r0 = com.transsion.ad.scene.a.f51559a
            java.lang.String r2 = r8.f70336a
            int r0 = r0.e(r2)
            android.widget.ImageView r2 = r8.f70342g
            com.transsion.wrapperad.view.g r3 = new com.transsion.wrapperad.view.g
            r3.<init>(r8)
            long r4 = (long) r0
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r6
            r2.postDelayed(r3, r4)
            r8.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.BiddingFloatingIrregularView.showAd():void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BiddingFloatingIrregularView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingFloatingIrregularView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f70336a = "TrendingFloatIrregularAd";
        NativeWrapperAdView nativeWrapperAdView = new NativeWrapperAdView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        this.f70337b = nativeWrapperAdView;
        this.f70340e = true;
        this.f70341f = true;
        this.f70342g = new ImageView(context);
        this.f70345j = LazyKt.b(new f(this));
        this.f70346k = new a(this);
        this.f70340e = c.b(c.f51561a, "TrendingFloatIrregularAd", false, 2, (Object) null);
        this.f70341f = TextUtils.isEmpty(com.transsion.ad.scene.a.f51559a.h("TrendingFloatIrregularAd"));
        addView(nativeWrapperAdView, new FrameLayout.LayoutParams(-1, -1));
        d();
    }
}
