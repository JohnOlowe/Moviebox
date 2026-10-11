package com.transsion.publish.view.clip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.publish.R$color;
import mp.b;

/* compiled from: source */
public class ClipView extends View {
    public static final int BORDERDISTANCE = 0;
    public static final int CIRCLE_ZOOM = 3;
    public static final int CIRCULAR = 0;
    public static final int RECTANGULAR = 1;
    public static int TYPE_START = 0;
    public static int mHorizontalPadding = 16;

    /* renamed from: a  reason: collision with root package name */
    private Paint f59616a;

    /* renamed from: b  reason: collision with root package name */
    private Context f59617b;

    /* renamed from: c  reason: collision with root package name */
    private int f59618c;

    /* renamed from: d  reason: collision with root package name */
    private int f59619d;

    /* renamed from: e  reason: collision with root package name */
    private int f59620e;

    /* renamed from: f  reason: collision with root package name */
    private int f59621f;

    /* renamed from: g  reason: collision with root package name */
    private int f59622g;

    /* renamed from: h  reason: collision with root package name */
    private int f59623h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f59624i;
    public int innerCircle;

    /* renamed from: j  reason: collision with root package name */
    private boolean f59625j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f59626k;

    public ClipView(Context context) {
        this(context, (AttributeSet) null);
        this.f59617b = context;
    }

    public static int dip2px(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public int cropHeight() {
        return this.f59619d;
    }

    public int cropWidth() {
        return this.f59618c;
    }

    public int getInnerCircle() {
        return this.innerCircle;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        int i11;
        int[] iArr;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int i12 = this.f59618c;
        int i13 = 1;
        if (i12 > 0 && (i11 = this.f59619d) > 0 && width > 0 && height > 0) {
            if (this.f59624i) {
                if (this.f59626k) {
                    iArr = b.a(this.f59617b, i12, i11, width, height);
                } else {
                    iArr = b.b(this.f59617b, i12, i11, width, height, 1.0f);
                }
                this.f59618c = iArr[0];
                this.f59619d = iArr[1];
            }
            int i14 = (width - this.f59618c) / 2;
            int i15 = (height - this.f59619d) / 2;
            this.f59616a.setColor(androidx.core.content.b.getColor(getContext(), R$color.cl31_50_p));
            float f11 = (float) width;
            float f12 = (float) i15;
            float f13 = f11;
            canvas.drawRect(0.0f, 0.0f, f13, f12, this.f59616a);
            canvas.drawRect(0.0f, (float) (this.f59619d + i15), f13, (float) height, this.f59616a);
            float f14 = f12;
            canvas.drawRect(0.0f, f14, (float) i14, (float) (this.f59619d + i15), this.f59616a);
            canvas.drawRect((float) (this.f59618c + i14), f14, f11, (float) (this.f59619d + i15), this.f59616a);
            this.f59616a.setColor(androidx.core.content.b.getColor(getContext(), com.tn.lib.widget.R$color.white));
            this.f59616a.setStrokeWidth((float) 1);
            this.f59620e = i14;
            this.f59621f = i15;
            int i16 = this.f59618c + i14;
            this.f59622g = i16;
            if (this.f59626k) {
                this.f59623h = this.f59619d + i15;
            } else {
                int i17 = this.f59619d;
                if (i15 != 0) {
                    i13 = i15;
                }
                this.f59623h = i17 - i13;
            }
            if (this.f59625j) {
                canvas.drawLine((float) i14, (float) i15, (float) i16, (float) i15, this.f59616a);
                float f15 = (float) this.f59620e;
                int i18 = this.f59623h;
                canvas.drawLine(f15, (float) i18, (float) this.f59622g, (float) i18, this.f59616a);
                int i19 = this.f59620e;
                canvas.drawLine((float) i19, (float) this.f59621f, (float) i19, (float) this.f59623h, this.f59616a);
                int i20 = this.f59622g;
                canvas.drawLine((float) i20, (float) this.f59621f, (float) i20, (float) this.f59623h, this.f59616a);
            }
        } else if (TYPE_START == 0) {
            this.innerCircle = width / 3;
            this.f59616a.setColor(0);
            this.f59616a.setDither(true);
            this.f59616a.setAntiAlias(true);
            this.f59616a.setStyle(Paint.Style.STROKE);
            int i21 = width / 2;
            float f16 = (float) i21;
            int i22 = height / 2;
            float f17 = (float) i22;
            canvas.drawCircle(f16, f17, (float) (i21 - mHorizontalPadding), this.f59616a);
            this.f59616a.setColor(androidx.core.content.b.getColor(getContext(), R$color.cl31_50_p));
            this.f59616a.setStrokeWidth((float) height);
            canvas.drawCircle(f16, f17, (float) ((i21 - mHorizontalPadding) + i22), this.f59616a);
        } else {
            this.f59616a.setColor(androidx.core.content.b.getColor(getContext(), R$color.cl31_50_p));
            float f18 = (float) width;
            float f19 = (float) ((height - width) / 2);
            float f20 = f18;
            canvas.drawRect(0.0f, 0.0f, f20, f19, this.f59616a);
            float f21 = (float) ((height + width) / 2);
            Canvas canvas2 = canvas;
            canvas2.drawRect(0.0f, f21, f20, (float) height, this.f59616a);
            float f22 = f19;
            float f23 = f21;
            canvas2.drawRect(0.0f, f22, 0.0f, f23, this.f59616a);
            canvas2.drawRect((float) width, f22, f18, f23, this.f59616a);
            this.f59616a.setColor(-1);
            this.f59616a.setStrokeWidth(2.0f);
            float f24 = (float) width;
            Canvas canvas3 = canvas;
            float f25 = f24;
            canvas3.drawLine(0.0f, f22, f25, f19, this.f59616a);
            float f26 = f21;
            canvas3.drawLine(0.0f, f21, f25, f26, this.f59616a);
            float f27 = f19;
            canvas3.drawLine(0.0f, f27, 0.0f, f26, this.f59616a);
            canvas3.drawLine(f24, f27, f24, f26, this.f59616a);
        }
    }

    public Rect rect() {
        return new Rect(this.f59620e, this.f59621f, this.f59622g, this.f59623h);
    }

    public void setFullScreen(boolean z10) {
        this.f59626k = z10;
    }

    public void setNeedDivider(boolean z10) {
        this.f59625j = z10;
    }

    public void setSizeNeedChange(boolean z10) {
        this.f59624i = z10;
        invalidate();
    }

    public void setStart(int i11) {
        TYPE_START = i11;
    }

    public void setStartWH(int i11, int i12) {
        this.f59618c = i11;
        this.f59619d = i12;
    }

    public ClipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.f59617b = context;
    }

    public ClipView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.innerCircle = getWidth() / 3;
        this.f59624i = true;
        this.f59625j = true;
        this.f59626k = true;
        this.f59616a = new Paint();
        this.f59617b = context;
    }
}
