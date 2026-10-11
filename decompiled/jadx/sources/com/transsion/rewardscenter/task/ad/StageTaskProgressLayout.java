package com.transsion.rewardscenter.task.ad;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import androidx.core.view.GravityCompat;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.R$mipmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import vp.j;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\fJ\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u001b¢\u0006\u0004\b$\u0010\u001eJ\u0015\u0010%\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u001aJ\u0015\u0010&\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b&\u0010\u001eJ\u0017\u0010'\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b'\u0010\"J\u0015\u0010(\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u001b¢\u0006\u0004\b(\u0010\u001eJ\u0015\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u001aJ\u0015\u0010+\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u001aJ\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010\fJ\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010\fJ\u000f\u0010.\u001a\u00020\nH\u0014¢\u0006\u0004\b.\u0010\fJ\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u001aR\u0016\u00104\u001a\u0002018\u0002@\u0002X.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u00106R#\u0010F\u001a\n A*\u0004\u0018\u00010@0@8BX\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/transsion/rewardscenter/task/ad/StageTaskProgressLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "m", "()V", "Landroid/widget/ProgressBar;", "progressBar", "backgroundColor", "progressColor", "n", "(Landroid/widget/ProgressBar;II)V", "Landroid/graphics/drawable/LayerDrawable;", "l", "(II)Landroid/graphics/drawable/LayerDrawable;", "startFirstStageAnimation", "stopFirstStageAnimation", "progress", "setFirstStageProgress", "(I)V", "", "text", "setFirstStageText", "(Ljava/lang/String;)V", "", "defaultIcon", "setFirstStagePointIcon", "(Z)V", "points", "setFirstStagePoints", "setSecondStageProgress", "setSecondStageText", "setSecondStagePointIcon", "setSecondStagePoints", "color", "setTitleTextColor", "setPointTextColor", "complete", "reset", "onDetachedFromWindow", "layoutDirection", "onRtlPropertiesChanged", "Lvp/j;", "a", "Lvp/j;", "binding", "b", "I", "colorBackground", "c", "colorProgress", "d", "colorCompleted", "e", "colorTitle", "f", "colorPoint", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "g", "Lkotlin/Lazy;", "getAnimator", "()Landroid/animation/ValueAnimator;", "animator", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StageTaskProgressLayout extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private j f59921a;

    /* renamed from: b  reason: collision with root package name */
    private int f59922b;

    /* renamed from: c  reason: collision with root package name */
    private int f59923c;

    /* renamed from: d  reason: collision with root package name */
    private int f59924d;

    /* renamed from: e  reason: collision with root package name */
    private int f59925e;

    /* renamed from: f  reason: collision with root package name */
    private int f59926f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f59927g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StageTaskProgressLayout(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final ValueAnimator getAnimator() {
        return (ValueAnimator) this.f59927g.getValue();
    }

    /* access modifiers changed from: private */
    public static final ValueAnimator j(StageTaskProgressLayout stageTaskProgressLayout) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(2000);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.addUpdateListener(new f0(stageTaskProgressLayout));
        return ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void k(StageTaskProgressLayout stageTaskProgressLayout, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        j jVar = stageTaskProgressLayout.f59921a;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        ProgressBar progressBar = jVar.f63981h;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        progressBar.setProgress((int) (((Float) animatedValue).floatValue() * ((float) 100)));
    }

    private final LayerDrawable l(int i11, int i12) {
        float a11 = (float) a0.a(2.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(a11);
        gradientDrawable.setColor(i11);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(a11);
        gradientDrawable2.setColor(i12);
        return new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, GravityCompat.START, 1)});
    }

    private final void m() {
        j jVar = this.f59921a;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        ProgressBar progressBar = jVar.f63981h;
        Intrinsics.g(progressBar, "progress1");
        n(progressBar, this.f59922b, this.f59923c);
        j jVar3 = this.f59921a;
        if (jVar3 == null) {
            Intrinsics.z("binding");
        } else {
            jVar2 = jVar3;
        }
        ProgressBar progressBar2 = jVar2.f63982i;
        Intrinsics.g(progressBar2, "progress2");
        n(progressBar2, this.f59922b, this.f59923c);
    }

    private final void n(ProgressBar progressBar, int i11, int i12) {
        progressBar.setProgressDrawable(l(i11, i12));
    }

    public static /* synthetic */ void setFirstStagePointIcon$default(StageTaskProgressLayout stageTaskProgressLayout, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        stageTaskProgressLayout.setFirstStagePointIcon(z10);
    }

    public static /* synthetic */ void setSecondStagePointIcon$default(StageTaskProgressLayout stageTaskProgressLayout, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        stageTaskProgressLayout.setSecondStagePointIcon(z10);
    }

    public final void complete() {
        setFirstStagePointIcon$default(this, false, 1, (Object) null);
        setSecondStagePointIcon$default(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getAnimator().cancel();
    }

    public void onRtlPropertiesChanged(int i11) {
        float f11;
        super.onRtlPropertiesChanged(i11);
        if (i11 == 1) {
            f11 = -1.0f;
        } else {
            f11 = 1.0f;
        }
        j jVar = this.f59921a;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63981h.setScaleX(f11);
        j jVar3 = this.f59921a;
        if (jVar3 == null) {
            Intrinsics.z("binding");
        } else {
            jVar2 = jVar3;
        }
        jVar2.f63982i.setScaleX(f11);
    }

    public final void reset() {
        m();
        setFirstStageProgress(0);
        setSecondStageProgress(0);
        setTitleTextColor(this.f59925e);
        setPointTextColor(this.f59926f);
        setFirstStagePointIcon(true);
        setSecondStagePointIcon(true);
    }

    public final void setFirstStagePointIcon(boolean z10) {
        j jVar = null;
        if (z10) {
            j jVar2 = this.f59921a;
            if (jVar2 == null) {
                Intrinsics.z("binding");
            } else {
                jVar = jVar2;
            }
            jVar.f63977d.setImageResource(R$mipmap.ic_points);
            return;
        }
        j jVar3 = this.f59921a;
        if (jVar3 == null) {
            Intrinsics.z("binding");
        } else {
            jVar = jVar3;
        }
        jVar.f63977d.setImageResource(R$mipmap.ic_points_done);
    }

    public final void setFirstStagePoints(String str) {
        Intrinsics.h(str, "points");
        j jVar = this.f59921a;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63979f.setText(str);
    }

    public final void setFirstStageProgress(int i11) {
        j jVar = this.f59921a;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63981h.setProgress(RangesKt.m(i11, 0, 100));
    }

    public final void setFirstStageText(String str) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        j jVar = this.f59921a;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63983j.setText(str);
    }

    public final void setPointTextColor(int i11) {
        j jVar = this.f59921a;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63979f.setTextColor(i11);
        j jVar3 = this.f59921a;
        if (jVar3 == null) {
            Intrinsics.z("binding");
        } else {
            jVar2 = jVar3;
        }
        jVar2.f63980g.setTextColor(i11);
    }

    public final void setSecondStagePointIcon(boolean z10) {
        j jVar = null;
        if (z10) {
            j jVar2 = this.f59921a;
            if (jVar2 == null) {
                Intrinsics.z("binding");
            } else {
                jVar = jVar2;
            }
            jVar.f63978e.setImageResource(R$mipmap.ic_points);
            return;
        }
        j jVar3 = this.f59921a;
        if (jVar3 == null) {
            Intrinsics.z("binding");
        } else {
            jVar = jVar3;
        }
        jVar.f63978e.setImageResource(R$mipmap.ic_points_done);
    }

    public final void setSecondStagePoints(String str) {
        Intrinsics.h(str, "points");
        j jVar = this.f59921a;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63980g.setText(str);
    }

    public final void setSecondStageProgress(int i11) {
        j jVar = this.f59921a;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63982i.setProgress(RangesKt.m(i11, 0, 100));
    }

    public final void setSecondStageText(String str) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        j jVar = this.f59921a;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63984k.setText(str);
    }

    public final void setTitleTextColor(int i11) {
        j jVar = this.f59921a;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f63983j.setTextColor(i11);
        j jVar3 = this.f59921a;
        if (jVar3 == null) {
            Intrinsics.z("binding");
        } else {
            jVar2 = jVar3;
        }
        jVar2.f63984k.setTextColor(i11);
    }

    public final void startFirstStageAnimation() {
        getAnimator().start();
    }

    public final void stopFirstStageAnimation() {
        getAnimator().cancel();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StageTaskProgressLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StageTaskProgressLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StageTaskProgressLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f59922b = b.getColor(context, R$color.double_progress_bg);
        this.f59923c = b.getColor(context, R$color.double_progress_theme);
        this.f59924d = b.getColor(context, com.tn.lib.widget.R$color.white_50);
        this.f59925e = b.getColor(context, com.tn.lib.widget.R$color.gray_light_70);
        this.f59926f = b.getColor(context, R$color.task_orange);
        this.f59927g = LazyKt.b(new e0(this));
        this.f59921a = j.c(LayoutInflater.from(context), this, true);
        m();
    }
}
