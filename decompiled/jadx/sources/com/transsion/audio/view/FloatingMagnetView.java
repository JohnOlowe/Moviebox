package com.transsion.audio.view;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.transsion.audio.view.EnFloatingView;

/* compiled from: source */
public abstract class FloatingMagnetView extends FrameLayout {
    public static final int MARGIN_EDGE = 13;

    /* renamed from: a  reason: collision with root package name */
    protected MoveAnimator f52243a;

    /* renamed from: b  reason: collision with root package name */
    protected int f52244b;

    /* renamed from: c  reason: collision with root package name */
    private int f52245c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f52246d;

    /* renamed from: e  reason: collision with root package name */
    private float f52247e;

    /* renamed from: f  reason: collision with root package name */
    float f52248f;

    /* renamed from: g  reason: collision with root package name */
    float f52249g;

    /* compiled from: source */
    protected class MoveAnimator implements Runnable {
        private float destinationX;
        private float destinationY;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private long startingTime;

        protected MoveAnimator() {
        }

        private void stop() {
            this.handler.removeCallbacks(this);
        }

        public void run() {
            if (FloatingMagnetView.this.getRootView() != null && FloatingMagnetView.this.getRootView().getParent() != null) {
                float min = Math.min(1.0f, ((float) (System.currentTimeMillis() - this.startingTime)) / 400.0f);
                FloatingMagnetView.this.g((this.destinationX - FloatingMagnetView.this.getX()) * min, (this.destinationY - FloatingMagnetView.this.getY()) * min);
                if (min < 1.0f) {
                    this.handler.post(this);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void start(float f11, float f12) {
            this.destinationX = f11;
            this.destinationY = f12;
            this.startingTime = System.currentTimeMillis();
            this.handler.post(this);
        }
    }

    protected FloatingMagnetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c() {
        this.f52247e = 0.0f;
    }

    private void d() {
        this.f52243a = new MoveAnimator();
        setClickable(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(boolean z10) {
        i();
        h(this.f52246d, z10);
    }

    private void f(boolean z10) {
        if (z10) {
            this.f52247e = getY();
        }
    }

    /* access modifiers changed from: private */
    public void g(float f11, float f12) {
        setX(getX() + f11);
        setY(getY() + f12);
    }

    private void h(boolean z10, boolean z11) {
        float f11;
        if (z10) {
            f11 = 13.0f;
        } else {
            f11 = (float) (this.f52244b - 13);
        }
        float y10 = getY();
        if (!z11) {
            float f12 = this.f52247e;
            if (f12 != 0.0f) {
                c();
                y10 = f12;
            }
        }
        this.f52243a.start(f11, Math.min(Math.max(0.0f, y10), (float) (this.f52245c - getHeight())));
    }

    private void i() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            this.f52244b = viewGroup.getWidth() - getWidth();
            this.f52245c = viewGroup.getHeight();
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void attach(Context context);

    /* access modifiers changed from: package-private */
    public abstract void expanded();

    /* access modifiers changed from: package-private */
    public abstract boolean isPackUp();

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        boolean z10;
        super.onConfigurationChanged(configuration);
        if (getParent() != null) {
            if (configuration.orientation == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            f(z10);
            ((ViewGroup) getParent()).post(new c(this, z10));
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void onProgress(int i11);

    /* access modifiers changed from: package-private */
    public abstract void onSlideTheLeft();

    /* access modifiers changed from: package-private */
    public abstract void onStateChanged(int i11);

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f52248f = motionEvent.getRawX();
        } else if (action == 2) {
            float rawX = motionEvent.getRawX();
            this.f52249g = rawX;
            float f11 = this.f52248f;
            if (rawX < f11 && Math.abs(rawX - f11) > 50.0f) {
                onSlideTheLeft();
                return true;
            }
        } else if ((action == 1 || action == 3) && Math.abs(motionEvent.getRawX() - this.f52248f) < 10.0f) {
            onViewClick();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* access modifiers changed from: package-private */
    public abstract void onViewClick();

    /* access modifiers changed from: package-private */
    public abstract void packUp();

    /* access modifiers changed from: package-private */
    public abstract void packUpAnimation();

    /* access modifiers changed from: package-private */
    public abstract void prepare();

    /* access modifiers changed from: package-private */
    public abstract void setOnOptionListener(EnFloatingView.f fVar);

    protected FloatingMagnetView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f52246d = true;
        this.f52248f = 0.0f;
        this.f52249g = 0.0f;
        d();
    }
}
