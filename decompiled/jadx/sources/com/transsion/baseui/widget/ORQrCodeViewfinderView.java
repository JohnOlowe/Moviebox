package com.transsion.baseui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.core.view.InputDeviceCompat;
import com.google.zxing.k;
import com.journeyapps.barcodescanner.CameraPreview;
import com.journeyapps.barcodescanner.ViewfinderView;
import com.transsion.baseui.R$styleable;
import java.util.List;
import xe.q;

/* compiled from: source */
public class ORQrCodeViewfinderView extends ViewfinderView {
    public static final long INT_ANIMATION_DELAY = 12;
    public Paint mBitmapPaint;
    public int mLineColor;
    public float mLineDepth = ((float) b(4));
    public float mLineRate = 0.1f;
    public LinearGradient mLinearGradient;
    public float[] mPositions = {0.0f, 0.5f, 1.0f};
    public float mScanFrameHeight;
    public float mScanFrameWidth;
    public int[] mScanLineColor = {0, InputDeviceCompat.SOURCE_ANY, 0};
    public float mScanLineDepth = ((float) b(4));
    public float mScanLineDy = ((float) b(3));
    public int mScanLinePosition = 0;

    public ORQrCodeViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ORQrCodeViewfinderView);
        this.mLineColor = obtainStyledAttributes.getColor(R$styleable.ORQrCodeViewfinderView_lineColor, InputDeviceCompat.SOURCE_ANY);
        this.mScanLineColor[1] = obtainStyledAttributes.getColor(R$styleable.ORQrCodeViewfinderView_cornerColor, InputDeviceCompat.SOURCE_ANY);
        this.mScanFrameWidth = obtainStyledAttributes.getDimension(R$styleable.ORQrCodeViewfinderView_scanFrameWidth, (float) b(160));
        this.mScanFrameHeight = obtainStyledAttributes.getDimension(R$styleable.ORQrCodeViewfinderView_scanFrameHeight, (float) b(160));
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.mBitmapPaint = paint;
        paint.setAntiAlias(true);
    }

    private int b(int i11) {
        return (int) ((((float) i11) * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* access modifiers changed from: protected */
    public void a() {
        CameraPreview cameraPreview = this.f41742k;
        if (cameraPreview != null) {
            cameraPreview.setFramingRectSize(new q((int) this.mScanFrameWidth, (int) this.mScanFrameHeight));
            Rect framingRect = this.f41742k.getFramingRect();
            q previewSize = this.f41742k.getPreviewSize();
            if (framingRect != null && previewSize != null) {
                this.f41743l = framingRect;
                this.f41744m = previewSize;
            }
        }
    }

    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        int i11;
        a();
        Rect rect = this.f41743l;
        if (rect != null && this.f41744m != null) {
            int width = getWidth();
            int height = getHeight();
            Paint paint = this.f41732a;
            if (this.f41733b != null) {
                i11 = this.f41735d;
            } else {
                i11 = this.f41734c;
            }
            paint.setColor(i11);
            float f11 = (float) width;
            canvas.drawRect(0.0f, 0.0f, f11, (float) rect.top, this.f41732a);
            canvas.drawRect(0.0f, (float) rect.top, (float) rect.left, (float) (rect.bottom + 1), this.f41732a);
            Canvas canvas2 = canvas;
            float f12 = f11;
            canvas2.drawRect((float) (rect.right + 1), (float) rect.top, f12, (float) (rect.bottom + 1), this.f41732a);
            canvas2.drawRect(0.0f, (float) (rect.bottom + 1), f12, (float) height, this.f41732a);
            this.f41732a.setColor(this.mLineColor);
            int i12 = rect.left;
            canvas.drawRect((float) i12, (float) rect.top, ((float) i12) + (((float) rect.width()) * this.mLineRate), ((float) rect.top) + this.mLineDepth, this.f41732a);
            int i13 = rect.left;
            int i14 = rect.top;
            Canvas canvas3 = canvas;
            canvas3.drawRect((float) i13, (float) i14, this.mLineDepth + ((float) i13), ((float) i14) + (((float) rect.height()) * this.mLineRate), this.f41732a);
            float width2 = ((float) rect.right) - (((float) rect.width()) * this.mLineRate);
            int i15 = rect.top;
            canvas.drawRect(width2, (float) i15, (float) rect.right, ((float) i15) + this.mLineDepth, this.f41732a);
            int i16 = rect.right;
            float f13 = ((float) i16) - this.mLineDepth;
            int i17 = rect.top;
            canvas.drawRect(f13, (float) i17, (float) i16, ((float) i17) + (((float) rect.height()) * this.mLineRate), this.f41732a);
            int i18 = rect.left;
            canvas.drawRect((float) i18, ((float) rect.bottom) - this.mLineDepth, ((float) i18) + (((float) rect.width()) * this.mLineRate), (float) rect.bottom, this.f41732a);
            canvas.drawRect((float) rect.left, ((float) rect.bottom) - (((float) rect.height()) * this.mLineRate), ((float) rect.left) + this.mLineDepth, (float) rect.bottom, this.f41732a);
            float width3 = ((float) rect.right) - (((float) rect.width()) * this.mLineRate);
            int i19 = rect.bottom;
            canvas.drawRect(width3, ((float) i19) - this.mLineDepth, (float) rect.right, (float) i19, this.f41732a);
            canvas.drawRect(((float) rect.right) - this.mLineDepth, ((float) rect.bottom) - (((float) rect.height()) * this.mLineRate), (float) rect.right, (float) rect.bottom, this.f41732a);
            if (this.f41733b != null) {
                this.f41732a.setAlpha(160);
                canvas.drawBitmap(this.f41733b, (Rect) null, rect, this.f41732a);
            } else {
                int i20 = (int) (((float) this.mScanLinePosition) + this.mScanLineDy);
                this.mScanLinePosition = i20;
                if (i20 >= rect.height()) {
                    this.mScanLinePosition = 0;
                }
                float f14 = (float) rect.left;
                int i21 = rect.top;
                int i22 = this.mScanLinePosition;
                LinearGradient linearGradient = new LinearGradient(f14, (float) (i21 + i22), (float) rect.right, (float) (i21 + i22), this.mScanLineColor, this.mPositions, Shader.TileMode.CLAMP);
                this.mLinearGradient = linearGradient;
                this.f41732a.setShader(linearGradient);
                float f15 = (float) rect.left;
                int i23 = rect.top;
                int i24 = this.mScanLinePosition;
                canvas.drawRect(f15, (float) (i23 + i24), (float) rect.right, ((float) (i23 + i24)) + this.mScanLineDepth, this.f41732a);
                this.f41732a.setShader((Shader) null);
                float width4 = ((float) getWidth()) / ((float) this.f41744m.f49936a);
                float height2 = ((float) getHeight()) / ((float) this.f41744m.f49937b);
                if (!this.f41741j.isEmpty()) {
                    this.f41732a.setAlpha(80);
                    this.f41732a.setColor(this.f41737f);
                    for (k kVar : this.f41741j) {
                        canvas.drawCircle((float) ((int) (kVar.c() * width4)), (float) ((int) (kVar.d() * height2)), 3.0f, this.f41732a);
                    }
                    this.f41741j.clear();
                }
                if (!this.f41740i.isEmpty()) {
                    this.f41732a.setAlpha(160);
                    this.f41732a.setColor(this.f41737f);
                    for (k kVar2 : this.f41740i) {
                        canvas.drawCircle((float) ((int) (kVar2.c() * width4)), (float) ((int) (kVar2.d() * height2)), 6.0f, this.f41732a);
                    }
                    List list = this.f41740i;
                    List list2 = this.f41741j;
                    this.f41740i = list2;
                    this.f41741j = list;
                    list2.clear();
                }
            }
            postInvalidateDelayed(12, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
        }
    }
}
