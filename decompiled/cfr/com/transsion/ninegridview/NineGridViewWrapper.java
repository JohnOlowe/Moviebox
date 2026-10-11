/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.google.android.material.imageview.ShapeableImageView;

public class NineGridViewWrapper
extends ShapeableImageView {
    private TextPaint A;
    private String B;
    private int w = 0;
    private int x = -2013265920;
    private float y;
    private int z;

    public NineGridViewWrapper(Context context) {
        this(context, null);
    }

    public NineGridViewWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NineGridViewWrapper(Context object, AttributeSet object2, int n8) {
        super((Context)object, (AttributeSet)object2, n8);
        float f9;
        this.y = f9 = 35.0f;
        this.z = -1;
        this.B = "";
        object2 = this.getContext().getResources().getDisplayMetrics();
        this.y = f9 = TypedValue.applyDimension(2, f9, (DisplayMetrics)object2);
        this.A = object = new TextPaint();
        object2 = Paint.Align.CENTER;
        ((Paint)object).setTextAlign((Paint.Align)((Object)object2));
        this.A.setAntiAlias(true);
        object = this.A;
        float f10 = this.y;
        ((Paint)object).setTextSize(f10);
        object = this.A;
        int n9 = this.z;
        ((Paint)object).setColor(n9);
    }

    public int getMaskColor() {
        return this.x;
    }

    public int getMoreNum() {
        return this.w;
    }

    public int getTextColor() {
        return this.z;
    }

    public float getTextSize() {
        return this.y;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int n8 = this.w;
        if (n8 > 0) {
            n8 = this.x;
            canvas.drawColor(n8);
            n8 = this.getHeight() / 2;
            float f9 = n8;
            float f10 = this.A.ascent();
            TextPaint textPaint = this.A;
            float f11 = textPaint.descent();
            f10 = (f10 + f11) / 2.0f;
            String string2 = this.B;
            int n9 = this.getWidth() / 2;
            f11 = n9;
            TextPaint textPaint2 = this.A;
            canvas.drawText(string2, f11, f9 -= f10, textPaint2);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setMaskColor(int n8) {
        this.x = n8;
        this.invalidate();
    }

    public void setMoreNum(int n8) {
        String string2;
        this.w = n8;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("+");
        stringBuilder.append(n8);
        this.B = string2 = stringBuilder.toString();
        this.invalidate();
    }

    public void setTextColor(int n8) {
        this.z = n8;
        this.A.setColor(n8);
        this.invalidate();
    }

    public void setTextSize(float f9) {
        this.y = f9;
        this.A.setTextSize(f9);
        this.invalidate();
    }
}

