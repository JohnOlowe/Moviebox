package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.shorttv.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001a\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001c\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/transsion/shorttv_pugc/base/widget/ShortTvRoundedConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Path;", "a", "Landroid/graphics/Path;", "path", "", "b", "F", "radius", "c", "topLeftRadius", "d", "topRightRadius", "e", "bottomLeftRadius", "f", "bottomRightRadius", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvRoundedConstraintLayout extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Path f66047a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private float f66048b;

    /* renamed from: c  reason: collision with root package name */
    private float f66049c;

    /* renamed from: d  reason: collision with root package name */
    private float f66050d;

    /* renamed from: e  reason: collision with root package name */
    private float f66051e;

    /* renamed from: f  reason: collision with root package name */
    private float f66052f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvRoundedConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ShortTvRoundedConstraintLayout, 0, 0);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.f66048b = obtainStyledAttributes.getDimension(R$styleable.ShortTvRoundedConstraintLayout_cornerRadius, 0.0f);
            this.f66049c = obtainStyledAttributes.getDimension(R$styleable.ShortTvRoundedConstraintLayout_topLeftRadius, 0.0f);
            this.f66050d = obtainStyledAttributes.getDimension(R$styleable.ShortTvRoundedConstraintLayout_topRightRadius, 0.0f);
            this.f66051e = obtainStyledAttributes.getDimension(R$styleable.ShortTvRoundedConstraintLayout_bottomLeftRadius, 0.0f);
            this.f66052f = obtainStyledAttributes.getDimension(R$styleable.ShortTvRoundedConstraintLayout_bottomRightRadius, 0.0f);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        if (this.f66048b > 0.0f) {
            float f11 = this.f66048b;
            this.f66047a.addRoundRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), f11, f11, Path.Direction.CW);
            canvas.clipPath(this.f66047a);
        } else {
            float f12 = this.f66049c;
            float f13 = this.f66050d;
            float f14 = this.f66052f;
            float f15 = this.f66051e;
            this.f66047a.addRoundRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), new float[]{f12, f12, f13, f13, f14, f14, f15, f15}, Path.Direction.CW);
            canvas.clipPath(this.f66047a);
        }
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
