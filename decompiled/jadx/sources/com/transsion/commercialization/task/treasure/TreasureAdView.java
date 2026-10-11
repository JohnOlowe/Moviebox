package com.transsion.commercialization.task.treasure;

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
import java.util.concurrent.atomic.AtomicBoolean;
import kk.k;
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

@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001>\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\fR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/transsion/commercialization/task/treasure/TreasureAdView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "h", "()V", "i", "onDestroy", "Lcom/transsion/commercialization/task/treasure/c;", "listener", "setListener", "(Lcom/transsion/commercialization/task/treasure/c;)V", "Lkotlin/Function1;", "", "callback", "setAdCallback", "(Lkotlin/jvm/functions/Function1;)V", "", "genre", "setGenre", "(Ljava/lang/String;)V", "loadAd", "Lkk/k;", "j", "Lkk/k;", "binding", "k", "Lkotlin/jvm/functions/Function1;", "adCallback", "l", "Lcom/transsion/commercialization/task/treasure/c;", "m", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "n", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoading", "Lcom/transsion/commercialization/task/treasure/d;", "o", "Lcom/transsion/commercialization/task/treasure/d;", "viewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "p", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "maxEcpmObject", "Landroid/animation/ObjectAnimator;", "q", "Lkotlin/Lazy;", "getRefreshAnimator", "()Landroid/animation/ObjectAnimator;", "refreshAnimator", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "r", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nativeManager", "com/transsion/commercialization/task/treasure/TreasureAdView$a", "s", "Lcom/transsion/commercialization/task/treasure/TreasureAdView$a;", "nativeListener", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TreasureAdView extends CardView {
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final k f53099j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public Function1 f53100k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public c f53101l;

    /* renamed from: m  reason: collision with root package name */
    private String f53102m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public AtomicBoolean f53103n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final d f53104o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f53105p;

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f53106q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public BiddingNativeManager f53107r;

    /* renamed from: s  reason: collision with root package name */
    private final a f53108s;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TreasureAdView f53109d;

        a(TreasureAdView treasureAdView) {
            this.f53109d = treasureAdView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f53109d.f53103n.set(false);
            Function1 access$getAdCallback$p = this.f53109d.f53100k;
            if (access$getAdCallback$p != null) {
                access$getAdCallback$p.invoke(Boolean.FALSE);
            }
            this.f53109d.i();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f53109d.f53105p = biddingIntermediateMaterialBean;
            this.f53109d.f53099j.f62387d.bindNativeView(this.f53109d.f53107r, this.f53109d.f53104o, biddingIntermediateMaterialBean);
            this.f53109d.f53103n.set(false);
            this.f53109d.i();
            Function1 access$getAdCallback$p = this.f53109d.f53100k;
            if (access$getAdCallback$p != null) {
                access$getAdCallback$p.invoke(Boolean.TRUE);
            }
        }

        public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.l(biddingIntermediateMaterialBean);
            c access$getListener$p = this.f53109d.f53101l;
            if (access$getListener$p != null) {
                access$getListener$p.a();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TreasureAdView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void e(TreasureAdView treasureAdView, View view) {
        treasureAdView.loadAd();
        c cVar = treasureAdView.f53101l;
        if (cVar != null) {
            cVar.b();
        }
    }

    /* access modifiers changed from: private */
    public static final void f(TreasureAdView treasureAdView, View view) {
        NativeWrapperAdView.simulatingClick$default(treasureAdView.f53099j.f62387d, treasureAdView.f53105p, treasureAdView.f53104o, (u) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final ObjectAnimator g(TreasureAdView treasureAdView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(treasureAdView.f53099j.f62385b, "rotation", new float[]{0.0f, 360.0f});
        ofFloat.setDuration(800);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setRepeatCount(-1);
        return ofFloat;
    }

    private final ObjectAnimator getRefreshAnimator() {
        Object value = this.f53106q.getValue();
        Intrinsics.g(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    private final void h() {
        if (!getRefreshAnimator().isRunning()) {
            getRefreshAnimator().start();
        }
    }

    /* access modifiers changed from: private */
    public final void i() {
        getRefreshAnimator().cancel();
        this.f53099j.f62385b.setRotation(0.0f);
    }

    public final void loadAd() {
        if (this.f53107r == null) {
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f53107r = biddingNativeManager;
            biddingNativeManager.O0("TreasureNativeAdScene");
            BiddingNativeManager biddingNativeManager2 = this.f53107r;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.M0(d.f51589a.a(this.f53102m));
            }
            BiddingNativeManager biddingNativeManager3 = this.f53107r;
            if (biddingNativeManager3 != null) {
                biddingNativeManager3.N0(this.f53108s);
            }
        }
        if (!this.f53103n.get()) {
            this.f53103n.set(true);
            h();
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new TreasureAdView$loadAd$1(this, (Continuation<? super TreasureAdView$loadAd$1>) null), 3, (Object) null);
        }
    }

    public final void onDestroy() {
        getRefreshAnimator().cancel();
        BiddingNativeManager biddingNativeManager = this.f53107r;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
    }

    public final void setAdCallback(Function1<? super Boolean, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f53100k = function1;
    }

    public final void setGenre(String str) {
        this.f53102m = str;
    }

    public final void setListener(c cVar) {
        this.f53101l = cVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TreasureAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TreasureAdView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TreasureAdView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        k c11 = k.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f53099j = c11;
        c11.f62386c.setOnClickListener(new e(this));
        c11.f62388e.setOnClickListener(new f(this));
        this.f53103n = new AtomicBoolean(false);
        this.f53104o = new d(context);
        this.f53106q = LazyKt.b(new g(this));
        this.f53108s = new a(this);
    }
}
