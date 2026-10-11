package com.transsion.ad.view.native_ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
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
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ti.g;
import ti.q;

@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u00013\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\nJ\u0017\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0016\u0010\u0018\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/transsion/ad/view/native_ad/BiddingFloatingIrregularAnimationView;", "Lcom/transsion/ad/bidding/base/AbsBiddingBuyOutView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "l", "()V", "p", "q", "o", "Landroid/widget/FrameLayout;", "getMediaContainer", "()Landroid/widget/FrameLayout;", "", "isShowVolumeIcon", "()Z", "", "getLogTag", "()Ljava/lang/String;", "onAdViewDestroy", "isCollapsed", "changeState", "(Z)V", "loadAd", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "mMaxEcpmObject", "Z", "", "r", "F", "currentTranslationX", "s", "Landroid/widget/FrameLayout;", "mediaContainer", "Landroid/widget/ImageView;", "t", "Landroid/widget/ImageView;", "closeImg", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "u", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adManager", "com/transsion/ad/view/native_ad/BiddingFloatingIrregularAnimationView$a", "v", "Lcom/transsion/ad/view/native_ad/BiddingFloatingIrregularAnimationView$a;", "adListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingFloatingIrregularAnimationView extends AbsBiddingBuyOutView {
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f51774p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f51775q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public float f51776r;

    /* renamed from: s  reason: collision with root package name */
    private final FrameLayout f51777s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f51778t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public BiddingNativeManager f51779u;

    /* renamed from: v  reason: collision with root package name */
    private final a f51780v;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularAnimationView f51781d;

        a(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
            this.f51781d = biddingFloatingIrregularAnimationView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f51781d.setVisibility(8);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f51781d.f51774p = biddingIntermediateMaterialBean;
            this.f51781d.setEcpmObject(biddingIntermediateMaterialBean);
            this.f51781d.showMedia();
            this.f51781d.f51778t.setVisibility(0);
            this.f51781d.setVisibility(0);
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularAnimationView f51787a;

        e(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
            this.f51787a = biddingFloatingIrregularAnimationView;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0) {
                this.f51787a.changeState(false);
            } else if (i11 == 1) {
                this.f51787a.changeState(true);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingFloatingIrregularAnimationView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void l() {
        q qVar = q.f63668a;
        qVar.a(this.f51777s);
        addView(this.f51777s);
        this.f51778t.setImageResource(R$mipmap.ad_irregular_close);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a0.a(16.0f), a0.a(16.0f));
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END;
        this.f51778t.setVisibility(8);
        this.f51778t.setOnClickListener(new b(this));
        qVar.a(this.f51778t);
        addView(this.f51778t, layoutParams);
        setOnClickListener(new g(0, new c(this), 1, (DefaultConstructorMarker) null));
    }

    /* access modifiers changed from: private */
    public static final void m(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        biddingFloatingIrregularAnimationView.o();
    }

    /* access modifiers changed from: private */
    public static final Unit n(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, View view) {
        Intrinsics.h(view, "it");
        if (!biddingFloatingIrregularAnimationView.f51775q) {
            biddingFloatingIrregularAnimationView.onAdClick();
        }
        return Unit.f74408a;
    }

    private final void o() {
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
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f51776r, width, 0.0f, 0.0f);
        translateAnimation.setDuration(300);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new b(this, width));
        startAnimation(translateAnimation);
        destroy();
        BiddingNativeManager biddingNativeManager = this.f51779u;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f51779u = null;
        this.f51777s.removeAllViews();
        this.f51774p = null;
        this.f51775q = true;
    }

    private final void p() {
        float width = ((float) (getWidth() * 4)) / 5.0f;
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f51776r, width, 0.0f, 0.0f);
        translateAnimation.setDuration(300);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new c(this, width));
        startAnimation(translateAnimation);
        this.f51775q = true;
        setAlpha(0.4f);
    }

    private final void q() {
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f51776r, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(300);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new d(this));
        startAnimation(translateAnimation);
        this.f51775q = false;
        setAlpha(1.0f);
    }

    public final void changeState(boolean z10) {
        if (this.f51774p != null && z10 != this.f51775q) {
            if (z10) {
                p();
            } else {
                q();
            }
        }
    }

    public String getLogTag() {
        return "ad_fb";
    }

    public FrameLayout getMediaContainer() {
        return this.f51777s;
    }

    public boolean isShowVolumeIcon() {
        return false;
    }

    public final void loadAd() {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        if (this.f51774p == null) {
            if (this.f51779u == null) {
                BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
                this.f51779u = biddingNativeManager;
                biddingNativeManager.O0(getSceneId());
                BiddingNativeManager biddingNativeManager2 = this.f51779u;
                if (biddingNativeManager2 != null) {
                    biddingNativeManager2.N0(this.f51780v);
                }
                setListener(this.f51779u);
            }
            l();
            q();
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

    public final void onAdViewDestroy() {
        BiddingNativeManager biddingNativeManager = this.f51779u;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        removeAllViews();
        destroy();
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new e(this));
        }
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
        this.f51777s = new FrameLayout(context);
        this.f51778t = new ImageView(context);
        this.f51780v = new a(this);
    }

    /* compiled from: source */
    public static final class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularAnimationView f51782a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f51783b;

        b(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f11) {
            this.f51782a = biddingFloatingIrregularAnimationView;
            this.f51783b = f11;
        }

        public void onAnimationEnd(Animation animation) {
            this.f51782a.f51776r = this.f51783b;
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: source */
    public static final class c implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularAnimationView f51784a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f51785b;

        c(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f11) {
            this.f51784a = biddingFloatingIrregularAnimationView;
            this.f51785b = f11;
        }

        public void onAnimationEnd(Animation animation) {
            this.f51784a.f51776r = this.f51785b;
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: source */
    public static final class d implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiddingFloatingIrregularAnimationView f51786a;

        d(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
            this.f51786a = biddingFloatingIrregularAnimationView;
        }

        public void onAnimationEnd(Animation animation) {
            this.f51786a.f51776r = 0.0f;
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }
}
