package com.transsion.publish.view.clip;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

/* compiled from: source */
public class ClipImageView extends BaseClipImageView implements ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener {
    public static float SCALE_MAX = 4.0f;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static float f59596t = 2.0f;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public float f59597d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f59598e;

    /* renamed from: f  reason: collision with root package name */
    private final float[] f59599f;

    /* renamed from: g  reason: collision with root package name */
    private ScaleGestureDetector f59600g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final Matrix f59601h;

    /* renamed from: i  reason: collision with root package name */
    private GestureDetector f59602i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f59603j;

    /* renamed from: k  reason: collision with root package name */
    private int f59604k;

    /* renamed from: l  reason: collision with root package name */
    private float f59605l;

    /* renamed from: m  reason: collision with root package name */
    private float f59606m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f59607n;

    /* renamed from: o  reason: collision with root package name */
    private int f59608o;

    /* renamed from: p  reason: collision with root package name */
    private int f59609p;

    /* renamed from: q  reason: collision with root package name */
    private int f59610q;

    /* renamed from: r  reason: collision with root package name */
    private int f59611r;

    /* renamed from: s  reason: collision with root package name */
    private int f59612s;

    /* compiled from: source */
    private class AutoScaleRunnable implements Runnable {
        static final float BIGGER = 1.07f;
        static final float SMALLER = 0.93f;
        private float mTargetScale;
        private float tmpScale;

        /* renamed from: x  reason: collision with root package name */
        private float f59613x;

        /* renamed from: y  reason: collision with root package name */
        private float f59614y;

        public AutoScaleRunnable(float f11, float f12, float f13) {
            this.mTargetScale = f11;
            this.f59613x = f12;
            this.f59614y = f13;
            if (ClipImageView.this.getScale() < this.mTargetScale) {
                this.tmpScale = BIGGER;
            } else {
                this.tmpScale = SMALLER;
            }
        }

        public void run() {
            Matrix c11 = ClipImageView.this.f59601h;
            float f11 = this.tmpScale;
            c11.postScale(f11, f11, this.f59613x, this.f59614y);
            ClipImageView.this.g();
            ClipImageView clipImageView = ClipImageView.this;
            clipImageView.setImageMatrix(clipImageView.f59601h);
            float scale = ClipImageView.this.getScale();
            float f12 = this.tmpScale;
            if ((f12 <= 1.0f || scale >= this.mTargetScale) && (f12 >= 1.0f || this.mTargetScale >= scale)) {
                float f13 = this.mTargetScale / scale;
                ClipImageView.this.f59601h.postScale(f13, f13, this.f59613x, this.f59614y);
                ClipImageView.this.g();
                ClipImageView clipImageView2 = ClipImageView.this;
                clipImageView2.setImageMatrix(clipImageView2.f59601h);
                ClipImageView.this.f59603j = false;
                return;
            }
            ClipImageView.this.postDelayed(this, 16);
        }
    }

