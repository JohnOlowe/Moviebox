/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.animation.ArgbEvaluator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$bool;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.widget.g;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class NewcomerGuideView
extends ConstraintLayout {
    public static final int $stable = 8;
    private final String a;
    private final bk.d b;
    private ValueAnimator c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;

    public NewcomerGuideView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public NewcomerGuideView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public NewcomerGuideView(Context object, AttributeSet attributeSet, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = "NewcomerGuide";
        this.d = n9 = y.e();
        n9 = y.c();
        n8 = com.blankj.utilcode.util.d.c();
        this.e = n9 -= n8;
        this.f = n9 = a0.a(16.0f);
        this.g = n9 = a0.a(40.0f);
        this.h = n9 = a0.a(200.0f);
        n9 = R$layout.layout_newcomer_guide;
        View.inflate((Context)object, n9, this);
        int n10 = R$color.cl31_70_p;
        this.setBackgroundResource(n10);
        object = bk.d.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
    }

    public static /* synthetic */ void h(GradientDrawable gradientDrawable, int n8, int n9, ViewGroup.LayoutParams layoutParams, int n10, int n11, int n12, int n13, NewcomerGuideView newcomerGuideView, ValueAnimator valueAnimator) {
        NewcomerGuideView.k(gradientDrawable, n8, n9, layoutParams, n10, n11, n12, n13, newcomerGuideView, valueAnimator);
    }

    private final Bitmap i(View view) {
        int n8 = view.getMeasuredWidth();
        int n9 = view.getMeasuredHeight();
        if (n8 != 0 && n9 != 0) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap bitmap2 = Bitmap.createBitmap(n8, n9, config);
            Intrinsics.g(bitmap2, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmap2);
            view.draw(canvas);
            canvas.save();
            return bitmap2;
        }
        return null;
    }

    private final void j(int n8, int n9, int n10, int n11) {
        ValueAnimator valueAnimator;
        NewcomerGuideView newcomerGuideView = this;
        Object object = this.getContext();
        int n12 = R$color.cl38_50_p;
        int n13 = androidx.core.content.b.getColor((Context)object, n12);
        object = this.b.f.getBackground();
        Intrinsics.f(object, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        Object object2 = object;
        object2 = (GradientDrawable)object;
        ViewGroup.LayoutParams layoutParams = this.b.f.getLayoutParams();
        object = new ArgbEvaluator();
        Integer n14 = n13;
        Integer n15 = 0;
        int n16 = 2;
        Object[] objectArray = new Object[n16];
        objectArray[0] = n14;
        int n17 = 1;
        objectArray[n17] = n15;
        this.c = valueAnimator = ValueAnimator.ofObject((TypeEvaluator)object, objectArray);
        if (valueAnimator != null) {
            g g9;
            object = g9;
            n17 = 0;
            n14 = null;
            n16 = n9;
            g9 = new g((GradientDrawable)object2, n13, 0, layoutParams, n8, n10, n9, n11, this);
            valueAnimator.addUpdateListener(g9);
        }
        if ((object = newcomerGuideView.c) != null) {
            n12 = -1;
            ((ValueAnimator)object).setRepeatCount(n12);
        }
        if ((object = newcomerGuideView.c) != null) {
            long l8 = 2000L;
            ((ValueAnimator)object).setDuration(l8);
        }
        if ((object = newcomerGuideView.c) != null) {
            ((ValueAnimator)object).start();
        }
    }

    private static final void k(GradientDrawable gradientDrawable, int n8, int n9, ViewGroup.LayoutParams layoutParams, int n10, int n11, int n12, int n13, NewcomerGuideView newcomerGuideView, ValueAnimator object) {
        Intrinsics.h(object, "animation");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Int");
        int n14 = (Integer)object;
        gradientDrawable.setColor(n14);
        float f9 = (float)(n8 - n14) * 1.0f;
        float f10 = n8 - n9;
        n8 = (int)((float)(n11 - n10) * (f9 /= f10));
        layoutParams.width = n10 += n8;
        int n15 = (int)((float)(n13 - n12) * f9);
        layoutParams.height = n12 += n15;
        newcomerGuideView.b.f.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void setTargetView$default(NewcomerGuideView newcomerGuideView, View view, int n8, int n9, int n10, int n11, Object object) {
        if ((n11 &= 8) != 0) {
            n10 = 0;
        }
        newcomerGuideView.setTargetView(view, n8, n9, n10);
    }

    protected void onAttachedToWindow() {
        boolean bl;
        super.onAttachedToWindow();
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null && !(bl = valueAnimator.isStarted()) && (valueAnimator = this.c) != null) {
            valueAnimator.start();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void setSetBgColor(int n8) {
        Drawable drawable2 = this.b.g.getBackground();
        Intrinsics.f(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable)drawable2).setColor(n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void setTargetView(View view, int n8, int n9, int n10) {
        Object object;
        Object object2;
        String string2;
        int n11;
        Object object3;
        int n12;
        int n13;
        Object object4;
        Object object5;
        Object object6;
        int n14;
        NewcomerGuideView newcomerGuideView = this;
        int n15 = n8;
        int n16 = n9;
        Object object7 = "targetView";
        Intrinsics.h(view, (String)object7);
        int n17 = 2;
        int[] nArray = new int[n17];
        view.getLocationOnScreen(nArray);
        Object object8 = this.b.c.getLayoutParams();
        CharSequence charSequence = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object8, (String)charSequence);
        object8 = (ConstraintLayout$b)object8;
        ((ViewGroup.MarginLayoutParams)object8).height = n14 = view.getMeasuredHeight();
        ((ViewGroup.MarginLayoutParams)object8).width = n14 = view.getMeasuredWidth();
        n14 = 0;
        ((ConstraintLayout$b)object8).i = 0;
        Object object9 = this.i(view);
        if (object9 != null) {
            object6 = lg.a.a;
            object5 = this.a;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("setImageBitmap  step = ");
            ((StringBuilder)object4).append(n8);
            object4 = ((StringBuilder)object4).toString();
            n13 = 4;
            n12 = 0;
            object3 = null;
            boolean bl = false;
            a$a.f((a$a)object6, (String)object5, (String)object4, false, n13, null);
            object6 = this.b.c;
            ((AppCompatImageView)object6).setImageBitmap((Bitmap)object9);
        }
        object9 = newcomerGuideView.b.e.getLayoutParams();
        Intrinsics.f(object9, (String)charSequence);
        object9 = (ConstraintLayout$b)object9;
        object6 = newcomerGuideView.b.b.getLayoutParams();
        Intrinsics.f(object6, (String)charSequence);
        object6 = (ConstraintLayout$b)object6;
        object5 = newcomerGuideView.b.d.getLayoutParams();
        Intrinsics.f(object5, (String)charSequence);
        object5 = (ConstraintLayout$b)object5;
        object4 = this.getContext().getResources();
        int n18 = R$bool.is_rtl;
        int n19 = ((Resources)object4).getBoolean(n18);
        boolean bl = n19 ^ true;
        n13 = newcomerGuideView.d / n17;
        n12 = nArray[0];
        int n20 = view.getMeasuredWidth() / 2;
        n17 = 1;
        n13 = n13 > (n12 += n20) ? n17 : 0;
        if (n19 == 0 && n13 != 0) {
            object3 = lg.a.a;
            object4 = newcomerGuideView.a;
            n11 = 4;
            string2 = "location start";
            object2 = object4;
            a$a.f((a$a)object3, (String)object4, string2, false, n11, null);
            ((ConstraintLayout$b)object8).t = 0;
            ((ConstraintLayout$b)object9).t = 0;
            n19 = nArray[0];
            ((ViewGroup.MarginLayoutParams)object8).setMarginStart(n19);
            ((ViewGroup.MarginLayoutParams)object8).topMargin = n19 = nArray[n17];
        } else {
            object3 = lg.a.a;
            object7 = newcomerGuideView.a;
            n11 = 4;
            string2 = "location end";
            object2 = object7;
            a$a.f((a$a)object3, (String)object7, string2, false, n11, null);
            ((ConstraintLayout$b)object8).v = 0;
            ((ConstraintLayout$b)object9).v = 0;
            if (n19 == 0) {
                n17 = newcomerGuideView.d;
                n19 = nArray[0];
                n17 -= n19;
                n19 = view.getMeasuredWidth();
                n17 -= n19;
            } else {
                n17 = nArray[0];
            }
            ((ViewGroup.MarginLayoutParams)object8).setMarginEnd(n17);
            n17 = 1;
            ((ViewGroup.MarginLayoutParams)object8).topMargin = n19 = nArray[n17];
        }
        n19 = newcomerGuideView.e;
        n12 = nArray[n17];
        n17 = newcomerGuideView.h;
        if ((n19 -= n12) < n17) {
            object7 = newcomerGuideView.b.b;
            n19 = -1082130432;
            float f9 = -1.0f;
            ((View)object7).setScaleY(f9);
            ((ConstraintLayout$b)object6).k = n17 = R$id.v_guide_bg;
            ((ConstraintLayout$b)object9).k = n17 = R$id.iv_guide_line;
            ((ConstraintLayout$b)object5).k = n17 = R$id.tv_guide_tips;
        } else {
            ((ConstraintLayout$b)object6).j = n17 = R$id.v_guide_bg;
            ((ConstraintLayout$b)object9).j = n17 = R$id.iv_guide_line;
            ((ConstraintLayout$b)object5).j = n17 = R$id.tv_guide_tips;
        }
        newcomerGuideView.b.d.setLayoutParams((ViewGroup.LayoutParams)object5);
        newcomerGuideView.b.b.setLayoutParams((ViewGroup.LayoutParams)object6);
        newcomerGuideView.b.c.setLayoutParams((ViewGroup.LayoutParams)object8);
        newcomerGuideView.b.e.setLayoutParams((ViewGroup.LayoutParams)object9);
        object7 = newcomerGuideView.b.g.getLayoutParams();
        Intrinsics.f(object7, (String)charSequence);
        object7 = (ConstraintLayout$b)object7;
        int n21 = view.getMeasuredHeight();
        int n22 = n10 > 0 ? n10 : newcomerGuideView.f;
        ((ViewGroup.MarginLayoutParams)object7).height = n21 += n22;
        n21 = view.getMeasuredWidth();
        n22 = n10 > 0 ? n10 : newcomerGuideView.f;
        ((ViewGroup.MarginLayoutParams)object7).width = n21 += n22;
        newcomerGuideView.b.g.setLayoutParams((ViewGroup.LayoutParams)object7);
        object8 = newcomerGuideView.b.c;
        Intrinsics.g(object8, "ivGuideTarget");
        jg.c.k((View)object8);
        object8 = newcomerGuideView.b.b;
        Intrinsics.g(object8, "ivGuideLine");
        jg.c.k((View)object8);
        object8 = newcomerGuideView.b.e;
        Intrinsics.g(object8, "tvGuideTips");
        jg.c.k((View)object8);
        object8 = newcomerGuideView.b.d;
        charSequence = "tvGuideButton";
        Intrinsics.g(object8, (String)charSequence);
        jg.c.k((View)object8);
        object8 = "/";
        if (n15 < n16) {
            charSequence = new StringBuilder();
            object9 = "Next ";
            ((StringBuilder)charSequence).append((String)object9);
            ((StringBuilder)charSequence).append(n15);
            ((StringBuilder)charSequence).append((String)object8);
            ((StringBuilder)charSequence).append(n16);
            object = ((StringBuilder)charSequence).toString();
        } else {
            n22 = 1;
            if (n16 == n22) {
                object = "Done";
            } else {
                charSequence = new StringBuilder();
                object9 = "Done ";
                ((StringBuilder)charSequence).append((String)object9);
                ((StringBuilder)charSequence).append(n15);
                ((StringBuilder)charSequence).append((String)object8);
                ((StringBuilder)charSequence).append(n16);
                object = ((StringBuilder)charSequence).toString();
            }
        }
        object3 = object;
        n15 = 1;
        if (n16 > n15) {
            object = new SpannableStringBuilder((CharSequence)object3);
            n11 = 6;
            object2 = "/";
            string2 = null;
            n16 = StringsKt.o0((CharSequence)object3, (String)object2, 0, false, n11, null);
            boolean bl2 = true;
            object8 = new AbsoluteSizeSpan(14, bl2);
            n22 = 17;
            ((SpannableStringBuilder)object).setSpan(object8, 0, n16, n22);
            AppCompatTextView appCompatTextView = newcomerGuideView.b.d;
            appCompatTextView.setText((CharSequence)object);
        } else {
            object = newcomerGuideView.b.d;
            ((TextView)object).setText((CharSequence)object3);
        }
        n15 = ((ViewGroup.MarginLayoutParams)object7).width;
        n16 = ((ViewGroup.MarginLayoutParams)object7).height;
        n17 = newcomerGuideView.g;
        n21 = n15 + n17;
        newcomerGuideView.j(n15, n16, n21, n17 += n16);
        object3 = lg.a.a;
        object = newcomerGuideView.a;
        n16 = newcomerGuideView.d;
        n17 = nArray[0];
        n21 = newcomerGuideView.e;
        int n23 = nArray[1];
        int n24 = view.getWidth();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("screenWidth = ");
        ((StringBuilder)charSequence).append(n16);
        ((StringBuilder)charSequence).append(", X = ");
        ((StringBuilder)charSequence).append(n17);
        ((StringBuilder)charSequence).append(", screenHeight = ");
        ((StringBuilder)charSequence).append(n21);
        ((StringBuilder)charSequence).append(", Y = ");
        ((StringBuilder)charSequence).append(n23);
        ((StringBuilder)charSequence).append(", width = ");
        ((StringBuilder)charSequence).append(n24);
        ((StringBuilder)charSequence).append(", isLeft = ");
        ((StringBuilder)charSequence).append(n13 != 0);
        ((StringBuilder)charSequence).append(", ltr = ");
        ((StringBuilder)charSequence).append(bl);
        string2 = ((StringBuilder)charSequence).toString();
        object2 = object;
        a$a.f((a$a)object3, (String)object, string2, false, 4, null);
    }

    public final void setTipsText(int n8) {
        AppCompatTextView appCompatTextView = this.b.e;
        String string2 = this.getContext().getString(n8);
        appCompatTextView.setText(string2);
    }
}

