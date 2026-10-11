package com.transsion.publish.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: source */
public class ZoomImageView extends AppCompatImageView implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d  reason: collision with root package name */
    private boolean f59576d;

    /* renamed from: e  reason: collision with root package name */
    private float f59577e;

    /* renamed from: f  reason: collision with root package name */
    private float f59578f;

    /* renamed from: g  reason: collision with root package name */
    private float f59579g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Matrix f59580h;

    /* renamed from: i  reason: collision with root package name */
    private ScaleGestureDetector f59581i;

    /* renamed from: j  reason: collision with root package name */
    private GestureDetector f59582j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f59583k;

    /* renamed from: l  reason: collision with root package name */
    private ValueAnimator f59584l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public OverScroller f59585m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f59586n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f59587o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public ValueAnimator f59588p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public View.OnClickListener f59589q;

    /* compiled from: source */
    class a extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        a() {
        }

        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            ZoomImageView.this.scale(scaleGestureDetector);
            return true;
        }

        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            ZoomImageView.this.scaleEnd(scaleGestureDetector);
        }
    }

    /* compiled from: source */
    class b extends GestureDetector.SimpleOnGestureListener {

        /* compiled from: source */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (ZoomImageView.this.f59585m.computeScrollOffset()) {
                    int currX = ZoomImageView.this.f59585m.getCurrX();
                    int a11 = currX - ZoomImageView.this.f59586n;
                    ZoomImageView.this.f59586n = currX;
                    int currY = ZoomImageView.this.f59585m.getCurrY();
                    int b11 = currY - ZoomImageView.this.f59587o;
                    ZoomImageView.this.f59587o = currY;
                    if (a11 != 0 && b11 != 0) {
                        ZoomImageView.this.p((float) a11, (float) b11);
                    }
                }
            }
        }

        b() {
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            ZoomImageView.this.o(motionEvent.getX(), motionEvent.getY());
            return true;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ZoomImageView.this.f59586n = (int) motionEvent2.getX();
            ZoomImageView.this.f59587o = (int) motionEvent2.getY();
            RectF j11 = ZoomImageView.this.getMatrixRectF();
            if (j11 == null) {
                return false;
            }
            int a11 = ZoomImageView.this.f59586n;
            int b11 = ZoomImageView.this.f59587o;
            int round = Math.round(f11);
            int round2 = Math.round(f12);
            int round3 = Math.round(j11.width());
            int round4 = Math.round(j11.height());
            if (!(a11 == round3 && b11 == round4)) {
                ZoomImageView.this.f59585m.fling(a11, b11, round, round2, 0, round3, 0, round4, round3, round4);
            }
            if (ZoomImageView.this.f59588p != null && ZoomImageView.this.f59588p.isStarted()) {
                ZoomImageView.this.f59588p.end();
            }
            ZoomImageView.this.f59588p = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            ZoomImageView.this.f59588p.setDuration(500);
            ZoomImageView.this.f59588p.addUpdateListener(new a());
            ZoomImageView.this.f59588p.start();
            return super.onFling(motionEvent, motionEvent2, f11, f12);
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ZoomImageView.this.p(-f11, -f12);
            return true;
        }

        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ZoomImageView.this.f59589q == null) {
                return true;
            }
            ZoomImageView.this.f59589q.onClick(ZoomImageView.this);
            return true;
        }
    }

    /* compiled from: source */
    class c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f59593a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f59594b;

        c(float f11, float f12) {
            this.f59593a = f11;
            this.f59594b = f12;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() / ZoomImageView.this.getScale();
            ZoomImageView.this.f59580h.postScale(floatValue, floatValue, this.f59593a, this.f59594b);
            ZoomImageView zoomImageView = ZoomImageView.this;
            zoomImageView.setImageMatrix(zoomImageView.f59580h);
            ZoomImageView.this.q();
        }
    }

    public ZoomImageView(Context context) {
        this(context, (AttributeSet) null);
    }

    private float getDoubleDrowScale() {
        boolean z10;
        float scale = getScale();
        if (Math.abs(this.f59577e - scale) < 0.05f) {
            scale = this.f59577e;
        }
        if (Math.abs(this.f59579g - scale) < 0.05f) {
            scale = this.f59579g;
        }
        if (Math.abs(this.f59578f - scale) < 0.05f) {
            scale = this.f59578f;
        }
        float f11 = this.f59579g;
        if (scale != f11) {
            if (scale < f11) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f59583k = z10;
            return f11;
        } else if (this.f59583k) {
            return this.f59578f;
        } else {
            return this.f59577e;
        }
    }

    /* access modifiers changed from: private */
    public RectF getMatrixRectF() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        RectF rectF = new RectF(0.0f, 0.0f, (float) drawable.getMinimumWidth(), (float) drawable.getMinimumHeight());
        getImageMatrix().mapRect(rectF);
        return rectF;
    }

    /* access modifiers changed from: private */
    public float getScale() {
        float[] fArr = new float[9];
        this.f59580h.getValues(fArr);
        return fArr[0];
    }

    /* access modifiers changed from: private */
    public void o(float f11, float f12) {
        ValueAnimator valueAnimator = this.f59584l;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            r(getDoubleDrowScale(), f11, f12);
        }
    }

    /* access modifiers changed from: private */
    public void p(float f11, float f12) {
        if (getDrawable() != null) {
            RectF matrixRectF = getMatrixRectF();
            if (matrixRectF.width() <= ((float) getWidth())) {
                f11 = 0.0f;
            }
            if (matrixRectF.height() <= ((float) getHeight())) {
                f12 = 0.0f;
            }
            if (f11 != 0.0f || f12 != 0.0f) {
                this.f59580h.postTranslate(f11, f12);
                setImageMatrix(this.f59580h);
                q();
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void q() {
        /*
            r12 = this;
            android.graphics.RectF r0 = r12.getMatrixRectF()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            int r1 = r12.getWidth()
            int r2 = r12.getHeight()
            float r3 = r0.width()
            float r4 = r0.height()
            float r5 = r0.left
            float r6 = r0.right
            float r7 = r0.top
            float r0 = r0.bottom
            r8 = 0
            int r9 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            r10 = 1073741824(0x40000000, float:2.0)
            r11 = 1065353216(0x3f800000, float:1.0)
            if (r9 <= 0) goto L_0x0036
            float r1 = (float) r1
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 <= 0) goto L_0x002f
            float r1 = -r5
            goto L_0x0042
        L_0x002f:
            float r1 = r1 * r11
            float r1 = r1 / r10
            float r3 = r3 * r11
            float r3 = r3 / r10
            float r3 = r3 + r5
            float r1 = r1 - r3
            goto L_0x0042
        L_0x0036:
            float r1 = (float) r1
            int r9 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r9 >= 0) goto L_0x0041
            int r9 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r9 <= 0) goto L_0x002f
            float r1 = r1 - r6
            goto L_0x0042
        L_0x0041:
            r1 = r8
        L_0x0042:
            int r3 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x0055
            float r0 = (float) r2
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x004d
            float r8 = -r7
            goto L_0x0068
        L_0x004d:
            float r0 = r0 * r11
            float r0 = r0 / r10
            float r4 = r4 * r11
            float r4 = r4 / r10
            float r7 = r7 + r4
            float r8 = r0 - r7
            goto L_0x0068
        L_0x0055:
            float r2 = (float) r2
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x0068
            int r3 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0061
            float r8 = r2 - r0
            goto L_0x0068
        L_0x0061:
            float r2 = r2 * r11
            float r2 = r2 / r10
            float r4 = r4 * r11
            float r4 = r4 / r10
            float r7 = r7 + r4
            float r8 = r2 - r7
        L_0x0068:
            android.graphics.Matrix r0 = r12.f59580h
            r0.postTranslate(r1, r8)
            android.graphics.Matrix r0 = r12.f59580h
            r12.setImageMatrix(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.view.ZoomImageView.q():void");
    }

    private void r(float f11, float f12, float f13) {
        ValueAnimator valueAnimator = this.f59584l;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{getScale(), f11});
            this.f59584l = ofFloat;
            ofFloat.setDuration(300);
            this.f59584l.setInterpolator(new AccelerateInterpolator());
            this.f59584l.addUpdateListener(new c(f12, f13));
            this.f59584l.start();
        }
    }

    public boolean canScrollHorizontally(int i11) {
        RectF matrixRectF = getMatrixRectF();
        if (matrixRectF == null || matrixRectF.isEmpty()) {
            return false;
        }
        if (i11 > 0) {
            if (matrixRectF.right >= ((float) (getWidth() + 1))) {
                return true;
            }
            return false;
        } else if (matrixRectF.left <= -1.0f) {
            return true;
        } else {
            return false;
        }
    }

    public boolean canScrollVertically(int i11) {
        RectF matrixRectF = getMatrixRectF();
        if (matrixRectF == null || matrixRectF.isEmpty()) {
            return false;
        }
        if (i11 > 0) {
            if (matrixRectF.bottom >= ((float) (getHeight() + 1))) {
                return true;
            }
            return false;
        } else if (matrixRectF.top <= -1.0f) {
            return true;
        } else {
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    public void onGlobalLayout() {
        float f11;
        if (this.f59576d) {
            int width = getWidth();
            int height = getHeight();
            Drawable drawable = getDrawable();
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= width || intrinsicHeight > height) {
                    f11 = 1.0f;
                } else {
                    f11 = (((float) width) * 1.0f) / ((float) intrinsicWidth);
                }
                if (intrinsicWidth <= width && intrinsicHeight > height) {
                    f11 = (((float) height) * 1.0f) / ((float) intrinsicHeight);
                }
                if ((intrinsicWidth <= width && intrinsicHeight <= height) || (intrinsicWidth >= width && intrinsicHeight >= height)) {
                    f11 = Math.min((((float) width) * 1.0f) / ((float) intrinsicWidth), (((float) height) * 1.0f) / ((float) intrinsicHeight));
                }
                this.f59577e = f11;
                this.f59579g = f11 * 2.0f;
                this.f59578f = f11 * 4.0f;
                float f12 = (((float) width) * 1.0f) / 2.0f;
                float f13 = (((float) height) * 1.0f) / 2.0f;
                this.f59580h.postTranslate(f12 - ((float) (intrinsicWidth / 2)), f13 - ((float) (intrinsicHeight / 2)));
                Matrix matrix = this.f59580h;
                float f14 = this.f59577e;
                matrix.postScale(f14, f14, f12, f13);
                setImageMatrix(this.f59580h);
                this.f59576d = false;
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f59582j.onTouchEvent(motionEvent) | this.f59581i.onTouchEvent(motionEvent);
    }

    public void scale(ScaleGestureDetector scaleGestureDetector) {
        if (getDrawable() != null) {
            getScale();
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            this.f59580h.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            setImageMatrix(this.f59580h);
            q();
        }
    }

    public void scaleEnd(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor() * getScale();
        float f11 = this.f59577e;
        if (scaleFactor < f11) {
            r(f11, (float) (getWidth() / 2), (float) (getHeight() / 2));
            return;
        }
        float f12 = this.f59578f;
        if (scaleFactor > f12) {
            r(f12, (float) (getWidth() / 2), (float) (getHeight() / 2));
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f59589q = onClickListener;
    }

    public ZoomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZoomImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f59576d = true;
        this.f59583k = false;
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f59585m = new OverScroller(context);
        this.f59580h = new Matrix();
        this.f59581i = new ScaleGestureDetector(context, new a());
        this.f59582j = new GestureDetector(context, new b());
    }
}
