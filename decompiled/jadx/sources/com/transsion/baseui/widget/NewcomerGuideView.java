package com.transsion.baseui.widget;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import bk.d;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$bool;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0010H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0010H\u0014¢\u0006\u0004\b%\u0010$R\u0014\u0010)\u001a\u00020&8\u0002XD¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00108\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00103R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u00103R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u00103¨\u0006="}, d2 = {"Lcom/transsion/baseui/widget/NewcomerGuideView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "startWidth", "startHeight", "endWidth", "endHeight", "", "j", "(IIII)V", "Landroid/view/View;", "view", "Landroid/graphics/Bitmap;", "i", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "targetView", "step", "totalStep", "newBgSpace", "setTargetView", "(Landroid/view/View;III)V", "resId", "setTipsText", "(I)V", "color", "setSetBgColor", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "a", "Ljava/lang/String;", "TAG", "Lbk/d;", "b", "Lbk/d;", "viewBinding", "Landroid/animation/ValueAnimator;", "c", "Landroid/animation/ValueAnimator;", "bgAnima", "d", "I", "screenWidth", "e", "screenHeight", "f", "bgSpace", "g", "animaBgSpace", "h", "guideHeight", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NewcomerGuideView extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private final String f52769a;

    /* renamed from: b  reason: collision with root package name */
    private final d f52770b;

    /* renamed from: c  reason: collision with root package name */
    private ValueAnimator f52771c;

    /* renamed from: d  reason: collision with root package name */
    private final int f52772d;

    /* renamed from: e  reason: collision with root package name */
    private final int f52773e;

    /* renamed from: f  reason: collision with root package name */
    private final int f52774f;

    /* renamed from: g  reason: collision with root package name */
    private final int f52775g;

    /* renamed from: h  reason: collision with root package name */
    private final int f52776h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NewcomerGuideView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f52769a = "NewcomerGuide";
        this.f52772d = y.e();
        this.f52773e = y.c() - com.blankj.utilcode.util.d.c();
        this.f52774f = a0.a(16.0f);
        this.f52775g = a0.a(40.0f);
        this.f52776h = a0.a(200.0f);
        View.inflate(context, R$layout.layout_newcomer_guide, this);
        setBackgroundResource(R$color.cl31_70_p);
        d a11 = d.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f52770b = a11;
    }

    private final Bitmap i(View view) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.g(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        view.draw(canvas);
        canvas.save();
        return createBitmap;
    }

    private final void j(int i11, int i12, int i13, int i14) {
        int color = b.getColor(getContext(), R$color.cl38_50_p);
        Drawable background = this.f52770b.f50327f.getBackground();
        Intrinsics.f(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        ViewGroup.LayoutParams layoutParams = this.f52770b.f50327f.getLayoutParams();
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(color), 0});
        this.f52771c = ofObject;
        if (ofObject != null) {
            ofObject.addUpdateListener(new g(gradientDrawable, color, 0, layoutParams, i11, i13, i12, i14, this));
        }
        ValueAnimator valueAnimator = this.f52771c;
        if (valueAnimator != null) {
            valueAnimator.setRepeatCount(-1);
        }
        ValueAnimator valueAnimator2 = this.f52771c;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(2000);
        }
        ValueAnimator valueAnimator3 = this.f52771c;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    /* access modifiers changed from: private */
    public static final void k(GradientDrawable gradientDrawable, int i11, int i12, ViewGroup.LayoutParams layoutParams, int i13, int i14, int i15, int i16, NewcomerGuideView newcomerGuideView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        gradientDrawable.setColor(intValue);
        float f11 = (((float) (i11 - intValue)) * 1.0f) / ((float) (i11 - i12));
        layoutParams.width = i13 + ((int) (((float) (i14 - i13)) * f11));
        layoutParams.height = i15 + ((int) (((float) (i16 - i15)) * f11));
        newcomerGuideView.f52770b.f50327f.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void setTargetView$default(NewcomerGuideView newcomerGuideView, View view, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        newcomerGuideView.setTargetView(view, i11, i12, i13);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        ValueAnimator valueAnimator;
        super.onAttachedToWindow();
        ValueAnimator valueAnimator2 = this.f52771c;
        if (valueAnimator2 != null && !valueAnimator2.isStarted() && (valueAnimator = this.f52771c) != null) {
            valueAnimator.start();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f52771c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void setSetBgColor(int i11) {
        Drawable background = this.f52770b.f50328g.getBackground();
        Intrinsics.f(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background).setColor(i11);
    }

    public final void setTargetView(View view, int i11, int i12, int i13) {
        boolean z10;
        int i14;
        int i15;
        String str;
        int i16;
        View view2 = view;
        int i17 = i11;
        int i18 = i12;
        Intrinsics.h(view2, "targetView");
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        ViewGroup.LayoutParams layoutParams = this.f52770b.f50324c.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.height = view.getMeasuredHeight();
        bVar.width = view.getMeasuredWidth();
        bVar.f9206i = 0;
        Bitmap i19 = i(view);
        if (i19 != null) {
            a.C0299a.f(a.f27369a, this.f52769a, "setImageBitmap  step = " + i17, false, 4, (Object) null);
            this.f52770b.f50324c.setImageBitmap(i19);
        }
        ViewGroup.LayoutParams layoutParams2 = this.f52770b.f50326e.getLayoutParams();
        Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = this.f52770b.f50323b.getLayoutParams();
        Intrinsics.f(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
        ViewGroup.LayoutParams layoutParams4 = this.f52770b.f50325d.getLayoutParams();
        Intrinsics.f(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar4 = (ConstraintLayout.b) layoutParams4;
        boolean z11 = getContext().getResources().getBoolean(R$bool.is_rtl);
        boolean z12 = !z11;
        char c11 = 1;
        if (this.f52772d / 2 > iArr[0] + (view.getMeasuredWidth() / 2)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z11 || !z10) {
            a.C0299a.f(a.f27369a, this.f52769a, "location end", false, 4, (Object) null);
            bVar.f9232v = 0;
            bVar2.f9232v = 0;
            if (!z11) {
                i16 = (this.f52772d - iArr[0]) - view.getMeasuredWidth();
            } else {
                i16 = iArr[0];
            }
            bVar.setMarginEnd(i16);
            c11 = 1;
            bVar.topMargin = iArr[1];
        } else {
            a.C0299a.f(a.f27369a, this.f52769a, "location start", false, 4, (Object) null);
            bVar.f9228t = 0;
            bVar2.f9228t = 0;
            bVar.setMarginStart(iArr[0]);
            bVar.topMargin = iArr[1];
        }
        if (this.f52773e - iArr[c11] < this.f52776h) {
            this.f52770b.f50323b.setScaleY(-1.0f);
            bVar3.f9210k = R$id.v_guide_bg;
            bVar2.f9210k = R$id.iv_guide_line;
            bVar4.f9210k = R$id.tv_guide_tips;
        } else {
            bVar3.f9208j = R$id.v_guide_bg;
            bVar2.f9208j = R$id.iv_guide_line;
            bVar4.f9208j = R$id.tv_guide_tips;
        }
        this.f52770b.f50325d.setLayoutParams(bVar4);
        this.f52770b.f50323b.setLayoutParams(bVar3);
        this.f52770b.f50324c.setLayoutParams(bVar);
        this.f52770b.f50326e.setLayoutParams(bVar2);
        ViewGroup.LayoutParams layoutParams5 = this.f52770b.f50328g.getLayoutParams();
        Intrinsics.f(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar5 = (ConstraintLayout.b) layoutParams5;
        int measuredHeight = view.getMeasuredHeight();
        if (i13 > 0) {
            i14 = i13;
        } else {
            i14 = this.f52774f;
        }
        bVar5.height = measuredHeight + i14;
        int measuredWidth = view.getMeasuredWidth();
        if (i13 > 0) {
            i15 = i13;
        } else {
            i15 = this.f52774f;
        }
        bVar5.width = measuredWidth + i15;
        this.f52770b.f50328g.setLayoutParams(bVar5);
        AppCompatImageView appCompatImageView = this.f52770b.f50324c;
        Intrinsics.g(appCompatImageView, "ivGuideTarget");
        c.k(appCompatImageView);
        AppCompatImageView appCompatImageView2 = this.f52770b.f50323b;
        Intrinsics.g(appCompatImageView2, "ivGuideLine");
        c.k(appCompatImageView2);
        AppCompatTextView appCompatTextView = this.f52770b.f50326e;
        Intrinsics.g(appCompatTextView, "tvGuideTips");
        c.k(appCompatTextView);
        AppCompatTextView appCompatTextView2 = this.f52770b.f50325d;
        Intrinsics.g(appCompatTextView2, "tvGuideButton");
        c.k(appCompatTextView2);
        if (i17 < i18) {
            str = "Next " + i17 + "/" + i18;
        } else if (i18 == 1) {
            str = "Done";
        } else {
            str = "Done " + i17 + "/" + i18;
        }
        String str2 = str;
        if (i18 > 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), 0, StringsKt.o0(str2, "/", 0, false, 6, (Object) null), 17);
            this.f52770b.f50325d.setText(spannableStringBuilder);
        } else {
            this.f52770b.f50325d.setText(str2);
        }
        int i20 = bVar5.width;
        int i21 = bVar5.height;
        int i22 = this.f52775g;
        j(i20, i21, i20 + i22, i22 + i21);
        a.C0299a.f(a.f27369a, this.f52769a, "screenWidth = " + this.f52772d + ", X = " + iArr[0] + ", screenHeight = " + this.f52773e + ", Y = " + iArr[1] + ", width = " + view.getWidth() + ", isLeft = " + z10 + ", ltr = " + z12, false, 4, (Object) null);
    }

    public final void setTipsText(int i11) {
        this.f52770b.f50326e.setText(getContext().getString(i11));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NewcomerGuideView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NewcomerGuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
