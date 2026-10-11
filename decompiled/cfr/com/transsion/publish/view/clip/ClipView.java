/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.clip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.publish.R$color;
import mp.b;

public class ClipView
extends View {
    public static final int BORDERDISTANCE = 0;
    public static final int CIRCLE_ZOOM = 3;
    public static final int CIRCULAR = 0;
    public static final int RECTANGULAR = 1;
    public static int TYPE_START = 0;
    public static int mHorizontalPadding = 16;
    private Paint a;
    private Context b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    public int innerCircle;
    private boolean j;
    private boolean k;

    public ClipView(Context context) {
        this(context, null);
        this.b = context;
    }

    public ClipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.b = context;
    }

    public ClipView(Context context, AttributeSet object, int n8) {
        super(context, (AttributeSet)object, n8);
        int n9;
        this.innerCircle = n9 = this.getWidth() / 3;
        n9 = 1;
        this.i = n9;
        this.j = n9;
        this.k = n9;
        this.a = object = new Paint();
        this.b = context;
    }

    public static int dip2px(Context context, float f9) {
        float f10 = context.getResources().getDisplayMetrics().density;
        return (int)(f9 * f10 + 0.5f);
    }

    public int cropHeight() {
        return this.d;
    }

    public int cropWidth() {
        return this.c;
    }

    public int getInnerCircle() {
        return this.innerCircle;
    }

    protected void onDraw(Canvas canvas) {
        int n8;
        super.onDraw(canvas);
        int n9 = this.getWidth();
        int n10 = this.getHeight();
        Object object = this.c;
        int n11 = 0;
        float f9 = 0.0f;
        int n12 = 1;
        float f10 = Float.MIN_VALUE;
        if (object > 0 && (n8 = this.d) > 0 && n9 > 0 && n10 > 0) {
            int n13;
            Object object2;
            Object object3 = this.i;
            if (object3 != 0) {
                object3 = this.k;
                if (object3 != 0) {
                    object2 = mp.b.a(this.b, object, n8, n9, n10);
                } else {
                    object2 = this.b;
                    int n14 = 1065353216;
                    float f11 = 1.0f;
                    n13 = n9;
                    int n15 = n10;
                    object2 = mp.b.b((Context)object2, object, n8, n9, n10, f11);
                }
                this.c = object = (Object)object2[0];
                this.d = object3 = (Object)object2[n12];
            }
            object3 = this.c;
            n11 = (n9 - object3) / 2;
            object3 = this.d;
            int n16 = (n10 - object3) / 2;
            object2 = this.a;
            Context context = this.getContext();
            n8 = R$color.cl31_50_p;
            object = androidx.core.content.b.getColor(context, n8);
            ((Paint)object2).setColor((int)object);
            float f12 = n9;
            float f13 = n16;
            Paint paint = this.a;
            object2 = canvas;
            float f14 = f12;
            float f15 = f13;
            canvas.drawRect(0.0f, 0.0f, f12, f13, paint);
            float f16 = this.d + n16;
            f15 = n10;
            paint = this.a;
            canvas.drawRect(0.0f, f16, f12, f15, paint);
            f14 = n11;
            f15 = this.d + n16;
            paint = this.a;
            f16 = f13;
            canvas.drawRect(0.0f, f13, f14, f15, paint);
            float f17 = this.c + n11;
            f15 = this.d + n16;
            paint = this.a;
            f14 = f12;
            canvas.drawRect(f17, f13, f12, f15, paint);
            object2 = this.a;
            context = this.getContext();
            n8 = com.tn.lib.widget.R$color.white;
            object = androidx.core.content.b.getColor(context, n8);
            ((Paint)object2).setColor((int)object);
            object2 = this.a;
            f17 = n12;
            ((Paint)object2).setStrokeWidth(f17);
            this.e = n11;
            this.f = n16;
            this.g = object3 = this.c + n11;
            object = this.k;
            if (object != 0) {
                this.h = object = this.d + n16;
            } else {
                object = this.d;
                if (n16 != 0) {
                    n12 = n16;
                }
                this.h = object -= n12;
            }
            object = this.j;
            if (object != 0) {
                f17 = n11;
                f16 = n16;
                f14 = object3;
                f15 = n16;
                paint = this.a;
                object2 = canvas;
                canvas.drawLine(f17, f16, f14, f15, paint);
                f17 = this.e;
                object3 = this.h;
                f16 = object3;
                n13 = this.g;
                f14 = n13;
                f15 = object3;
                paint = this.a;
                canvas.drawLine(f17, f16, f14, f15, paint);
                object3 = this.e;
                f17 = object3;
                f16 = this.f;
                f14 = object3;
                f15 = this.h;
                paint = this.a;
                canvas.drawLine(f17, f16, f14, f15, paint);
                object3 = this.g;
                f17 = object3;
                n8 = this.f;
                f16 = n8;
                f14 = object3;
                object3 = this.h;
                f15 = object3;
                paint = this.a;
                canvas.drawLine(f17, f16, f14, f15, paint);
            }
        } else {
            int n17 = TYPE_START;
            if (n17 == 0) {
                this.innerCircle = n17 = n9 / 3;
                this.a.setColor(0);
                this.a.setDither(n12 != 0);
                this.a.setAntiAlias(n12 != 0);
                Paint paint = this.a;
                Paint.Style style2 = Paint.Style.STROKE;
                paint.setStyle(style2);
                float f18 = n9 /= 2;
                object = n10 / 2;
                float f19 = object;
                int n18 = mHorizontalPadding;
                float f20 = n9 - n18;
                Object object4 = this.a;
                canvas.drawCircle(f18, f19, f20, (Paint)object4);
                Paint paint2 = this.a;
                object4 = this.getContext();
                int n19 = R$color.cl31_50_p;
                int n20 = androidx.core.content.b.getColor((Context)object4, n19);
                paint2.setColor(n20);
                paint2 = this.a;
                float f21 = n10;
                paint2.setStrokeWidth(f21);
                n18 = mHorizontalPadding;
                n9 = n9 - n18 + object;
                float f22 = n9;
                paint2 = this.a;
                canvas.drawCircle(f18, f19, f22, paint2);
            } else {
                Object object5 = this.a;
                Context context = this.getContext();
                n8 = R$color.cl31_50_p;
                object = androidx.core.content.b.getColor(context, n8);
                ((Paint)object5).setColor((int)object);
                f9 = n9;
                f10 = (n10 - n9) / 2;
                Paint paint = this.a;
                n8 = 0;
                object5 = canvas;
                float f23 = f9;
                float f24 = f10;
                canvas.drawRect(0.0f, 0.0f, f9, f10, paint);
                n17 = (n10 + n9) / 2;
                float f25 = n17;
                f24 = n10;
                paint = this.a;
                float f26 = f25;
                canvas.drawRect(0.0f, f25, f9, f24, paint);
                paint = this.a;
                f26 = f10;
                f24 = f25;
                canvas.drawRect(0.0f, f10, 0.0f, f25, paint);
                float f27 = n9;
                paint = this.a;
                canvas.drawRect(f27, f10, f9, f25, paint);
                this.a.setColor(-1);
                this.a.setStrokeWidth(2.0f);
                float f28 = n9;
                paint = this.a;
                object = 0;
                context = null;
                object5 = canvas;
                f23 = f28;
                f24 = f10;
                canvas.drawLine(0.0f, f10, f28, f10, paint);
                paint = this.a;
                f26 = f25;
                f24 = f25;
                canvas.drawLine(0.0f, f25, f28, f25, paint);
                boolean bl = false;
                Object var27_47 = null;
                paint = this.a;
                f26 = f10;
                canvas.drawLine(0.0f, f10, 0.0f, f25, paint);
                paint = this.a;
                f27 = f28;
                canvas.drawLine(f28, f10, f28, f25, paint);
            }
        }
    }

    public Rect rect() {
        int n8 = this.e;
        int n9 = this.f;
        int n10 = this.g;
        int n11 = this.h;
        Rect rect = new Rect(n8, n9, n10, n11);
        return rect;
    }

    public void setFullScreen(boolean bl) {
        this.k = bl;
    }

    public void setNeedDivider(boolean bl) {
        this.j = bl;
    }

    public void setSizeNeedChange(boolean bl) {
        this.i = bl;
        this.invalidate();
    }

    public void setStart(int n8) {
        TYPE_START = n8;
    }

    public void setStartWH(int n8, int n9) {
        this.c = n8;
        this.d = n9;
    }
}

