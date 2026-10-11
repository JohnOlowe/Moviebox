package com.transsion.publish.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.publish.R$styleable;

/* compiled from: source */
public class CircleProgressBar extends View {

    /* renamed from: a  reason: collision with root package name */
    private Paint f59516a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f59517b;

    /* renamed from: c  reason: collision with root package name */
    private int f59518c;

    /* renamed from: d  reason: collision with root package name */
    private int f59519d;

    /* renamed from: e  reason: collision with root package name */
    private float f59520e;

    /* renamed from: f  reason: collision with root package name */
    private float f59521f;

    /* renamed from: g  reason: collision with root package name */
    private int f59522g = 100;

    /* renamed from: h  reason: collision with root package name */
    private int f59523h;

    /* renamed from: i  reason: collision with root package name */
    private int f59524i = 0;

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
        b();
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CircleProgressbar, 0, 0);
        this.f59520e = obtainStyledAttributes.getDimension(R$styleable.CircleProgressbar_ra, 80.0f);
        this.f59521f = obtainStyledAttributes.getDimension(R$styleable.CircleProgressbar_strokesWidth, 10.0f);
        this.f59518c = obtainStyledAttributes.getColor(R$styleable.CircleProgressbar_ringsColor, 16711680);
        this.f59519d = obtainStyledAttributes.getColor(R$styleable.CircleProgressbar_textsColor, 16777215);
    }

    private void b() {
        Paint paint = new Paint();
        this.f59516a = paint;
        paint.setAntiAlias(true);
        this.f59516a.setDither(true);
        this.f59516a.setColor(this.f59518c);
        this.f59516a.setStyle(Paint.Style.STROKE);
        this.f59516a.setStrokeCap(Paint.Cap.ROUND);
        this.f59516a.setStrokeWidth(this.f59521f);
        Paint paint2 = new Paint();
        this.f59517b = paint2;
        paint2.setAntiAlias(true);
        this.f59517b.setStyle(Paint.Style.FILL);
        this.f59517b.setColor(this.f59519d);
        this.f59517b.setTextSize(this.f59520e / 2.0f);
        this.f59517b.getFontMetrics();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        if (this.f59523h >= 0) {
            RectF rectF = new RectF(((float) (getWidth() / 2)) - this.f59520e, ((float) (getHeight() / 2)) - this.f59520e, ((float) (getWidth() / 2)) + this.f59520e, ((float) (getHeight() / 2)) + this.f59520e);
            canvas.drawArc(rectF, 0.0f, 0.0f, false, this.f59516a);
            canvas.drawArc(rectF, -90.0f, (((float) this.f59523h) / ((float) this.f59522g)) * 360.0f, false, this.f59516a);
        }
    }

    public void setProgress(int i11) {
        this.f59523h = i11;
        postInvalidate();
    }

    public void setRingColor(int i11) {
        this.f59518c = i11;
        this.f59516a.setColor(i11);
        postInvalidate();
    }
}
