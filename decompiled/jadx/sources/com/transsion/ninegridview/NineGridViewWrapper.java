package com.transsion.ninegridview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: source */
public class NineGridViewWrapper extends ShapeableImageView {
    private TextPaint A;
    private String B;

    /* renamed from: w  reason: collision with root package name */
    private int f56553w;

    /* renamed from: x  reason: collision with root package name */
    private int f56554x;

    /* renamed from: y  reason: collision with root package name */
    private float f56555y;

    /* renamed from: z  reason: collision with root package name */
    private int f56556z;

    public NineGridViewWrapper(Context context) {
        this(context, (AttributeSet) null);
    }

    public int getMaskColor() {
        return this.f56554x;
    }

    public int getMoreNum() {
        return this.f56553w;
    }

    public int getTextColor() {
        return this.f56556z;
    }

    public float getTextSize() {
        return this.f56555y;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f56553w > 0) {
            canvas.drawColor(this.f56554x);
            canvas.drawText(this.B, (float) (getWidth() / 2), ((float) (getHeight() / 2)) - ((this.A.ascent() + this.A.descent()) / 2.0f), this.A);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setMaskColor(int i11) {
        this.f56554x = i11;
        invalidate();
    }

    public void setMoreNum(int i11) {
        this.f56553w = i11;
        this.B = "+" + i11;
        invalidate();
    }

    public void setTextColor(int i11) {
        this.f56556z = i11;
        this.A.setColor(i11);
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f56555y = f11;
        this.A.setTextSize(f11);
        invalidate();
    }

    public NineGridViewWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NineGridViewWrapper(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f56553w = 0;
        this.f56554x = -2013265920;
        this.f56555y = 35.0f;
        this.f56556z = -1;
        this.B = "";
        this.f56555y = TypedValue.applyDimension(2, 35.0f, getContext().getResources().getDisplayMetrics());
        TextPaint textPaint = new TextPaint();
        this.A = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.A.setAntiAlias(true);
        this.A.setTextSize(this.f56555y);
        this.A.setColor(this.f56556z);
    }
}
