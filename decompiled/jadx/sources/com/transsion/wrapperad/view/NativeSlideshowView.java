package com.transsion.wrapperad.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.strategy.r;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\f2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\u0010J\u0019\u0010&\u001a\u00020%2\b\b\u0002\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\f2\b\b\u0002\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020#H\u0002¢\u0006\u0004\b+\u0010)J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u001fJ\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u001fR\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u00105\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u00107R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u00107R\u0014\u0010=\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010E¨\u0006I"}, d2 = {"Lcom/transsion/wrapperad/view/NativeSlideshowView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "sceneId", "", "setSceneId", "(Ljava/lang/String;)V", "getSceneId", "()Ljava/lang/String;", "Landroid/view/View;", "referenceView", "setReferenceView", "(Landroid/view/View;)V", "getReferenceView", "()Landroid/view/View;", "", "", "ctxMap", "setCtxMap", "(Ljava/util/Map;)V", "getCtxMap", "()Ljava/util/Map;", "initAd", "()V", "affirm", "destroy", "getClassTag", "", "isFail", "", "c", "(Z)J", "i", "(Z)V", "isIgnore", "e", "g", "d", "a", "Ljava/lang/String;", "mSceneId", "b", "Landroid/view/View;", "mReferenceView", "Ljava/util/Map;", "mCtxMap", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "topNative", "bottomNative", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "mHandler", "J", "loadFailCount", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "postAdDelayed", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "vBottom", "j", "vTop", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NativeSlideshowView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private String f70377a;

    /* renamed from: b  reason: collision with root package name */
    private View f70378b;

    /* renamed from: c  reason: collision with root package name */
    private Map f70379c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingNativeManager f70380d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingNativeManager f70381e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final Handler f70382f;

    /* renamed from: g  reason: collision with root package name */
    private long f70383g;

    /* renamed from: h  reason: collision with root package name */
    private final Function0 f70384h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public NativeWrapperAdView f70385i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public NativeWrapperAdView f70386j;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeSlideshowView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final long c(boolean z10) {
        if (z10) {
            this.f70383g++;
        } else {
            this.f70383g = 1;
        }
        long j11 = this.f70383g;
        return ((long) (a.f51559a.n(getSceneId()) * 1000)) * j11 * j11;
    }

    private final void d() {
        AppCompatActivity appCompatActivity;
        if (this.f70381e == null) {
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f70381e = biddingNativeManager;
            biddingNativeManager.O0(getSceneId());
            BiddingNativeManager biddingNativeManager2 = this.f70380d;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.M0(getCtxMap());
            }
            BiddingNativeManager biddingNativeManager3 = this.f70381e;
            if (biddingNativeManager3 != null) {
                biddingNativeManager3.N0(new NativeSlideshowView$loadBottomAd$1(this));
            }
        }
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            t1 unused = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new NativeSlideshowView$loadBottomAd$2$1(this, (Continuation<? super NativeSlideshowView$loadBottomAd$2$1>) null), 3, (Object) null);
        }
    }

    private final void e(boolean z10) {
        if (r.f51598a.j(this) || z10) {
            NativeWrapperAdView nativeWrapperAdView = this.f70386j;
            if (nativeWrapperAdView == null || nativeWrapperAdView.getVisibility() != 8) {
                d();
            } else {
                g();
            }
        } else {
            j(this, false, 1, (Object) null);
        }
    }

    static /* synthetic */ void f(NativeSlideshowView nativeSlideshowView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        nativeSlideshowView.e(z10);
    }

    private final void g() {
        AppCompatActivity appCompatActivity;
        if (this.f70380d == null) {
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f70380d = biddingNativeManager;
            biddingNativeManager.O0(getSceneId());
            BiddingNativeManager biddingNativeManager2 = this.f70380d;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.M0(getCtxMap());
            }
            BiddingNativeManager biddingNativeManager3 = this.f70380d;
            if (biddingNativeManager3 != null) {
                biddingNativeManager3.N0(new NativeSlideshowView$loadTopAd$1(this));
            }
        }
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            t1 unused = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new NativeSlideshowView$loadTopAd$2$1(this, (Continuation<? super NativeSlideshowView$loadTopAd$2$1>) null), 3, (Object) null);
        }
    }

    private final String getClassTag() {
        String simpleName = NativeSlideshowView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public static final Unit h(NativeSlideshowView nativeSlideshowView) {
        f(nativeSlideshowView, false, 1, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void i(boolean z10) {
        this.f70382f.postDelayed(new l(this.f70384h), c(z10));
    }

    static /* synthetic */ void j(NativeSlideshowView nativeSlideshowView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        nativeSlideshowView.i(z10);
    }

    /* access modifiers changed from: private */
    public static final void k(Function0 function0) {
        function0.invoke();
    }

    public final void destroy() {
        BiddingNativeManager biddingNativeManager = this.f70380d;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        BiddingNativeManager biddingNativeManager2 = this.f70381e;
        if (biddingNativeManager2 != null) {
            biddingNativeManager2.V();
        }
        this.f70382f.removeCallbacksAndMessages((Object) null);
    }

    public final Map<String, Object> getCtxMap() {
        Map<String, Object> map = this.f70379c;
        if (map == null) {
            return MapsKt.h();
        }
        return map;
    }

    public final View getReferenceView() {
        return this.f70378b;
    }

    public final String getSceneId() {
        return this.f70377a;
    }

    public final void initAd() {
        e(true);
    }

    public final void setCtxMap(Map<String, ? extends Object> map) {
        this.f70379c = map;
    }

    public final void setReferenceView(View view) {
        this.f70378b = view;
    }

    public final void setSceneId(String str) {
        this.f70377a = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeSlideshowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NativeSlideshowView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeSlideshowView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f70382f = new Handler(Looper.getMainLooper());
        this.f70383g = 1;
        this.f70384h = new k(this);
        View inflate = LayoutInflater.from(context).inflate(R$layout.view_native_slideshow_layout, this, false);
        this.f70386j = (NativeWrapperAdView) inflate.findViewById(R$id.vTop);
        this.f70385i = (NativeWrapperAdView) inflate.findViewById(R$id.vBottom);
        addView(inflate);
    }

    public final void affirm() {
    }
}
