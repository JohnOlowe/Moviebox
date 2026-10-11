package com.transsion.wrapperad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.gyf.immersionbar.ImmersionBar;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.ScrollDetectFrameLayout;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import cy.b;
import java.util.concurrent.CancellationException;
import jg.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ti.q;

@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001;\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0012\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\nJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\nJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/transsion/wrapperad/view/DownloadTopIrregularView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "d", "()V", "b", "f", "e", "Landroid/view/ViewGroup;", "geminiViewGroup", "Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycleScope", "setViewGroup", "(Landroid/view/ViewGroup;Landroidx/lifecycle/LifecycleCoroutineScope;)V", "", "deltaX", "deltaY", "Lcom/transsion/ad/view/ScrollDetectFrameLayout$ScrollDirection;", "direction", "onScroll", "(FFLcom/transsion/ad/view/ScrollDetectFrameLayout$ScrollDirection;)V", "loadAd", "showAd", "destroy", "Lkotlinx/coroutines/t1;", "a", "Lkotlinx/coroutines/t1;", "job", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "closeImg", "c", "Landroid/view/ViewGroup;", "mGeminiViewGroup", "Lcom/transsion/ad/view/ScrollDetectFrameLayout$ScrollDirection;", "currentDirection", "Landroidx/lifecycle/LifecycleCoroutineScope;", "mLifecycleScope", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "nativeWrapperAdView", "Lcom/transsion/ad/bidding/base/r;", "g", "Lcom/transsion/ad/bidding/base/r;", "nativeViewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "h", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "mMaxEcpmObject", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "i", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adManager", "com/transsion/wrapperad/view/DownloadTopIrregularView$a", "j", "Lcom/transsion/wrapperad/view/DownloadTopIrregularView$a;", "adListener", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadTopIrregularView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private t1 f70366a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f70367b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public ViewGroup f70368c;

    /* renamed from: d  reason: collision with root package name */
    private ScrollDetectFrameLayout.ScrollDirection f70369d;

    /* renamed from: e  reason: collision with root package name */
    private LifecycleCoroutineScope f70370e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final NativeWrapperAdView f70371f;

    /* renamed from: g  reason: collision with root package name */
    private r f70372g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f70373h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public BiddingNativeManager f70374i;

    /* renamed from: j  reason: collision with root package name */
    private final a f70375j;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DownloadTopIrregularView f70376d;

        a(DownloadTopIrregularView downloadTopIrregularView) {
            this.f70376d = downloadTopIrregularView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f70376d.f70373h = null;
            this.f70376d.setVisibility(8);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f70376d.f70373h = biddingIntermediateMaterialBean;
            this.f70376d.showAd();
            this.f70376d.f();
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f70376d.f70373h = null;
            this.f70376d.setVisibility(8);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadTopIrregularView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void b() {
        q qVar = q.f63668a;
        qVar.a(this.f70371f);
        addView(this.f70371f);
        this.f70367b.setImageResource(R$mipmap.ad_irregular_close);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a0.a(20.0f), a0.a(20.0f));
        layoutParams.gravity = 8388629;
        layoutParams.setMarginEnd(a0.a(12.0f));
        this.f70367b.setOnClickListener(new j(this));
        qVar.a(this.f70367b);
        addView(this.f70367b, layoutParams);
    }

    /* access modifiers changed from: private */
    public static final void c(DownloadTopIrregularView downloadTopIrregularView, View view) {
        downloadTopIrregularView.destroy();
    }

    private final void d() {
        BiddingNativeManager biddingNativeManager = this.f70374i;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f70374i = null;
    }

    private final void e() {
        ViewGroup.LayoutParams layoutParams;
        int statusBarHeight = ImmersionBar.getStatusBarHeight(getContext());
        ViewGroup viewGroup = this.f70368c;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = statusBarHeight;
            ViewGroup viewGroup2 = this.f70368c;
            if (viewGroup2 != null) {
                viewGroup2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void f() {
        ViewGroup.LayoutParams layoutParams;
        int e11 = (y.e() * 3) / 10;
        setLayoutParams(new FrameLayout.LayoutParams(-1, e11));
        c.k(this.f70371f);
        ViewGroup viewGroup = this.f70368c;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = e11;
            ViewGroup viewGroup2 = this.f70368c;
            if (viewGroup2 != null) {
                viewGroup2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void destroy() {
        d();
        this.f70373h = null;
        removeAllViews();
        e();
    }

    public final void loadAd() {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        if (this.f70373h == null) {
            if (this.f70374i == null) {
                BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
                this.f70374i = biddingNativeManager;
                biddingNativeManager.O0("TabDownloadTopIrregularScene");
                BiddingNativeManager biddingNativeManager2 = this.f70374i;
                if (biddingNativeManager2 != null) {
                    biddingNativeManager2.N0(this.f70375j);
                }
                b();
            }
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new DownloadTopIrregularView$loadAd$1(this, (Continuation<? super DownloadTopIrregularView$loadAd$1>) null), 3, (Object) null);
            }
        }
    }

    public final void onScroll(float f11, float f12, ScrollDetectFrameLayout.ScrollDirection scrollDirection) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.h(scrollDirection, "direction");
        if (this.f70373h != null && this.f70369d != scrollDirection) {
            this.f70369d = scrollDirection;
            t1 t1Var = this.f70366a;
            t1 t1Var2 = null;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            ViewGroup viewGroup = this.f70368c;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                int statusBarHeight = ImmersionBar.getStatusBarHeight(getContext());
                int height = getHeight();
                int i11 = marginLayoutParams.topMargin;
                if (i11 > 0) {
                    if (scrollDirection == ScrollDetectFrameLayout.ScrollDirection.UP) {
                        LifecycleCoroutineScope lifecycleCoroutineScope = this.f70370e;
                        if (lifecycleCoroutineScope != null) {
                            t1Var2 = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DownloadTopIrregularView$onScroll$1(i11, statusBarHeight, this, marginLayoutParams, (Continuation<? super DownloadTopIrregularView$onScroll$1>) null), 3, (Object) null);
                        }
                        this.f70366a = t1Var2;
                        return;
                    }
                    LifecycleCoroutineScope lifecycleCoroutineScope2 = this.f70370e;
                    if (lifecycleCoroutineScope2 != null) {
                        t1Var2 = k.d(lifecycleCoroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new DownloadTopIrregularView$onScroll$2(this, height, i11, marginLayoutParams, (Continuation<? super DownloadTopIrregularView$onScroll$2>) null), 3, (Object) null);
                    }
                    this.f70366a = t1Var2;
                }
            }
        }
    }

    public final void setViewGroup(ViewGroup viewGroup, LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.h(lifecycleCoroutineScope, "lifecycleScope");
        this.f70368c = viewGroup;
        this.f70370e = lifecycleCoroutineScope;
        e();
    }

    public final void showAd() {
        if (this.f70372g == null) {
            b bVar = b.f72870a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            this.f70372g = bVar.a(context, "TabDownloadTopIrregularScene");
        }
        this.f70371f.bindNativeView(this.f70374i, this.f70372g, this.f70373h);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DownloadTopIrregularView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadTopIrregularView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f70367b = new ImageView(context);
        this.f70371f = new NativeWrapperAdView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        this.f70375j = new a(this);
    }
}
