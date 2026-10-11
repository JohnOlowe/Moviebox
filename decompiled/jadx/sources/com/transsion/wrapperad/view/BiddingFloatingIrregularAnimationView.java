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
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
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

@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0005*\u0001C\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002XD¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0016\u0010/\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0002¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/transsion/wrapperad/view/BiddingFloatingIrregularAnimationView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "n", "()V", "f", "j", "l", "h", "o", "destroy", "", "isCollapsed", "changeState", "(Z)V", "loadAd", "showAd", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "a", "Ljava/lang/String;", "sceneId", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "b", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "nativeWrapperAdView", "Lcom/transsion/ad/bidding/base/r;", "c", "Lcom/transsion/ad/bidding/base/r;", "nativeViewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "d", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "mMaxEcpmObject", "e", "Z", "hiSceneOff", "g", "hiPlacementNon", "", "F", "currentTranslationX", "Landroid/widget/ImageView;", "i", "Landroid/widget/ImageView;", "closeImg", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adManager", "", "k", "J", "lastRefreshTime", "", "Lkotlin/Lazy;", "getLoadInterval", "()I", "loadInterval", "com/transsion/wrapperad/view/BiddingFloatingIrregularAnimationView$a", "m", "Lcom/transsion/wrapperad/view/BiddingFloatingIrregularAnimationView$a;", "adListener", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingFloatingIrregularAnimationView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f70321a;

    /* renamed from: b  reason: collision with root package name */
    private final NativeWrapperAdView f70322b;

    /* renamed from: c  reason: collision with root package name */
    private r f70323c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f70324d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f70325e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f70326f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f70327g;

    /* renamed from: h  reason: collision with root package name */
    private float f70328h;

    /* renamed from: i  reason: collision with root package name */
    private final ImageView f70329i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public BiddingNativeManager f70330j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f70331k;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f70332l;

    /* renamed from: m  reason: collision with root package name */
    private final a f70333m;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularAnimationView f70334d;

        a(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
            this.f70334d = biddingFloatingIrregularAnimationView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f70334d.o();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f70334d.f70324d = biddingIntermediateMaterialBean;
            this.f70334d.showAd();
        }

        public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.l(biddingIntermediateMaterialBean);
            this.f70334d.f70324d = null;
            this.f70334d.f70331k = 0;
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f70334d.o();
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularAnimationView f70335a;

        b(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
            this.f70335a = biddingFloatingIrregularAnimationView;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0) {
                this.f70335a.changeState(false);
            } else if (i11 == 1) {
                this.f70335a.changeState(true);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingFloatingIrregularAnimationView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void f() {
        this.f70329i.setImageResource(R$mipmap.ad_irregular_close);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a0.a(16.0f), a0.a(16.0f));
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END;
        this.f70329i.setVisibility(8);
        this.f70329i.setOnClickListener(new d(this));
        q.f63668a.a(this.f70329i);
        addView(this.f70329i, layoutParams);
    }

    /* access modifiers changed from: private */
    public static final void g(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        biddingFloatingIrregularAnimationView.h();
        biddingFloatingIrregularAnimationView.f70331k = 0;
    }

    private final int getLoadInterval() {
        return ((Number) this.f70332l.getValue()).intValue();
    }

    private final void h() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i11;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i11 = marginLayoutParams.getMarginEnd();
        } else {
            i11 = 0;
        }
        float width = ((float) getWidth()) + ((float) i11);
        animate().translationX(width).setDuration(300).withEndAction(new e(this, width)).start();
    }

    /* access modifiers changed from: private */
    public static final void i(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f11) {
        biddingFloatingIrregularAnimationView.f70328h = f11;
        biddingFloatingIrregularAnimationView.destroy();
    }

    private final void j() {
        float width = ((float) (getWidth() * 4)) / 5.0f;
        animate().translationX(width).setDuration(300).withEndAction(new a(this, width)).start();
        this.f70325e = true;
        setAlpha(0.4f);
    }

    /* access modifiers changed from: private */
    public static final void k(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f11) {
        biddingFloatingIrregularAnimationView.f70328h = f11;
    }

    private final void l() {
        animate().translationX(0.0f).setDuration(300).withEndAction(new b(this)).start();
        this.f70325e = false;
        setAlpha(1.0f);
    }

    /* access modifiers changed from: private */
    public static final void m(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        biddingFloatingIrregularAnimationView.f70328h = 0.0f;
    }

    private final void n() {
        BiddingNativeManager biddingNativeManager = this.f70330j;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f70330j = null;
    }

    /* access modifiers changed from: private */
    public final void o() {
        this.f70324d = null;
        setVisibility(8);
        this.f70329i.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final int p(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        return com.transsion.ad.scene.a.f51559a.n(biddingFloatingIrregularAnimationView.f70321a) * 1000;
    }

    public final void changeState(boolean z10) {
        if (this.f70324d != null && z10 != this.f70325e) {
            if (z10) {
                j();
            } else {
                l();
            }
        }
    }

    public final void destroy() {
        n();
        o();
        this.f70325e = true;
    }

    public final void loadAd() {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        if ((!this.f70326f && !this.f70327g) || this.f70324d == null) {
            if (System.currentTimeMillis() - this.f70331k < ((long) getLoadInterval())) {
                a.C0299a.f(lg.a.f27369a, "Floating", "--> The refresh interval has not arrived", false, 4, (Object) null);
                return;
            }
            this.f70331k = System.currentTimeMillis();
            n();
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f70330j = biddingNativeManager;
            biddingNativeManager.O0(this.f70321a);
            BiddingNativeManager biddingNativeManager2 = this.f70330j;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.N0(this.f70333m);
            }
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new BiddingFloatingIrregularAnimationView$loadAd$1(this, (Continuation<? super BiddingFloatingIrregularAnimationView$loadAd$1>) null), 3, (Object) null);
            }
        }
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new b(this));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r3 == null) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void showAd() {
        /*
            r6 = this;
            com.transsion.ad.bidding.nativead.BiddingNativeManager r0 = r6.f70330j
            r1 = 0
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.U0()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            if (r0 == 0) goto L_0x003a
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r2 = r6.f70324d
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
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r2 = r6.f70324d
            if (r2 == 0) goto L_0x0034
            com.hisavana.common.bean.TAdNativeInfo r2 = r2.getNativeInfo()
            if (r2 == 0) goto L_0x0034
            com.hisavana.common.bean.TAdNativeInfo$Image r2 = r2.getIcon()
            if (r2 == 0) goto L_0x0034
            java.lang.String r3 = r2.getUrl()
        L_0x0034:
            if (r3 != 0) goto L_0x003a
        L_0x0036:
            r6.o()
            return
        L_0x003a:
            com.transsion.ad.bidding.base.r r2 = r6.f70323c
            if (r2 != 0) goto L_0x0051
            cy.b r2 = cy.b.f72870a
            android.content.Context r3 = r6.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            java.lang.String r4 = r6.f70321a
            com.transsion.ad.bidding.base.r r2 = r2.a(r3, r4)
            r6.f70323c = r2
        L_0x0051:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r2 = r6.f70322b
            com.transsion.ad.bidding.nativead.BiddingNativeManager r3 = r6.f70330j
            com.transsion.ad.bidding.base.r r4 = r6.f70323c
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r5 = r6.f70324d
            r2.bindNativeView(r3, r4, r5)
            if (r0 == 0) goto L_0x006e
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r6.f70322b
            int r2 = com.transsion.wrapperad.R$id.ad_media
            android.view.View r0 = r0.findViewById(r2)
            com.hisavana.mediation.ad.TMediaView r0 = (com.hisavana.mediation.ad.TMediaView) r0
            if (r0 == 0) goto L_0x007d
            jg.c.g(r0)
            goto L_0x007d
        L_0x006e:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r6.f70322b
            int r2 = com.transsion.wrapperad.R$id.ad_icon
            android.view.View r0 = r0.findViewById(r2)
            com.hisavana.mediation.ad.TIconView r0 = (com.hisavana.mediation.ad.TIconView) r0
            if (r0 == 0) goto L_0x007d
            jg.c.g(r0)
        L_0x007d:
            android.widget.ImageView r0 = r6.f70329i
            r0.setVisibility(r1)
            r6.setVisibility(r1)
            boolean r0 = r6.f70325e
            if (r0 == 0) goto L_0x008c
            r6.l()
        L_0x008c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView.showAd():void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BiddingFloatingIrregularAnimationView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingFloatingIrregularAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f70321a = "TabDownloadIrregularFloatingScene";
        NativeWrapperAdView nativeWrapperAdView = new NativeWrapperAdView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        this.f70322b = nativeWrapperAdView;
        this.f70326f = true;
        this.f70327g = true;
        this.f70329i = new ImageView(context);
        this.f70332l = LazyKt.b(new c(this));
        this.f70333m = new a(this);
        this.f70326f = c.b(c.f51561a, "TabDownloadIrregularFloatingScene", false, 2, (Object) null);
        this.f70327g = TextUtils.isEmpty(com.transsion.ad.scene.a.f51559a.h("TabDownloadIrregularFloatingScene"));
        addView(nativeWrapperAdView, new FrameLayout.LayoutParams(-1, -1));
        f();
        l();
    }
}
