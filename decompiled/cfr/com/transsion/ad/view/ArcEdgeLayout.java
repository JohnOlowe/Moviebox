/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.ad.R$styleable;
import com.transsion.ad.view.ArcEdgeLayout$ArcPosition;
import com.transsion.ad.view.ArcEdgeLayout$a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class ArcEdgeLayout
extends ViewGroup {
    private ArcEdgeLayout$ArcPosition a;
    private float b;
    private final Path c;
    private final RectF d;
    private final RectF e;
    private final Paint f;

    public ArcEdgeLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public ArcEdgeLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public ArcEdgeLayout(Context object, AttributeSet object2, int n8) {
        Object object3;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = object3 = ArcEdgeLayout$ArcPosition.TOP;
        super();
        this.c = object3;
        super();
        this.d = object3;
        super();
        this.e = object3;
        boolean bl = true;
        super(bl ? 1 : 0);
        int n9 = -1;
        ((Paint)object3).setColor(n9);
        Paint.Style style2 = Paint.Style.FILL;
        ((Paint)object3).setStyle(style2);
        ((Paint)object3).setAntiAlias(bl);
        this.f = object3;
        n8 = 2;
        float f9 = 2.8E-45f;
        bl = false;
        this.setLayerType(n8, null);
        object3 = R$styleable.ArcEdgeLayout;
        object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object3);
        object2 = ArcEdgeLayout$ArcPosition.values();
        n8 = R$styleable.ArcEdgeLayout_arcPosition;
        bl = false;
        n8 = ((TypedArray)object).getInt(n8, 0);
        n9 = 3;
        n8 = RangesKt.m(n8, 0, n9);
        object2 = object2[n8];
        this.a = object2;
        int n10 = R$styleable.ArcEdgeLayout_arcHeight;
        n8 = 0x42200000;
        f9 = 40.0f;
        try {
            float f10;
            this.b = f10 = ((TypedArray)object).getDimension(n10, f9);
            return;
        }
        finally {
            ((TypedArray)object).recycle();
        }
    }

    public /* synthetic */ ArcEdgeLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void a() {
        block5: {
            float f9;
            int n8;
            float f10;
            float f11;
            int n9;
            float f12;
            int n10;
            Object object;
            block6: {
                this.c.reset();
                object = this.a;
                int[] nArray = ArcEdgeLayout$a.a;
                int n11 = ((Enum)object).ordinal();
                n11 = nArray[n11];
                n10 = 1;
                f12 = Float.MIN_VALUE;
                n9 = 0;
                f11 = 0.0f;
                f10 = 180.0f;
                n8 = 2;
                f9 = 2.8E-45f;
                if (n11 == n10) break block6;
                if (n11 != n8) {
                    n10 = 3;
                    f12 = 4.2E-45f;
                    if (n11 != n10) {
                        n10 = 4;
                        f12 = 5.6E-45f;
                        if (n11 != n10) {
                            object = new NoWhenBranchMatchedException();
                            throw object;
                        }
                        object = this.e;
                        f12 = this.b;
                        float f13 = -f12;
                        f9 = n8;
                        f12 *= f9;
                        f9 = this.getHeight();
                        float f14 = this.b;
                        ((RectF)object).set(0.0f, f13, f12, f9 += f14);
                        object = this.c;
                        f12 = this.b;
                        ((Path)object).moveTo(f12, 0.0f);
                        object = this.c;
                        f12 = this.getWidth();
                        ((Path)object).lineTo(f12, 0.0f);
                        object = this.c;
                        n10 = this.getWidth();
                        f12 = n10;
                        f9 = this.getHeight();
                        ((Path)object).lineTo(f12, f9);
                        object = this.c;
                        f12 = this.b;
                        f9 = this.getHeight();
                        ((Path)object).lineTo(f12, f9);
                        object = this.c;
                        RectF rectF = this.e;
                        n8 = 1119092736;
                        f9 = 90.0f;
                        ((Path)object).arcTo(rectF, f9, f10, false);
                        break block5;
                    } else {
                        object = this.e;
                        f12 = -this.b;
                        int n12 = this.getHeight();
                        float f15 = n12;
                        float f16 = this.b;
                        f9 = n8;
                        f15 -= (f16 *= f9);
                        f9 = this.getWidth();
                        f16 = this.b;
                        f9 += f16;
                        int n13 = this.getHeight();
                        f16 = n13;
                        ((RectF)object).set(f12, f15, f9, f16);
                        this.c.moveTo(0.0f, 0.0f);
                        object = this.c;
                        f12 = this.getWidth();
                        ((Path)object).lineTo(f12, 0.0f);
                        object = this.c;
                        n10 = this.getWidth();
                        f12 = n10;
                        n8 = this.getHeight();
                        f9 = n8;
                        f15 = this.b;
                        ((Path)object).lineTo(f12, f9 -= f15);
                        object = this.c;
                        RectF rectF = this.e;
                        ((Path)object).arcTo(rectF, 0.0f, f10, false);
                    }
                    break block5;
                } else {
                    object = this.e;
                    f12 = this.getWidth();
                    float f17 = this.b;
                    f9 = (float)n8 * f17;
                    f12 -= f9;
                    f9 = -f17;
                    int n14 = this.getWidth();
                    f17 = n14;
                    int n15 = this.getHeight();
                    float f18 = n15;
                    float f19 = this.b;
                    ((RectF)object).set(f12, f9, f17, f18 += f19);
                    this.c.moveTo(0.0f, 0.0f);
                    object = this.c;
                    f12 = this.getWidth();
                    f9 = this.b;
                    ((Path)object).lineTo(f12 -= f9, 0.0f);
                    object = this.c;
                    RectF rectF = this.e;
                    n8 = 1132920832;
                    f9 = 270.0f;
                    ((Path)object).arcTo(rectF, f9, f10, false);
                    object = this.c;
                    n10 = this.getHeight();
                    f12 = n10;
                    ((Path)object).lineTo(0.0f, f12);
                }
                break block5;
            }
            object = this.e;
            f12 = -this.b;
            int n16 = this.getWidth();
            float f20 = n16;
            float f21 = this.b;
            f20 += f21;
            f9 = n8;
            ((RectF)object).set(f12, 0.0f, f20, f21 *= f9);
            object = this.c;
            f12 = this.b;
            ((Path)object).moveTo(0.0f, f12);
            object = this.c;
            RectF rectF = this.e;
            ((Path)object).arcTo(rectF, f10, f10, false);
            object = this.c;
            f12 = this.getWidth();
            n9 = this.getHeight();
            f11 = n9;
            ((Path)object).lineTo(f12, f11);
            object = this.c;
            n10 = this.getHeight();
            f12 = n10;
            ((Path)object).lineTo(0.0f, f12);
        }
        this.c.close();
    }

    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        Path path = this.c;
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        Path path = this.c;
        Paint paint = this.f;
        canvas.drawPath(path, paint);
        super.onDraw(canvas);
    }

    protected void onLayout(boolean n8, int n9, int n10, int n11, int n12) {
        n8 = this.getChildCount();
        for (n10 = 0; n10 < n8; ++n10) {
            View view = this.getChildAt(n10);
            n12 = view.getMeasuredWidth();
            int n13 = view.getMeasuredHeight();
            view.layout(0, 0, n12, n13);
        }
    }

    protected void onMeasure(int n8, int n9) {
        super.onMeasure(n8, n9);
        int n10 = this.getChildCount();
        for (int i8 = 0; i8 < n10; ++i8) {
            View view = this.getChildAt(i8);
            this.measureChild(view, n8, n9);
        }
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        RectF rectF = this.d;
        float f9 = n8;
        float f10 = n9;
        rectF.set(0.0f, 0.0f, f9, f10);
        this.a();
    }

    public final void setArcHeight(float f9) {
        float f10 = this.b;
        float f11 = f10 - f9;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 != false) {
            this.b = f9;
            this.a();
            this.invalidate();
        }
    }

    public final void setArcPosition(ArcEdgeLayout$ArcPosition arcEdgeLayout$ArcPosition) {
        Intrinsics.h((Object)arcEdgeLayout$ArcPosition, "position");
        ArcEdgeLayout$ArcPosition arcEdgeLayout$ArcPosition2 = this.a;
        if (arcEdgeLayout$ArcPosition2 != arcEdgeLayout$ArcPosition) {
            this.a = arcEdgeLayout$ArcPosition;
            this.a();
            this.invalidate();
        }
    }
}

