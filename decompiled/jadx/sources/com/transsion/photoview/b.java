package com.transsion.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: source */
class b {

    /* renamed from: a  reason: collision with root package name */
    private int f56773a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f56774b = 0;

    /* renamed from: c  reason: collision with root package name */
    private final ScaleGestureDetector f56775c;

    /* renamed from: d  reason: collision with root package name */
    private VelocityTracker f56776d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f56777e;

    /* renamed from: f  reason: collision with root package name */
    private float f56778f;

    /* renamed from: g  reason: collision with root package name */
    private float f56779g;

    /* renamed from: h  reason: collision with root package name */
    private final float f56780h;

    /* renamed from: i  reason: collision with root package name */
    private final float f56781i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final c f56782j;

    /* renamed from: k  reason: collision with root package name */
    private float f56783k;

    /* renamed from: l  reason: collision with root package name */
    private float f56784l;

    /* renamed from: m  reason: collision with root package name */
    private float f56785m;

    /* renamed from: n  reason: collision with root package name */
    private float f56786n;

    b(Context context, c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f56781i = (float) viewConfiguration.getScaledMinimumFlingVelocity();
        this.f56780h = (float) viewConfiguration.getScaledTouchSlop();
        this.f56782j = cVar;
        this.f56775c = new ScaleGestureDetector(context, new a());
    }

    private float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f56774b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    private float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f56774b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    private boolean i(MotionEvent motionEvent) {
        boolean z10;
        int i11;
        int action = motionEvent.getAction() & 255;
        int i12 = 0;
        if (action == 0) {
            this.f56773a = motionEvent.getPointerId(0);
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f56776d = obtain;
            if (obtain != null) {
                obtain.addMovement(motionEvent);
            }
            this.f56778f = b(motionEvent);
            this.f56779g = c(motionEvent);
            this.f56777e = false;
            this.f56783k = motionEvent.getRawY();
            this.f56784l = motionEvent.getRawX();
        } else if (action == 1) {
            this.f56773a = -1;
            if (this.f56777e && this.f56776d != null) {
                this.f56778f = b(motionEvent);
                this.f56779g = c(motionEvent);
                this.f56776d.addMovement(motionEvent);
                this.f56776d.computeCurrentVelocity(1000);
                float xVelocity = this.f56776d.getXVelocity();
                float yVelocity = this.f56776d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f56781i) {
                    this.f56782j.e(this.f56778f, this.f56779g, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker = this.f56776d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f56776d = null;
            }
        } else if (action == 2) {
            this.f56785m = motionEvent.getRawY() - this.f56783k;
            this.f56786n = motionEvent.getRawX() - this.f56784l;
            float b11 = b(motionEvent);
            float c11 = c(motionEvent);
            float f11 = b11 - this.f56778f;
            float f12 = c11 - this.f56779g;
            if (!this.f56777e) {
                if (Math.sqrt((double) ((f11 * f11) + (f12 * f12))) >= ((double) this.f56780h)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f56777e = z10;
            }
            if (this.f56777e) {
                this.f56782j.b(f11, f12);
                this.f56778f = b11;
                this.f56779g = c11;
                VelocityTracker velocityTracker2 = this.f56776d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f56773a = -1;
            VelocityTracker velocityTracker3 = this.f56776d;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f56776d = null;
            }
        } else if (action == 6) {
            int b12 = o.b(motionEvent.getAction());
            if (motionEvent.getPointerId(b12) == this.f56773a) {
                if (b12 == 0) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                this.f56773a = motionEvent.getPointerId(i11);
                this.f56778f = motionEvent.getX(i11);
                this.f56779g = motionEvent.getY(i11);
            }
        }
        int i13 = this.f56773a;
        if (i13 != -1) {
            i12 = i13;
        }
        this.f56774b = motionEvent.findPointerIndex(i12);
        return true;
    }

    public float d() {
        return this.f56786n;
    }

    public float e() {
        return this.f56785m;
    }

    public boolean f() {
        return this.f56777e;
    }

    public boolean g() {
        return this.f56775c.isInProgress();
    }

    public boolean h(MotionEvent motionEvent) {
        try {
            this.f56775c.onTouchEvent(motionEvent);
            return i(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* compiled from: source */
    class a implements ScaleGestureDetector.OnScaleGestureListener {

        /* renamed from: a  reason: collision with root package name */
        private float f56787a;

        /* renamed from: b  reason: collision with root package name */
        private float f56788b = 0.0f;

        a() {
        }

        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            if (scaleFactor < 0.0f) {
                return true;
            }
            b.this.f56782j.c(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), scaleGestureDetector.getFocusX() - this.f56787a, scaleGestureDetector.getFocusY() - this.f56788b);
            this.f56787a = scaleGestureDetector.getFocusX();
            this.f56788b = scaleGestureDetector.getFocusY();
            return true;
        }

        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            this.f56787a = scaleGestureDetector.getFocusX();
            this.f56788b = scaleGestureDetector.getFocusY();
            return true;
        }

        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }
}
