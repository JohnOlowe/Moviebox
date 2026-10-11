package com.transsion.player.longvideo.member;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.cardview.widget.CardView;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.memberapi.AdModule;
import ho.s;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ok.b;

@Metadata(d1 = {"\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001B\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\fR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088BX\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/transsion/player/longvideo/member/ResolutionAdView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "l", "()V", "m", "onDestroy", "Lok/b;", "listener", "setListener", "(Lok/b;)V", "Lkotlin/Function1;", "", "callback", "setAdCallback", "(Lkotlin/jvm/functions/Function1;)V", "", "genre", "setGenre", "(Ljava/lang/String;)V", "Lcom/transsion/memberapi/AdModule;", "adModule", "setAdModule", "(Lcom/transsion/memberapi/AdModule;)V", "loadAd", "j", "Lkotlin/jvm/functions/Function1;", "adCallback", "k", "Lok/b;", "Ljava/lang/String;", "Lcom/transsion/memberapi/AdModule;", "Lho/s;", "n", "Lho/s;", "binding", "Ljava/util/concurrent/atomic/AtomicBoolean;", "o", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoading", "Lcom/transsion/player/longvideo/member/e;", "p", "Lcom/transsion/player/longvideo/member/e;", "viewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "q", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "maxEcpmObject", "Landroid/animation/ObjectAnimator;", "r", "Lkotlin/Lazy;", "getRefreshAnimator", "()Landroid/animation/ObjectAnimator;", "refreshAnimator", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "s", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nativeManager", "com/transsion/player/longvideo/member/ResolutionAdView$a", "t", "Lcom/transsion/player/longvideo/member/ResolutionAdView$a;", "nativeListener", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class ResolutionAdView extends CardView {
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public Function1 f57082j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public b f57083k;

    /* renamed from: l  reason: collision with root package name */
    private String f57084l;

    /* renamed from: m  reason: collision with root package name */
    private AdModule f57085m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final s f57086n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public AtomicBoolean f57087o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final e f57088p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f57089q;

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f57090r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public BiddingNativeManager f57091s;

    /* renamed from: t  reason: collision with root package name */
    private final a f57092t;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ResolutionAdView f57093d;

        a(ResolutionAdView resolutionAdView) {
            this.f57093d = resolutionAdView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f57093d.f57087o.set(false);
            this.f57093d.m();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f57093d.f57089q = biddingIntermediateMaterialBean;
            this.f57093d.f57086n.f61881h.bindNativeView(this.f57093d.f57091s, this.f57093d.f57088p, biddingIntermediateMaterialBean);
            this.f57093d.f57087o.set(false);
            this.f57093d.m();
            Function1 access$getAdCallback$p = this.f57093d.f57082j;
            if (access$getAdCallback$p != null) {
                access$getAdCallback$p.invoke(Boolean.TRUE);
            }
        }

        public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.l(biddingIntermediateMaterialBean);
            b access$getListener$p = this.f57093d.f57083k;
            if (access$getListener$p != null) {
                access$getListener$p.onSuccess();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ResolutionAdView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void g(ResolutionAdView resolutionAdView, View view) {
        resolutionAdView.loadAd();
    }

    private final ObjectAnimator getRefreshAnimator() {
        Object value = this.f57090r.getValue();
        Intrinsics.g(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    /* access modifiers changed from: private */
    public static final void h(ResolutionAdView resolutionAdView, View view) {
        resolutionAdView.loadAd();
    }

    /* access modifiers changed from: private */
    public static final void i(ResolutionAdView resolutionAdView, View view) {
        NativeWrapperAdView.simulatingClick$default(resolutionAdView.f57086n.f61881h, resolutionAdView.f57089q, resolutionAdView.f57088p, (u) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void j(ResolutionAdView resolutionAdView, View view) {
        NativeWrapperAdView.simulatingClick$default(resolutionAdView.f57086n.f61881h, resolutionAdView.f57089q, resolutionAdView.f57088p, (u) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final ObjectAnimator k(ResolutionAdView resolutionAdView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(resolutionAdView.f57086n.f61875b, "rotation", new float[]{0.0f, 360.0f});
        ofFloat.setDuration(800);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setRepeatCount(-1);
        return ofFloat;
    }

    private final void l() {
        if (!getRefreshAnimator().isRunning()) {
            getRefreshAnimator().start();
        }
    }

    /* access modifiers changed from: private */
    public final void m() {
        getRefreshAnimator().cancel();
        this.f57086n.f61875b.setRotation(0.0f);
    }

    public final void loadAd() {
        if (this.f57091s == null) {
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f57091s = biddingNativeManager;
            biddingNativeManager.O0("TreasureNativeAdScene");
            BiddingNativeManager biddingNativeManager2 = this.f57091s;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.M0(d.f51589a.a(this.f57084l));
            }
            BiddingNativeManager biddingNativeManager3 = this.f57091s;
            if (biddingNativeManager3 != null) {
                biddingNativeManager3.N0(this.f57092t);
            }
        }
        if (!this.f57087o.get()) {
            this.f57087o.set(true);
            l();
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ResolutionAdView$loadAd$1(this, (Continuation<? super ResolutionAdView$loadAd$1>) null), 3, (Object) null);
        }
    }

    public final void onDestroy() {
        getRefreshAnimator().cancel();
        BiddingNativeManager biddingNativeManager = this.f57091s;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
    }

    public final void setAdCallback(Function1<? super Boolean, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f57082j = function1;
    }

    public final void setAdModule(AdModule adModule) {
        String str;
        this.f57085m = adModule;
        if (adModule != null) {
            str = adModule.getAdStyle();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "THREE_IN_ONE_AD_BUTTON_STYLE_VERTICAL")) {
            this.f57086n.f61878e.setVisibility(0);
        } else if (Intrinsics.c(str, "THREE_IN_ONE_AD_BUTTON_STYLE_SMALL")) {
            this.f57086n.f61877d.setVisibility(0);
        }
    }

    public final void setGenre(String str) {
        this.f57084l = str;
    }

    public final void setListener(b bVar) {
        this.f57083k = bVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ResolutionAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ResolutionAdView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ResolutionAdView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        s c11 = s.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f57086n = c11;
        c11.f61879f.setOnClickListener(new f(this));
        c11.f61880g.setOnClickListener(new g(this));
        c11.f61882i.setOnClickListener(new h(this));
        c11.f61883j.setOnClickListener(new i(this));
        this.f57087o = new AtomicBoolean(false);
        this.f57088p = new e(context);
        this.f57090r = LazyKt.b(new j(this));
        this.f57092t = new a(this);
    }
}
