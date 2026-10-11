package com.transsion.postdetail.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.blankj.utilcode.util.a0;
import com.google.android.material.card.MaterialCardView;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ti.q;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001=\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ/\u0010\u0016\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nR\u0014\u0010\u001c\u001a\u00020\u00198\u0002XD¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/transsion/postdetail/ad/VideoFloatingView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "d", "()V", "j", "k", "f", "h", "g", "Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycleScope", "Landroidx/constraintlayout/widget/ConstraintLayout;", "parentView", "Lkotlin/Function0;", "callback", "show", "(Landroidx/lifecycle/LifecycleCoroutineScope;Landroidx/constraintlayout/widget/ConstraintLayout;Lkotlin/jvm/functions/Function0;)V", "hide", "", "a", "Ljava/lang/String;", "sceneId", "Ljava/lang/ref/WeakReference;", "b", "Ljava/lang/ref/WeakReference;", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "closeImg", "Lkotlin/jvm/functions/Function0;", "showCallback", "e", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Lkotlinx/coroutines/t1;", "Lkotlinx/coroutines/t1;", "delayJob", "", "Lkotlin/Lazy;", "getDisplayDuration", "()J", "displayDuration", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "nativeWrapperAdView", "Lcom/transsion/ad/bidding/base/r;", "i", "Lcom/transsion/ad/bidding/base/r;", "nativeViewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "mMaxEcpmObject", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adManager", "com/transsion/postdetail/ad/VideoFloatingView$a", "l", "Lcom/transsion/postdetail/ad/VideoFloatingView$a;", "adListener", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoFloatingView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f57520a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference f57521b;

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f57522c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f57523d;

    /* renamed from: e  reason: collision with root package name */
    private LifecycleCoroutineScope f57524e;

    /* renamed from: f  reason: collision with root package name */
    private t1 f57525f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f57526g;

    /* renamed from: h  reason: collision with root package name */
    private final NativeWrapperAdView f57527h;

    /* renamed from: i  reason: collision with root package name */
    private r f57528i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f57529j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public BiddingNativeManager f57530k;

    /* renamed from: l  reason: collision with root package name */
    private final a f57531l;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ VideoFloatingView f57532d;

        a(VideoFloatingView videoFloatingView) {
            this.f57532d = videoFloatingView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f57532d.g();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f57532d.f57529j = biddingIntermediateMaterialBean;
            this.f57532d.k();
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f57532d.g();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoFloatingView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void d() {
        this.f57522c.setImageResource(R$mipmap.ad_irregular_close);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a0.a(16.0f), a0.a(16.0f));
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END;
        this.f57522c.setVisibility(8);
        this.f57522c.setOnClickListener(new y(this));
        q.f63668a.a(this.f57522c);
        addView(this.f57522c, layoutParams);
    }

    /* access modifiers changed from: private */
    public static final void e(VideoFloatingView videoFloatingView, View view) {
        videoFloatingView.g();
    }

    private final void f() {
        ConstraintLayout constraintLayout;
        try {
            Result.Companion companion = Result.Companion;
            q.f63668a.a(this);
            int a11 = a0.a(80.0f);
            ConstraintLayout.b bVar = new ConstraintLayout.b(a11, a11);
            bVar.f9232v = 0;
            bVar.f9212l = 0;
            bVar.setMarginEnd(a0.a(20.0f));
            bVar.bottomMargin = a11;
            setLayoutParams(bVar);
            WeakReference weakReference = this.f57521b;
            if (!(weakReference == null || (constraintLayout = (ConstraintLayout) weakReference.get()) == null)) {
                constraintLayout.addView(this);
            }
            Function0 function0 = this.f57523d;
            if (function0 != null) {
                function0.invoke();
            }
            t1 t1Var = this.f57525f;
            t1 t1Var2 = null;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            LifecycleCoroutineScope lifecycleCoroutineScope = this.f57524e;
            if (lifecycleCoroutineScope != null) {
                t1Var2 = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new VideoFloatingView$addToParent$1$1(this, (Continuation<? super VideoFloatingView$addToParent$1$1>) null), 3, (Object) null);
            }
            this.f57525f = t1Var2;
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public final void g() {
        t1 t1Var = this.f57525f;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f57521b = null;
        h();
        c.g(this.f57522c);
        c.g(this);
        this.f57529j = null;
        removeAllViews();
        q.f63668a.a(this);
    }

    /* access modifiers changed from: private */
    public final long getDisplayDuration() {
        return ((Number) this.f57526g.getValue()).longValue();
    }

    private final void h() {
        BiddingNativeManager biddingNativeManager = this.f57530k;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f57530k = null;
    }

    /* access modifiers changed from: private */
    public static final long i(VideoFloatingView videoFloatingView) {
        return ((long) RangesKt.f(com.transsion.ad.scene.a.f51559a.k(videoFloatingView.f57520a), 30)) * 1000;
    }

    private final void j() {
        h();
        BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
        this.f57530k = biddingNativeManager;
        biddingNativeManager.O0(this.f57520a);
        BiddingNativeManager biddingNativeManager2 = this.f57530k;
        if (biddingNativeManager2 != null) {
            biddingNativeManager2.N0(this.f57531l);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = this.f57524e;
        if (lifecycleCoroutineScope != null) {
            t1 unused = k.d(lifecycleCoroutineScope, y0.b(), (CoroutineStart) null, new VideoFloatingView$loadAd$1(this, (Continuation<? super VideoFloatingView$loadAd$1>) null), 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        if (r2 == null) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k() {
        /*
            r7 = this;
            com.transsion.ad.bidding.nativead.BiddingNativeManager r0 = r7.f57530k
            if (r0 == 0) goto L_0x0009
            boolean r0 = r0.U0()
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            if (r0 == 0) goto L_0x0039
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r1 = r7.f57529j
            r2 = 0
            if (r1 == 0) goto L_0x001c
            com.hisavana.common.bean.TAdNativeInfo r1 = r1.getNativeInfo()
            if (r1 == 0) goto L_0x001c
            com.hisavana.common.bean.TAdNativeInfo$Image r1 = r1.getIcon()
            goto L_0x001d
        L_0x001c:
            r1 = r2
        L_0x001d:
            if (r1 == 0) goto L_0x0035
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r1 = r7.f57529j
            if (r1 == 0) goto L_0x0033
            com.hisavana.common.bean.TAdNativeInfo r1 = r1.getNativeInfo()
            if (r1 == 0) goto L_0x0033
            com.hisavana.common.bean.TAdNativeInfo$Image r1 = r1.getIcon()
            if (r1 == 0) goto L_0x0033
            java.lang.String r2 = r1.getUrl()
        L_0x0033:
            if (r2 != 0) goto L_0x0039
        L_0x0035:
            r7.g()
            return
        L_0x0039:
            com.transsion.ad.bidding.base.r r1 = r7.f57528i
            if (r1 != 0) goto L_0x0050
            cy.b r1 = cy.b.f72870a
            android.content.Context r2 = r7.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            java.lang.String r3 = r7.f57520a
            com.transsion.ad.bidding.base.r r1 = r1.a(r2, r3)
            r7.f57528i = r1
        L_0x0050:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r1 = r7.f57527h
            com.transsion.ad.bidding.nativead.BiddingNativeManager r2 = r7.f57530k
            com.transsion.ad.bidding.base.r r3 = r7.f57528i
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r4 = r7.f57529j
            r1.bindNativeView(r2, r3, r4)
            if (r0 == 0) goto L_0x006d
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r7.f57527h
            int r1 = com.transsion.wrapperad.R$id.ad_media
            android.view.View r0 = r0.findViewById(r1)
            com.hisavana.mediation.ad.TMediaView r0 = (com.hisavana.mediation.ad.TMediaView) r0
            if (r0 == 0) goto L_0x007c
            jg.c.g(r0)
            goto L_0x007c
        L_0x006d:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r7.f57527h
            int r1 = com.transsion.wrapperad.R$id.ad_icon
            android.view.View r0 = r0.findViewById(r1)
            com.hisavana.mediation.ad.TIconView r0 = (com.hisavana.mediation.ad.TIconView) r0
            if (r0 == 0) goto L_0x007c
            jg.c.g(r0)
        L_0x007c:
            com.transsion.ad.scene.a r0 = com.transsion.ad.scene.a.f51559a
            java.lang.String r1 = r7.f57520a
            int r0 = r0.e(r1)
            android.widget.ImageView r1 = r7.f57522c
            com.transsion.postdetail.ad.x r2 = new com.transsion.postdetail.ad.x
            r2.<init>(r7)
            long r3 = (long) r0
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r1.postDelayed(r2, r3)
            r7.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ad.VideoFloatingView.k():void");
    }

    /* access modifiers changed from: private */
    public static final void l(VideoFloatingView videoFloatingView) {
        videoFloatingView.f57522c.setVisibility(0);
    }

    public final void hide() {
        g();
    }

    public final void show(LifecycleCoroutineScope lifecycleCoroutineScope, ConstraintLayout constraintLayout, Function0<Unit> function0) {
        Intrinsics.h(constraintLayout, "parentView");
        this.f57524e = lifecycleCoroutineScope;
        this.f57521b = new WeakReference(constraintLayout);
        this.f57523d = function0;
        if (this.f57529j != null) {
            k();
        } else {
            j();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoFloatingView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoFloatingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f57520a = "VideoFloatingNativeScene";
        this.f57522c = new ImageView(context);
        this.f57526g = LazyKt.b(new w(this));
        NativeWrapperAdView nativeWrapperAdView = new NativeWrapperAdView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        this.f57527h = nativeWrapperAdView;
        this.f57531l = new a(this);
        addView(nativeWrapperAdView, new FrameLayout.LayoutParams(-1, -1));
        d();
    }
}
