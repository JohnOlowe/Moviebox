package com.transsion.rewardscenter.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$mipmap;
import com.transsion.rewardscenterapi.PrizeFlow;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import vp.f;
import xp.b;
import xp.c;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001$B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\fH\u0014¢\u0006\u0004\b\"\u0010\u0010J\u000f\u0010#\u001a\u00020\fH\u0014¢\u0006\u0004\b#\u0010\u0010R\u0014\u0010&\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010%R\u0016\u0010+\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010%R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010.R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010<¨\u0006@"}, d2 = {"Lcom/transsion/rewardscenter/view/PrizeFlowView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "root", "", "d", "(Landroid/view/View;)V", "g", "()V", "k", "h", "Lvp/f;", "binding", "Lcom/transsion/rewardscenterapi/PrizeFlow;", "flow", "e", "(Lvp/f;Lcom/transsion/rewardscenterapi/PrizeFlow;)V", "", "name", "f", "(Ljava/lang/String;)Ljava/lang/String;", "", "flows", "setPrizeFlows", "(Ljava/util/List;)V", "destroy", "onAttachedToWindow", "onDetachedFromWindow", "a", "Lvp/f;", "bindingA", "b", "bindingB", "c", "current", "next", "Ljava/util/List;", "prizeFlows", "I", "currentIndex", "", "Z", "isRunning", "Landroid/view/animation/DecelerateInterpolator;", "Landroid/view/animation/DecelerateInterpolator;", "interpolator", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "ticker", "startRunnable", "Companion", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PrizeFlowView extends FrameLayout {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final f f60169a;

    /* renamed from: b  reason: collision with root package name */
    private final f f60170b;

    /* renamed from: c  reason: collision with root package name */
    private f f60171c;

    /* renamed from: d  reason: collision with root package name */
    private f f60172d;

    /* renamed from: e  reason: collision with root package name */
    private List f60173e;

    /* renamed from: f  reason: collision with root package name */
    private int f60174f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f60175g;

    /* renamed from: h  reason: collision with root package name */
    private final DecelerateInterpolator f60176h;

    /* renamed from: i  reason: collision with root package name */
    private final Handler f60177i;

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f60178j;

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f60179k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PrizeFlowView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void d(View view) {
        ViewGroup viewGroup;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    private final void e(f fVar, PrizeFlow prizeFlow) {
        fVar.f63958d.setText(f(prizeFlow.getUserName()));
        fVar.f63957c.setText(prizeFlow.getPrizeName());
        f.a aVar = ej.f.f61182a;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        f.b i11 = aVar.m(context).g(prizeFlow.getAvatar()).i(R$mipmap.profile_default_avatar);
        ShapeableImageView shapeableImageView = fVar.f63956b;
        Intrinsics.g(shapeableImageView, "ivAvatar");
        i11.d(shapeableImageView);
    }

    private final String f(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() <= 3) {
            return str;
        }
        String y12 = StringsKt.y1(str, 2);
        String M = StringsKt.M("*", Math.min(str.length() - 3, 6));
        char w12 = StringsKt.w1(str);
        return y12 + M + w12;
    }

    private final void g() {
        this.f60175g = true;
        this.f60177i.postDelayed(this.f60178j, 3000);
    }

    private final void h() {
        float height = (float) getHeight();
        this.f60171c.getRoot().animate().translationY(-height).setDuration(400).setInterpolator(this.f60176h).start();
        this.f60172d.getRoot().animate().translationY(0.0f).setDuration(400).setInterpolator(this.f60176h).withEndAction(new c(this, height)).start();
    }

    /* access modifiers changed from: private */
    public static final void i(PrizeFlowView prizeFlowView, float f11) {
        if (prizeFlowView.f60175g) {
            int size = (prizeFlowView.f60174f + 1) % prizeFlowView.f60173e.size();
            prizeFlowView.f60174f = size;
            vp.f fVar = prizeFlowView.f60171c;
            List list = prizeFlowView.f60173e;
            prizeFlowView.e(fVar, (PrizeFlow) list.get((size + 1) % list.size()));
            prizeFlowView.f60171c.getRoot().setTranslationY(f11);
            vp.f fVar2 = prizeFlowView.f60171c;
            prizeFlowView.f60171c = prizeFlowView.f60172d;
            prizeFlowView.f60172d = fVar2;
            prizeFlowView.g();
        }
    }

    /* access modifiers changed from: private */
    public static final void j(PrizeFlowView prizeFlowView) {
        vp.f fVar = prizeFlowView.f60169a;
        prizeFlowView.f60171c = fVar;
        prizeFlowView.f60172d = prizeFlowView.f60170b;
        prizeFlowView.e(fVar, (PrizeFlow) prizeFlowView.f60173e.get(prizeFlowView.f60174f));
        prizeFlowView.f60171c.getRoot().setTranslationY(0.0f);
        if (prizeFlowView.f60173e.size() >= 2) {
            vp.f fVar2 = prizeFlowView.f60172d;
            List list = prizeFlowView.f60173e;
            prizeFlowView.e(fVar2, (PrizeFlow) list.get((prizeFlowView.f60174f + 1) % list.size()));
            prizeFlowView.f60172d.getRoot().setTranslationY((float) prizeFlowView.getMeasuredHeight());
            prizeFlowView.g();
        }
    }

    private final void k() {
        this.f60175g = false;
        removeCallbacks(this.f60179k);
        this.f60177i.removeCallbacks(this.f60178j);
        this.f60169a.getRoot().animate().cancel();
        this.f60170b.getRoot().animate().cancel();
    }

    /* access modifiers changed from: private */
    public static final void l(PrizeFlowView prizeFlowView) {
        prizeFlowView.h();
    }

    public final void destroy() {
        k();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f60173e.isEmpty() && !this.f60175g) {
            post(this.f60179k);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    public final void setPrizeFlows(List<PrizeFlow> list) {
        Intrinsics.h(list, "flows");
        if (!list.isEmpty()) {
            k();
            this.f60173e = list;
            this.f60174f = 0;
            removeAllViews();
            ConstraintLayout b11 = this.f60169a.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            d(b11);
            if (list.size() >= 2) {
                ConstraintLayout b12 = this.f60170b.getRoot();
                Intrinsics.g(b12, "getRoot(...)");
                d(b12);
            }
            post(this.f60179k);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PrizeFlowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PrizeFlowView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PrizeFlowView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        vp.f c11 = vp.f.c(LayoutInflater.from(context));
        Intrinsics.g(c11, "inflate(...)");
        this.f60169a = c11;
        vp.f c12 = vp.f.c(LayoutInflater.from(context));
        Intrinsics.g(c12, "inflate(...)");
        this.f60170b = c12;
        this.f60171c = c11;
        this.f60172d = c12;
        this.f60173e = CollectionsKt.l();
        this.f60176h = new DecelerateInterpolator();
        this.f60177i = new Handler(Looper.getMainLooper());
        this.f60178j = new xp.a(this);
        this.f60179k = new b(this);
        setClipChildren(true);
    }
}
