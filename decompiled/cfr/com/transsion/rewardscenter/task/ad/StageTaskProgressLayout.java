/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.task.ad.e0;
import com.transsion.rewardscenter.task.ad.f0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import vp.j;

public final class StageTaskProgressLayout
extends ConstraintLayout {
    public static final int $stable = 8;
    private j a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private final Lazy g;

    public StageTaskProgressLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public StageTaskProgressLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public StageTaskProgressLayout(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        int n9 = R$color.double_progress_bg;
        this.b = n9 = androidx.core.content.b.getColor((Context)object, n9);
        n9 = R$color.double_progress_theme;
        this.c = n9 = androidx.core.content.b.getColor((Context)object, n9);
        n9 = com.tn.lib.widget.R$color.white_50;
        this.d = n9 = androidx.core.content.b.getColor((Context)object, n9);
        n9 = com.tn.lib.widget.R$color.gray_light_70;
        this.e = n9 = androidx.core.content.b.getColor((Context)object, n9);
        n9 = R$color.task_orange;
        this.f = n9 = androidx.core.content.b.getColor((Context)object, n9);
        object2 = new e0(this);
        this.g = object2 = LazyKt.b((Function0)object2);
        this.a = object = j.c(LayoutInflater.from((Context)object), this, true);
        this.m();
    }

    public /* synthetic */ StageTaskProgressLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final ValueAnimator getAnimator() {
        return (ValueAnimator)this.g.getValue();
    }

    public static /* synthetic */ ValueAnimator h(StageTaskProgressLayout stageTaskProgressLayout) {
        return StageTaskProgressLayout.j(stageTaskProgressLayout);
    }

    public static /* synthetic */ void i(StageTaskProgressLayout stageTaskProgressLayout, ValueAnimator valueAnimator) {
        StageTaskProgressLayout.k(stageTaskProgressLayout, valueAnimator);
    }

    private static final ValueAnimator j(StageTaskProgressLayout stageTaskProgressLayout) {
        Object object = new float[]{0.0f, 1.0f};
        object = ValueAnimator.ofFloat(object);
        object.setDuration(2000L);
        object.setRepeatCount(-1);
        object.setRepeatMode(1);
        f0 f02 = new f0(stageTaskProgressLayout);
        object.addUpdateListener(f02);
        return object;
    }

    private static final void k(StageTaskProgressLayout object, ValueAnimator object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        object = ((StageTaskProgressLayout)object).a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        object = ((j)object).h;
        object2 = ((ValueAnimator)object2).getAnimatedValue();
        Intrinsics.f(object2, "null cannot be cast to non-null type kotlin.Float");
        float f9 = ((Float)object2).floatValue();
        float f10 = 100;
        int n8 = (int)(f9 * f10);
        ((ProgressBar)object).setProgress(n8);
    }

    private final LayerDrawable l(int n8, int n9) {
        float f9 = a0.a(2.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f9);
        gradientDrawable.setColor(n8);
        Drawable drawable2 = new GradientDrawable();
        drawable2.setShape(0);
        drawable2.setCornerRadius(f9);
        drawable2.setColor(n9);
        int n10 = 1;
        ClipDrawable clipDrawable = new ClipDrawable(drawable2, 0x800003, n10);
        Drawable[] drawableArray = new Drawable[2];
        drawableArray[0] = gradientDrawable;
        drawableArray[n10] = clipDrawable;
        drawable2 = new LayerDrawable(drawableArray);
        return drawable2;
    }

    private final void m() {
        Object object = this.a;
        int n8 = 0;
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((j)object).h;
        String string3 = "progress1";
        Intrinsics.g(object, string3);
        int n9 = this.b;
        int n10 = this.c;
        this.n((ProgressBar)object, n9, n10);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((j)object2).i;
        Intrinsics.g(object, "progress2");
        n8 = this.b;
        int n11 = this.c;
        this.n((ProgressBar)object, n8, n11);
    }

    private final void n(ProgressBar progressBar, int n8, int n9) {
        LayerDrawable layerDrawable = this.l(n8, n9);
        progressBar.setProgressDrawable(layerDrawable);
    }

    public static /* synthetic */ void setFirstStagePointIcon$default(StageTaskProgressLayout stageTaskProgressLayout, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        stageTaskProgressLayout.setFirstStagePointIcon(bl);
    }

    public static /* synthetic */ void setSecondStagePointIcon$default(StageTaskProgressLayout stageTaskProgressLayout, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        stageTaskProgressLayout.setSecondStagePointIcon(bl);
    }

    public final void complete() {
        int n8 = 1;
        StageTaskProgressLayout.setFirstStagePointIcon$default(this, false, n8, null);
        StageTaskProgressLayout.setSecondStagePointIcon$default(this, false, n8, null);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.getAnimator().cancel();
    }

    public void onRtlPropertiesChanged(int n8) {
        float f9;
        super.onRtlPropertiesChanged(n8);
        int n9 = 1;
        if (n8 == n9) {
            n8 = -1082130432;
            f9 = -1.0f;
        } else {
            n8 = 1065353216;
            f9 = 1.0f;
        }
        j j8 = this.a;
        j j9 = null;
        String string2 = "binding";
        if (j8 == null) {
            Intrinsics.z(string2);
            n9 = 0;
            j8 = null;
        }
        j8.h.setScaleX(f9);
        j8 = this.a;
        if (j8 == null) {
            Intrinsics.z(string2);
        } else {
            j9 = j8;
        }
        j9.i.setScaleX(f9);
    }

    public final void reset() {
        this.m();
        this.setFirstStageProgress(0);
        this.setSecondStageProgress(0);
        int bl = this.e;
        this.setTitleTextColor(bl);
        int n8 = this.f;
        this.setPointTextColor(n8);
        boolean bl2 = true;
        this.setFirstStagePointIcon(bl2);
        this.setSecondStagePointIcon(bl2);
    }

    public final void setFirstStagePointIcon(boolean bl) {
        int n8 = 0;
        j j8 = null;
        String string2 = "binding";
        if (bl) {
            Object object = this.a;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                j8 = object;
            }
            object = j8.d;
            n8 = R$mipmap.ic_points;
            ((ImageView)object).setImageResource(n8);
        } else {
            Object object = this.a;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                j8 = object;
            }
            object = j8.d;
            n8 = R$mipmap.ic_points_done;
            ((ImageView)object).setImageResource(n8);
        }
    }

    public final void setFirstStagePoints(String string2) {
        Intrinsics.h(string2, "points");
        j j8 = this.a;
        if (j8 == null) {
            Intrinsics.z("binding");
            j8 = null;
        }
        j8.f.setText(string2);
    }

    public final void setFirstStageProgress(int n8) {
        Object object = this.a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        object = ((j)object).h;
        n8 = RangesKt.m(n8, 0, 100);
        ((ProgressBar)object).setProgress(n8);
    }

    public final void setFirstStageText(String string2) {
        Intrinsics.h(string2, "text");
        j j8 = this.a;
        if (j8 == null) {
            Intrinsics.z("binding");
            j8 = null;
        }
        j8.j.setText(string2);
    }

    public final void setPointTextColor(int n8) {
        j j8 = this.a;
        j j9 = null;
        String string2 = "binding";
        if (j8 == null) {
            Intrinsics.z(string2);
            j8 = null;
        }
        j8.f.setTextColor(n8);
        j8 = this.a;
        if (j8 == null) {
            Intrinsics.z(string2);
        } else {
            j9 = j8;
        }
        j9.g.setTextColor(n8);
    }

    public final void setSecondStagePointIcon(boolean bl) {
        int n8 = 0;
        j j8 = null;
        String string2 = "binding";
        if (bl) {
            Object object = this.a;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                j8 = object;
            }
            object = j8.e;
            n8 = R$mipmap.ic_points;
            ((ImageView)object).setImageResource(n8);
        } else {
            Object object = this.a;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                j8 = object;
            }
            object = j8.e;
            n8 = R$mipmap.ic_points_done;
            ((ImageView)object).setImageResource(n8);
        }
    }

    public final void setSecondStagePoints(String string2) {
        Intrinsics.h(string2, "points");
        j j8 = this.a;
        if (j8 == null) {
            Intrinsics.z("binding");
            j8 = null;
        }
        j8.g.setText(string2);
    }

    public final void setSecondStageProgress(int n8) {
        Object object = this.a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        object = ((j)object).i;
        n8 = RangesKt.m(n8, 0, 100);
        ((ProgressBar)object).setProgress(n8);
    }

    public final void setSecondStageText(String string2) {
        Intrinsics.h(string2, "text");
        j j8 = this.a;
        if (j8 == null) {
            Intrinsics.z("binding");
            j8 = null;
        }
        j8.k.setText(string2);
    }

    public final void setTitleTextColor(int n8) {
        j j8 = this.a;
        j j9 = null;
        String string2 = "binding";
        if (j8 == null) {
            Intrinsics.z(string2);
            j8 = null;
        }
        j8.j.setTextColor(n8);
        j8 = this.a;
        if (j8 == null) {
            Intrinsics.z(string2);
        } else {
            j9 = j8;
        }
        j9.k.setTextColor(n8);
    }

    public final void startFirstStageAnimation() {
        this.getAnimator().start();
    }

    public final void stopFirstStageAnimation() {
        this.getAnimator().cancel();
    }
}

