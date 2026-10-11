/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.ad.R$styleable;
import com.transsion.ad.view.ArcConstraintLayout$ArcSide;
import com.transsion.ad.view.ArcConstraintLayout$a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class ArcConstraintLayout
extends ConstraintLayout {
    private final Path a;
    private final Path b;
    private final Path c;
    private final Path d;
    private final Paint e;
    private final Paint f;
    private final Paint g;
    private ArcConstraintLayout$ArcSide h;
    private float i;
    private int j;
    private int k;
    private int l;
    private float m;

    public ArcConstraintLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public ArcConstraintLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public ArcConstraintLayout(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        Object object3 = new Path();
        this.a = object3;
        object3 = new Path();
        this.b = object3;
        object3 = new Path();
        this.c = object3;
        object3 = new Path();
        this.d = object3;
        int n9 = 1;
        object3 = new Paint(n9);
        Paint.Style style2 = Paint.Style.FILL;
        ((Paint)object3).setStyle(style2);
        ((Paint)object3).setColor(0);
        this.e = object3;
        object3 = new Paint(n9);
        ((Paint)object3).setStyle(style2);
        ((Paint)object3).setColor(0);
        this.f = object3;
        object3 = new Paint(n9);
        style2 = Paint.Style.STROKE;
        ((Paint)object3).setStyle(style2);
        ((Paint)object3).setColor(0);
        style2 = null;
        ((Paint)object3).setStrokeWidth(0.0f);
        Object object4 = Paint.Cap.ROUND;
        ((Paint)object3).setStrokeCap((Paint.Cap)((Object)object4));
        object4 = Paint.Join.ROUND;
        ((Paint)object3).setStrokeJoin((Paint.Join)((Object)object4));
        ((Paint)object3).setDither(n9 != 0);
        this.g = object3;
        object3 = ArcConstraintLayout$ArcSide.NONE;
        this.h = object3;
        this.setWillNotDraw(false);
        if (object2 != null) {
            object4 = R$styleable.ArcConstraintLayout;
            object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object4);
            object2 = "obtainStyledAttributes(...)";
            Intrinsics.g(object, (String)object2);
            int n10 = R$styleable.ArcConstraintLayout_aclArcSide;
            n10 = ((TypedArray)object).getInt(n10, 0);
            if (n10 != n9) {
                n9 = 2;
                if (n10 != n9) {
                    n9 = 3;
                    if (n10 != n9) {
                        n9 = 4;
                        if (n10 == n9) {
                            object3 = ArcConstraintLayout$ArcSide.RIGHT;
                        }
                    } else {
                        object3 = ArcConstraintLayout$ArcSide.LEFT;
                    }
                } else {
                    object3 = ArcConstraintLayout$ArcSide.BOTTOM;
                }
            } else {
                object3 = ArcConstraintLayout$ArcSide.TOP;
            }
            this.setArcSide((ArcConstraintLayout$ArcSide)((Object)object3));
            n10 = R$styleable.ArcConstraintLayout_aclArcDepth;
            float f9 = ((TypedArray)object).getDimension(n10, 0.0f);
            this.setArcDepth(f9);
            n10 = R$styleable.ArcConstraintLayout_aclArcMainBackgroundColor;
            n10 = ((TypedArray)object).getColor(n10, 0);
            this.setArcMainBackgroundColor(n10);
            n10 = R$styleable.ArcConstraintLayout_aclArcAreaColor;
            n10 = ((TypedArray)object).getColor(n10, 0);
            this.setArcAreaColor(n10);
            n10 = R$styleable.ArcConstraintLayout_aclArcStrokeColor;
            n10 = ((TypedArray)object).getColor(n10, 0);
            this.setArcStrokeColor(n10);
            n10 = R$styleable.ArcConstraintLayout_aclArcStrokeWidth;
            f9 = ((TypedArray)object).getDimension(n10, 0.0f);
            this.setArcStrokeWidth(f9);
            ((TypedArray)object).recycle();
        }
    }

    public /* synthetic */ ArcConstraintLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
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
    private final void h(int n8, int n9) {
        this.a.reset();
        this.b.reset();
        this.c.reset();
        Path path = this.d;
        path.reset();
        if (n8 <= 0) return;
        if (n9 <= 0) {
            return;
        }
        float f9 = n8;
        float f10 = n9;
        float f11 = this.i;
        float f12 = Math.min(f9, f10);
        float f13 = 2.0f;
        f11 = RangesKt.h(f11, f12 /= f13);
        f12 = this.m / f13;
        Object object = this.h;
        int[] nArray = ArcConstraintLayout$a.a;
        int n10 = ((Enum)object).ordinal();
        n10 = nArray[n10];
        int n11 = 1;
        float f14 = Float.MIN_VALUE;
        if (n10 == n11) {
            Path path2 = this.a;
            Path.Direction direction = Path.Direction.CW;
            f13 = 0.0f;
            n10 = 0;
            float f15 = 0.0f;
            object = null;
            f14 = f9;
            Path.Direction direction2 = direction;
            path2.addRect(0.0f, 0.0f, f9, f10, direction);
            path2 = this.c;
            path2.addRect(0.0f, 0.0f, f9, f10, direction);
            return;
        }
        n11 = 2;
        f14 = 2.8E-45f;
        if (n10 == n11) {
            this.a.moveTo(0.0f, f11);
            object = this.a;
            f13 = f9 / f13;
            f14 = -f11;
            ((Path)object).quadTo(f13, f14, f9, f11);
            this.a.lineTo(f9, f10);
            this.a.lineTo(0.0f, f10);
            this.a.close();
            Path path3 = this.c;
            object = this.a;
            path3.set((Path)object);
            this.b.moveTo(0.0f, 0.0f);
            this.b.lineTo(0.0f, f11);
            this.b.quadTo(f13, f14, f9, f11);
            this.b.lineTo(f9, 0.0f);
            this.b.close();
            this.d.moveTo(f12, f11 += f12);
            path3 = this.d;
            path3.quadTo(f13, f14 += f12, f9 -= f12, f11);
            return;
        }
        n11 = 3;
        f14 = 4.2E-45f;
        if (n10 == n11) {
            this.a.moveTo(0.0f, 0.0f);
            this.a.lineTo(f9, 0.0f);
            object = this.a;
            f14 = f10 - f11;
            ((Path)object).lineTo(f9, f14);
            object = this.a;
            f13 = f9 / f13;
            ((Path)object).quadTo(f13, f11 += f10, 0.0f, f14);
            this.a.close();
            object = this.c;
            Path path4 = this.a;
            ((Path)object).set(path4);
            this.b.moveTo(0.0f, f10);
            this.b.lineTo(0.0f, f14);
            this.b.quadTo(f13, f11, f9, f14);
            object = this.b;
            ((Path)object).lineTo(f9, f10);
            this.b.close();
            this.d.moveTo(f12, f14 -= f12);
            Path path5 = this.d;
            path5.quadTo(f13, f11 -= f12, f9 -= f12, f14);
            return;
        }
        n11 = 4;
        f14 = 5.6E-45f;
        if (n10 == n11) {
            this.a.moveTo(f11, 0.0f);
            this.a.lineTo(f9, 0.0f);
            object = this.a;
            ((Path)object).lineTo(f9, f10);
            this.a.lineTo(f11, f10);
            Path path6 = this.a;
            float f16 = -f11;
            f13 = f10 / f13;
            path6.quadTo(f16, f13, f11, 0.0f);
            this.a.close();
            path6 = this.c;
            Path path7 = this.a;
            path6.set(path7);
            this.b.moveTo(0.0f, 0.0f);
            this.b.lineTo(f11, 0.0f);
            this.b.quadTo(f16, f13, f11, f10);
            this.b.lineTo(0.0f, f10);
            this.b.close();
            this.d.moveTo(f11 += f12, f12);
            path6 = this.d;
            path6.quadTo(f16 += f12, f13, f11, f10 -= f12);
            return;
        }
        n11 = 5;
        f14 = 7.0E-45f;
        if (n10 == n11) {
            this.a.moveTo(0.0f, 0.0f);
            object = this.a;
            f14 = f9 - f11;
            ((Path)object).lineTo(f14, 0.0f);
            object = this.a;
            f13 = f10 / f13;
            ((Path)object).quadTo(f11 += f9, f13, f14, f10);
            this.a.lineTo(0.0f, f10);
            this.a.close();
            object = this.c;
            Path path8 = this.a;
            ((Path)object).set(path8);
            this.b.moveTo(f9, 0.0f);
            this.b.lineTo(f14, 0.0f);
            this.b.quadTo(f11, f13, f14, f10);
            object = this.b;
            ((Path)object).lineTo(f9, f10);
            this.b.close();
            this.d.moveTo(f14 -= f12, f12);
            Path path9 = this.d;
            path9.quadTo(f11 -= f12, f13, f14, f10 -= f12);
            return;
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        throw noWhenBranchMatchedException;
    }

    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        Path path = this.a;
        int n8 = path.isEmpty();
        if (n8 != 0) {
            super.dispatchDraw(canvas);
            return;
        }
        n8 = canvas.save();
        Path path2 = this.a;
        canvas.clipPath(path2);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(n8);
    }

    public final int getArcAreaColor() {
        return this.k;
    }

    public final float getArcDepth() {
        return this.i;
    }

    public final int getArcMainBackgroundColor() {
        return this.j;
    }

    public final ArcConstraintLayout$ArcSide getArcSide() {
        return this.h;
    }

    public final int getArcStrokeColor() {
        return this.l;
    }

    public final float getArcStrokeWidth() {
        return this.m;
    }

    protected void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.h(canvas, "canvas");
        Path path = this.c;
        int n8 = path.isEmpty();
        if (n8 == 0) {
            path = this.c;
            paint = this.e;
            canvas.drawPath(path, paint);
        }
        if ((n8 = (path = this.b).isEmpty()) == 0) {
            path = this.b;
            paint = this.f;
            canvas.drawPath(path, paint);
        }
        if ((n8 = (path = this.d).isEmpty()) == 0) {
            float f9 = this.m;
            paint = null;
            float f10 = f9 - 0.0f;
            n8 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
            if (n8 > 0 && (n8 = this.l) != 0) {
                path = this.d;
                paint = this.g;
                canvas.drawPath(path, paint);
            }
        }
        super.onDraw(canvas);
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        this.h(n8, n9);
    }

    public final void setArc(ArcConstraintLayout$ArcSide arcConstraintLayout$ArcSide, float f9) {
        Intrinsics.h((Object)arcConstraintLayout$ArcSide, "side");
        this.setArcSide(arcConstraintLayout$ArcSide);
        this.setArcDepth(f9);
    }

    public final void setArcAreaColor(int n8) {
        int n9 = this.k;
        if (n9 == n8) {
            return;
        }
        this.k = n8;
        this.f.setColor(n8);
        this.invalidate();
    }

    public final void setArcColors(int n8, int n9) {
        this.setArcMainBackgroundColor(n8);
        this.setArcAreaColor(n9);
    }

    public final void setArcDepth(float f9) {
        float f10 = this.i;
        float f11 = f10 - (f9 = RangesKt.e(f9, 0.0f));
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 == false) {
            return;
        }
        this.i = f9;
        int n8 = this.getWidth();
        f12 = this.getHeight();
        this.h(n8, (int)f12);
        this.invalidate();
    }

    public final void setArcMainBackgroundColor(int n8) {
        int n9 = this.j;
        if (n9 == n8) {
            return;
        }
        this.j = n8;
        this.e.setColor(n8);
        this.invalidate();
    }

    public final void setArcSide(ArcConstraintLayout$ArcSide arcConstraintLayout$ArcSide) {
        Intrinsics.h((Object)arcConstraintLayout$ArcSide, "value");
        ArcConstraintLayout$ArcSide arcConstraintLayout$ArcSide2 = this.h;
        if (arcConstraintLayout$ArcSide2 == arcConstraintLayout$ArcSide) {
            return;
        }
        this.h = arcConstraintLayout$ArcSide;
        int n8 = this.getWidth();
        int n9 = this.getHeight();
        this.h(n8, n9);
        this.invalidate();
    }

    public final void setArcStroke(int n8, float f9) {
        this.setArcStrokeColor(n8);
        this.setArcStrokeWidth(f9);
    }

    public final void setArcStrokeColor(int n8) {
        int n9 = this.l;
        if (n9 == n8) {
            return;
        }
        this.l = n8;
        this.g.setColor(n8);
        this.invalidate();
    }

    public final void setArcStrokeWidth(float f9) {
        float f10 = this.m;
        float f11 = f10 - (f9 = RangesKt.e(f9, 0.0f));
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 == false) {
            return;
        }
        this.m = f9;
        this.g.setStrokeWidth(f9);
        int n8 = this.getWidth();
        f12 = this.getHeight();
        this.h(n8, (int)f12);
        this.invalidate();
    }
}

