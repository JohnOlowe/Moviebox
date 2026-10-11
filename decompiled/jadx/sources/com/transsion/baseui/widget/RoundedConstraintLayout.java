package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.baseui.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001a\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001c\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/transsion/baseui/widget/RoundedConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Path;", "a", "Landroid/graphics/Path;", "path", "", "b", "F", "radius", "c", "topLeftRadius", "d", "topRightRadius", "e", "bottomLeftRadius", "f", "bottomRightRadius", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoundedConstraintLayout extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private final Path f52791a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private float f52792b;

    /* renamed from: c  reason: collision with root package name */
    private float f52793c;

    /* renamed from: d  reason: collision with root package name */
    private float f52794d;

    /* renamed from: e  reason: collision with root package name */
    private float f52795e;

    /* renamed from: f  reason: collision with root package name */
    private float f52796f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoundedConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.RoundedConstraintLayout, 0, 0);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.f52792b = obtainStyledAttributes.getDimension(R$styleable.RoundedConstraintLayout_cornerRadius, 0.0f);
            this.f52793c = obtainStyledAttributes.getDimension(R$styleable.RoundedConstraintLayout_topLeftRadius, 0.0f);
            this.f52794d = obtainStyledAttributes.getDimension(R$styleable.RoundedConstraintLayout_topRightRadius, 0.0f);
            this.f52795e = obtainStyledAttributes.getDimension(R$styleable.RoundedConstraintLayout_bottomLeftRadius, 0.0f);
            this.f52796f = obtainStyledAttributes.getDimension(R$styleable.RoundedConstraintLayout_bottomRightRadius, 0.0f);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        if (this.f52792b > 0.0f) {
            float f11 = this.f52792b;
            this.f52791a.addRoundRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), f11, f11, Path.Direction.CW);
            canvas.clipPath(this.f52791a);
        } else {
            float f12 = this.f52793c;
            float f13 = this.f52794d;
            float f14 = this.f52796f;
            float f15 = this.f52795e;
            this.f52791a.addRoundRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), new float[]{f12, f12, f13, f13, f14, f14, f15, f15}, Path.Direction.CW);
            canvas.clipPath(this.f52791a);
        }
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