    /* compiled from: source */
    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (ClipImageView.this.f59603j) {
                return true;
            }
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (ClipImageView.this.getScale() < ClipImageView.f59596t) {
                ClipImageView clipImageView = ClipImageView.this;
                clipImageView.postDelayed(new AutoScaleRunnable(ClipImageView.f59596t, x10, y10), 16);
                ClipImageView.this.f59603j = true;
            } else {
                ClipImageView clipImageView2 = ClipImageView.this;
                clipImageView2.postDelayed(new AutoScaleRunnable(clipImageView2.f59597d, x10, y10), 16);
                ClipImageView.this.f59603j = true;
            }
            return true;
        }
    }

    public ClipImageView(Context context) {
        this(context, (AttributeSet) null);
    }

    /* access modifiers changed from: private */
    public void g() {
        float f11;
        RectF matrixRectF = getMatrixRectF();
        int width = getWidth();
        int height = getHeight();
        int i11 = this.f59609p;
        float f12 = 0.0f;
        if (((double) matrixRectF.width()) + 0.01d >= ((double) (width - (i11 * 2)))) {
            float f13 = matrixRectF.left;
            if (f13 > ((float) i11)) {
                f11 = (-f13) + ((float) i11);
            } else {
                f11 = 0.0f;
            }
            float f14 = matrixRectF.right;
            if (f14 < ((float) (width - i11))) {
                f11 = ((float) (width - i11)) - f14;
            }
        } else {
            f11 = 0.0f;
        }
        int i12 = this.f59612s;
        if (((double) matrixRectF.height()) + 0.01d >= ((double) (height - (i12 * 2)))) {
            float f15 = matrixRectF.top;
            if (f15 > ((float) i12)) {
                f12 = (-f15) + ((float) i12);
            }
            float f16 = matrixRectF.bottom;
            if (f16 < ((float) (height - i12))) {
                f12 = ((float) (height - i12)) - f16;
            }
        }
        this.f59601h.postTranslate(f11, f12);
    }

    private RectF getMatrixRectF() {
        Matrix matrix = this.f59601h;
        RectF rectF = new RectF();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    private boolean h(float f11, float f12) {
        if (Math.sqrt((double) ((f11 * f11) + (f12 * f12))) >= ((double) this.f59604k)) {
            return true;
        }
        return false;
    }

    public Bitmap clip() {
        return clip((Rect) null);
    }

    public final float getScale() {
        this.f59601h.getValues(this.f59599f);
        return this.f59599f[0];
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }

    public void onGlobalLayout() {
        Drawable drawable;
        if (this.f59598e && (drawable = getDrawable()) != null) {
            if (this.f59610q == 0) {
                this.f59612s = (getHeight() - (getWidth() - (this.f59609p * 2))) / 2;
            } else {
                this.f59609p = (getWidth() - this.f59610q) / 2;
                this.f59612s = (getHeight() - this.f59611r) / 2;
            }
            float intrinsicWidth = (float) drawable.getIntrinsicWidth();
            float intrinsicHeight = (float) drawable.getIntrinsicHeight();
            float max = Math.max((((float) getWidth()) - ((float) (this.f59609p * 2))) / intrinsicWidth, (((float) getHeight()) - ((float) (this.f59612s * 2))) / intrinsicHeight);
            this.f59597d = max;
            f59596t = max * 2.0f;
            SCALE_MAX = 4.0f * max;
            this.f59601h.postTranslate((((float) getWidth()) - intrinsicWidth) / 2.0f, (((float) getHeight()) - intrinsicHeight) / 2.0f);
            this.f59601h.postScale(max, max, (float) (getWidth() / 2), (float) (getHeight() / 2));
            setImageMatrix(this.f59601h);
            this.f59598e = false;
        }
    }

    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scale = getScale();
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (getDrawable() == null) {
            return true;
        }
        float f11 = SCALE_MAX;
        if ((scale < f11 && scaleFactor > 1.0f) || (scale > this.f59597d && scaleFactor < 1.0f)) {
            float f12 = this.f59597d;
            if (scaleFactor * scale < f12) {
                scaleFactor = f12 / scale;
            }
            if (scaleFactor * scale > f11) {
                scaleFactor = f11 / scale;
            }
            this.f59601h.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            g();
            setImageMatrix(this.f59601h);
        }
        return true;
    }

    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0040, code lost:
        if (r10 != 3) goto L_0x009c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            r9 = this;
            android.view.GestureDetector r10 = r9.f59602i
            boolean r10 = r10.onTouchEvent(r11)
            r0 = 1
            if (r10 == 0) goto L_0x000a
            return r0
        L_0x000a:
            android.view.ScaleGestureDetector r10 = r9.f59600g
            r10.onTouchEvent(r11)
            int r10 = r11.getPointerCount()
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r2
            r5 = r4
        L_0x0018:
            if (r3 >= r10) goto L_0x0027
            float r6 = r11.getX(r3)
            float r4 = r4 + r6
            float r6 = r11.getY(r3)
            float r5 = r5 + r6
            int r3 = r3 + 1
            goto L_0x0018
        L_0x0027:
            float r3 = (float) r10
            float r4 = r4 / r3
            float r5 = r5 / r3
            int r3 = r9.f59608o
            if (r10 == r3) goto L_0x0034
            r9.f59607n = r1
            r9.f59605l = r4
            r9.f59606m = r5
        L_0x0034:
            r9.f59608o = r10
            int r10 = r11.getAction()
            if (r10 == r0) goto L_0x009a
            r11 = 2
            if (r10 == r11) goto L_0x0043
            r11 = 3
            if (r10 == r11) goto L_0x009a
            goto L_0x009c
        L_0x0043:
            float r10 = r9.f59605l
            float r10 = r4 - r10
            float r1 = r9.f59606m
            float r1 = r5 - r1
            boolean r3 = r9.f59607n
            if (r3 != 0) goto L_0x0055
            boolean r3 = r9.h(r10, r1)
            r9.f59607n = r3
        L_0x0055:
            boolean r3 = r9.f59607n
            if (r3 == 0) goto L_0x0095
            android.graphics.drawable.Drawable r3 = r9.getDrawable()
            if (r3 == 0) goto L_0x0095
            android.graphics.RectF r3 = r9.getMatrixRectF()
            float r6 = r3.width()
            int r7 = r9.getWidth()
            int r8 = r9.f59609p
            int r8 = r8 * r11
            int r7 = r7 - r8
            float r7 = (float) r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 > 0) goto L_0x0075
            r10 = r2
        L_0x0075:
            float r3 = r3.height()
            int r6 = r9.getHeight()
            int r7 = r9.f59612s
            int r7 = r7 * r11
            int r6 = r6 - r7
            float r11 = (float) r6
            int r11 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r11 > 0) goto L_0x0087
            goto L_0x0088
        L_0x0087:
            r2 = r1
        L_0x0088:
            android.graphics.Matrix r11 = r9.f59601h
            r11.postTranslate(r10, r2)
            r9.g()
            android.graphics.Matrix r10 = r9.f59601h
            r9.setImageMatrix(r10)
        L_0x0095:
            r9.f59605l = r4
            r9.f59606m = r5
            goto L_0x009c
        L_0x009a:
            r9.f59608o = r1
        L_0x009c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.view.clip.ClipImageView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setCropWH(int i11, int i12) {
        this.f59610q = i11;
        this.f59611r = i12;
    }

    public ClipImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f59597d = 1.0f;
        this.f59598e = true;
        this.f59599f = new float[9];
        this.f59600g = null;
        this.f59601h = new Matrix();
        this.f59609p = 16;
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f59602i = new GestureDetector(context, new a());
        this.f59600g = new ScaleGestureDetector(context, this);
        setOnTouchListener(this);
    }

    public Bitmap clip(Rect rect) {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(createBitmap));
        if (rect == null) {
            return Bitmap.createBitmap(createBitmap, this.f59609p, this.f59612s, getWidth() - (this.f59609p * 2), getWidth() - (this.f59609p * 2));
        }
        return (rect.width() <= 0 || rect.height() <= 0) ? createBitmap : Bitmap.createBitmap(createBitmap, rect.left, rect.top, rect.width(), rect.height());
    }

    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }
}
