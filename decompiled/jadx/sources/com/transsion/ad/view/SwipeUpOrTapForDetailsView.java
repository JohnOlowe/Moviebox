package com.transsion.ad.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.scene.a;
import com.transsion.ad.strategy.r;
import ji.d0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import vi.c;
import vi.d;
import vi.e;
import vi.f;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0013J\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0013J\u0015\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/transsion/ad/view/SwipeUpOrTapForDetailsView;", "Landroid/widget/FrameLayout;", "Lcom/transsion/ad/strategy/r$a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "targetView", "Landroid/widget/ImageView;", "imageView", "", "g", "(Landroid/view/View;Landroid/widget/ImageView;)V", "onDetachedFromWindow", "()V", "", "isVisible", "onVisibilityChanged", "(Z)V", "getVisibilityView", "()Landroid/view/View;", "open", "close", "", "sceneId", "setSceneID", "(Ljava/lang/String;)V", "Lji/d0;", "a", "Lji/d0;", "binding", "Landroid/animation/AnimatorSet;", "b", "Landroid/animation/AnimatorSet;", "animatorSet", "Ljava/lang/Runnable;", "c", "Ljava/lang/Runnable;", "pendingStartRunnable", "d", "Ljava/lang/String;", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SwipeUpOrTapForDetailsView extends FrameLayout implements r.a {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f51768a;

    /* renamed from: b  reason: collision with root package name */
    private AnimatorSet f51769b;

    /* renamed from: c  reason: collision with root package name */
    private Runnable f51770c;

    /* renamed from: d  reason: collision with root package name */
    private String f51771d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwipeUpOrTapForDetailsView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void e(SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView) {
        AnimatorSet animatorSet = swipeUpOrTapForDetailsView.f51769b;
        if (animatorSet != null) {
            animatorSet.resume();
        }
    }

    /* access modifiers changed from: private */
    public static final void f(SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView) {
        AnimatorSet animatorSet = swipeUpOrTapForDetailsView.f51769b;
        if (animatorSet != null) {
            animatorSet.pause();
        }
    }

    private final void g(View view, ImageView imageView) {
        e eVar = new e(this, view, imageView);
        this.f51770c = eVar;
        view.post(eVar);
    }

    /* access modifiers changed from: private */
    public static final void h(SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView, View view, ImageView imageView) {
        swipeUpOrTapForDetailsView.f51770c = null;
        AnimatorSet animatorSet = swipeUpOrTapForDetailsView.f51769b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        int height = view.getHeight();
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{height, height + 100});
        ofInt.setDuration(1000);
        ofInt.setRepeatCount(-1);
        ofInt.setRepeatMode(2);
        ofInt.addUpdateListener(new f(view));
        imageView.setPivotX((((float) imageView.getWidth()) * ((float) 4)) / ((float) 5));
        imageView.setPivotY(((float) imageView.getHeight()) / 2.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, View.ROTATION, new float[]{0.0f, 50.0f});
        ofFloat.setDuration(1000);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(new Animator[]{ofInt, ofFloat});
        animatorSet2.start();
        swipeUpOrTapForDetailsView.f51769b = animatorSet2;
    }

    /* access modifiers changed from: private */
    public static final void i(View view, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = intValue;
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }

    public final void close() {
        Runnable runnable = this.f51770c;
        if (runnable != null) {
            this.f51768a.f62072b.removeCallbacks(runnable);
        }
        this.f51770c = null;
        AnimatorSet animatorSet = this.f51769b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f51769b = null;
    }

    public double getVisibilityThreshold() {
        return r.a.C0659a.a(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        close();
        r.f51598a.n(this);
    }

    public void onVisibilityChanged(boolean z10) {
        if (z10) {
            AnimatorSet animatorSet = this.f51769b;
            if (animatorSet != null && animatorSet.isPaused()) {
                post(new c(this));
                return;
            }
            return;
        }
        AnimatorSet animatorSet2 = this.f51769b;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            post(new d(this));
        }
    }

    public final void open() {
        if (a.f51559a.v(this.f51771d)) {
            AnimatorSet animatorSet = this.f51769b;
            if (animatorSet == null || !animatorSet.isRunning()) {
                Runnable runnable = this.f51770c;
                if (runnable != null) {
                    this.f51768a.f62072b.removeCallbacks(runnable);
                }
                ArcConstraintLayout arcConstraintLayout = this.f51768a.f62072b;
                Intrinsics.g(arcConstraintLayout, "ArcViewGroup");
                AppCompatImageView appCompatImageView = this.f51768a.f62073c;
                Intrinsics.g(appCompatImageView, "ivIndicator");
                g(arcConstraintLayout, appCompatImageView);
            }
        }
    }

    public final void setSceneID(String str) {
        Intrinsics.h(str, "sceneId");
        this.f51771d = str;
        if (a.f51559a.v(str)) {
            r.f51598a.g(this);
            setVisibility(0);
            return;
        }
        setVisibility(8);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwipeUpOrTapForDetailsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SwipeUpOrTapForDetailsView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwipeUpOrTapForDetailsView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        d0 c11 = d0.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f51768a = c11;
        this.f51771d = "";
    }

    public View getVisibilityView() {
        return this;
    }
}
