package com.transsion.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* compiled from: source */
public class PhotoViewAttachment implements View.OnTouchListener, View.OnLayoutChangeListener {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Interpolator f56744a = new AccelerateDecelerateInterpolator();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f56745b = 200;

    /* renamed from: c  reason: collision with root package name */
    private float f56746c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    private float f56747d = 1.75f;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public float f56748e = 3.0f;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f56749f = true;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f56750g = false;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f56751h;

    /* renamed from: i  reason: collision with root package name */
    private GestureDetector f56752i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public b f56753j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public n f56754k;

    /* renamed from: l  reason: collision with root package name */
    private final Matrix f56755l = new Matrix();

    /* renamed from: m  reason: collision with root package name */
    private final Matrix f56756m = new Matrix();
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final Matrix f56757n = new Matrix();

    /* renamed from: o  reason: collision with root package name */
    private final RectF f56758o = new RectF();

    /* renamed from: p  reason: collision with root package name */
    private final float[] f56759p = new float[9];
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public View.OnClickListener f56760q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public View.OnLongClickListener f56761r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public FlingRunnable f56762s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public int f56763t = 2;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public int f56764u = 2;

    /* renamed from: v  reason: collision with root package name */
    private float f56765v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f56766w = true;

    /* renamed from: x  reason: collision with root package name */
    private ImageView.ScaleType f56767x = ImageView.ScaleType.FIT_CENTER;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public final c f56768y;

    /* compiled from: source */
    private class AnimatedZoomRunnable implements Runnable {
        private final float mFocalX;
        private final float mFocalY;
        private final long mStartTime = System.currentTimeMillis();
        private final float mZoomEnd;
        private final float mZoomStart;

        public AnimatedZoomRunnable(float f11, float f12, float f13, float f14) {
            this.mFocalX = f13;
            this.mFocalY = f14;
            this.mZoomStart = f11;
            this.mZoomEnd = f12;
        }

        private float interpolate() {
            return PhotoViewAttachment.this.f56744a.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.mStartTime)) * 1.0f) / ((float) PhotoViewAttachment.this.f56745b)));
        }

        public void run() {
            float interpolate = interpolate();
            float f11 = this.mZoomStart;
            PhotoViewAttachment.this.f56768y.d((f11 + ((this.mZoomEnd - f11) * interpolate)) / PhotoViewAttachment.this.M(), this.mFocalX, this.mFocalY);
            if (interpolate < 1.0f) {
                a.a(PhotoViewAttachment.this.f56751h, this);
            }
        }
    }

    /* compiled from: source */
    private class FlingRunnable implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final OverScroller mScroller;

        public FlingRunnable(Context context) {
            this.mScroller = new OverScroller(context);
        }

        public void cancelFling() {
            this.mScroller.forceFinished(true);
        }

        public void fling(int i11, int i12, int i13, int i14) {
            int i15;
            int i16;
            int i17;
            int i18;
            RectF D = PhotoViewAttachment.this.D();
            if (D != null) {
                int round = Math.round(-D.left);
                float f11 = (float) i11;
                if (f11 < D.width()) {
                    i15 = Math.round(D.width() - f11);
                    i16 = 0;
                } else {
                    i16 = round;
                    i15 = i16;
                }
                int round2 = Math.round(-D.top);
                float f12 = (float) i12;
                if (f12 < D.height()) {
                    i17 = Math.round(D.height() - f12);
                    i18 = 0;
                } else {
                    i18 = round2;
                    i17 = i18;
                }
                this.mCurrentX = round;
                this.mCurrentY = round2;
                if (round != i15 || round2 != i17) {
                    this.mScroller.fling(round, round2, i13, i14, i16, i15, i18, i17, 0, 0);
                }
            }
        }

        public void run() {
            if (!this.mScroller.isFinished() && this.mScroller.computeScrollOffset()) {
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                PhotoViewAttachment.this.f56757n.postTranslate((float) (this.mCurrentX - currX), (float) (this.mCurrentY - currY));
                PhotoViewAttachment.this.A();
                this.mCurrentX = currX;
                this.mCurrentY = currY;
                a.a(PhotoViewAttachment.this.f56751h, this);
            }
        }
    }

    /* compiled from: source */
    class a implements c {
        a() {
        }

        public void b(float f11, float f12) {
            if (!PhotoViewAttachment.this.f56753j.g()) {
                j unused = PhotoViewAttachment.this.getClass();
                PhotoViewAttachment.this.f56757n.postTranslate(f11, f12);
                PhotoViewAttachment.this.A();
                ViewParent parent = PhotoViewAttachment.this.f56751h.getParent();
                if (!PhotoViewAttachment.this.f56749f || PhotoViewAttachment.this.f56753j.g() || PhotoViewAttachment.this.f56750g) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else if ((PhotoViewAttachment.this.f56763t == 2 || ((PhotoViewAttachment.this.f56763t == 0 && f11 >= 1.0f) || ((PhotoViewAttachment.this.f56763t == 1 && f11 <= -1.0f) || ((PhotoViewAttachment.this.f56764u == 0 && f12 >= 1.0f) || (PhotoViewAttachment.this.f56764u == 1 && f12 <= -1.0f))))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                    PhotoViewAttachment.this.f56754k.e(PhotoViewAttachment.this.M(), PhotoViewAttachment.this.f56753j.d(), PhotoViewAttachment.this.f56753j.e());
                }
            }
        }

        public void c(float f11, float f12, float f13, float f14, float f15) {
            if (!PhotoViewAttachment.this.f56754k.h()) {
                if (PhotoViewAttachment.this.M() < PhotoViewAttachment.this.f56748e || f11 < 1.0f) {
                    g unused = PhotoViewAttachment.this.getClass();
                    PhotoViewAttachment.this.f56757n.postScale(f11, f11, f12, f13);
                    PhotoViewAttachment.this.f56757n.postTranslate(f14, f15);
                    PhotoViewAttachment.this.A();
                }
            }
        }

        public void d(float f11, float f12, float f13) {
            c(f11, f12, f13, 0.0f, 0.0f);
        }

        public void e(float f11, float f12, float f13, float f14) {
            PhotoViewAttachment photoViewAttachment = PhotoViewAttachment.this;
            photoViewAttachment.f56762s = new FlingRunnable(photoViewAttachment.f56751h.getContext());
            FlingRunnable c11 = PhotoViewAttachment.this.f56762s;
            PhotoViewAttachment photoViewAttachment2 = PhotoViewAttachment.this;
            int y10 = photoViewAttachment2.I(photoViewAttachment2.f56751h);
            PhotoViewAttachment photoViewAttachment3 = PhotoViewAttachment.this;
            c11.fling(y10, photoViewAttachment3.H(photoViewAttachment3.f56751h), (int) f13, (int) f14);
            PhotoViewAttachment.this.f56751h.post(PhotoViewAttachment.this.f56762s);
        }
    }

    /* compiled from: source */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            h unused = PhotoViewAttachment.this.getClass();
            return false;
        }

        public void onLongPress(MotionEvent motionEvent) {
            if (PhotoViewAttachment.this.f56761r != null) {
                PhotoViewAttachment.this.f56761r.onLongClick(PhotoViewAttachment.this.f56751h);
            }
        }
    }

    /* compiled from: source */
    class c implements GestureDetector.OnDoubleTapListener {
        c() {
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float M = PhotoViewAttachment.this.M();
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                if (M < PhotoViewAttachment.this.K()) {
                    PhotoViewAttachment photoViewAttachment = PhotoViewAttachment.this;
                    photoViewAttachment.m0(photoViewAttachment.K(), x10, y10, true);
                } else if (M < PhotoViewAttachment.this.K() || M >= PhotoViewAttachment.this.J()) {
                    PhotoViewAttachment photoViewAttachment2 = PhotoViewAttachment.this;
                    photoViewAttachment2.m0(photoViewAttachment2.L(), x10, y10, true);
                } else {
                    PhotoViewAttachment photoViewAttachment3 = PhotoViewAttachment.this;
                    photoViewAttachment3.m0(photoViewAttachment3.J(), x10, y10, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (PhotoViewAttachment.this.f56760q != null) {
                PhotoViewAttachment.this.f56760q.onClick(PhotoViewAttachment.this.f56751h);
            }
            RectF D = PhotoViewAttachment.this.D();
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            k unused = PhotoViewAttachment.this.getClass();
            if (D == null) {
                return false;
            }
            if (D.contains(x10, y10)) {
                D.width();
                D.height();
                f unused2 = PhotoViewAttachment.this.getClass();
                return true;
            }
            e unused3 = PhotoViewAttachment.this.getClass();
            return false;
        }
    }

    /* compiled from: source */
    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f56772a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f56772a = r0
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f56772a     // Catch:{ NoSuchFieldError -> 0x001d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f56772a     // Catch:{ NoSuchFieldError -> 0x0028 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f56772a     // Catch:{ NoSuchFieldError -> 0x0033 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.photoview.PhotoViewAttachment.d.<clinit>():void");
        }
    }

    public PhotoViewAttachment(ImageView imageView) {
        a aVar = new a();
        this.f56768y = aVar;
        this.f56751h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f56765v = 0.0f;
            this.f56753j = new b(imageView.getContext(), aVar);
            Q(imageView);
            this.f56754k = new n(imageView);
        }
    }

    /* access modifiers changed from: private */
    public void A() {
        if (B()) {
            V(F());
        }
    }

    private boolean B() {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        RectF E = E(F());
        if (E == null) {
            return false;
        }
        float height = E.height();
        float width = E.width();
        float H = (float) H(this.f56751h);
        float f16 = 0.0f;
        if (height <= H) {
            int i11 = d.f56772a[this.f56767x.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    f14 = (H - height) / 2.0f;
                    f15 = E.top;
                } else {
                    f14 = H - height;
                    f15 = E.top;
                }
                f11 = f14 - f15;
            } else {
                f11 = -E.top;
            }
            this.f56764u = 2;
        } else {
            float f17 = E.top;
            if (f17 > 0.0f) {
                this.f56764u = 0;
                f11 = -f17;
            } else {
                float f18 = E.bottom;
                if (f18 < H) {
                    this.f56764u = 1;
                    f11 = H - f18;
                } else {
                    this.f56764u = -1;
                    f11 = 0.0f;
                }
            }
        }
        float I = (float) I(this.f56751h);
        if (width <= I) {
            int i12 = d.f56772a[this.f56767x.ordinal()];
            if (i12 != 2) {
                if (i12 != 3) {
                    f12 = (I - width) / 2.0f;
                    f13 = E.left;
                } else {
                    f12 = I - width;
                    f13 = E.left;
                }
                f16 = f12 - f13;
            } else {
                f16 = -E.left;
            }
            this.f56763t = 2;
        } else {
            float f19 = E.left;
            if (f19 > 0.0f) {
                this.f56763t = 0;
                f16 = -f19;
            } else {
                float f20 = E.right;
                if (f20 < I) {
                    f16 = I - f20;
                    this.f56763t = 1;
                } else {
                    this.f56763t = -1;
                }
            }
        }
        this.f56757n.postTranslate(f16, f11);
        return true;
    }

    private RectF E(Matrix matrix) {
        Drawable drawable = this.f56751h.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f56758o.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
        matrix.mapRect(this.f56758o);
        return this.f56758o;
    }

    private Matrix F() {
        this.f56756m.set(this.f56755l);
        this.f56756m.postConcat(this.f56757n);
        return this.f56756m;
    }

    /* access modifiers changed from: private */
    public int H(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* access modifiers changed from: private */
    public int I(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingStart()) - imageView.getPaddingEnd();
    }

    private float P(Matrix matrix, int i11) {
        matrix.getValues(this.f56759p);
        return this.f56759p[i11];
    }

    private void Q(ImageView imageView) {
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.f56752i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    private void S() {
        this.f56757n.reset();
        j0(this.f56765v);
        V(F());
        B();
    }

    private void V(Matrix matrix) {
        this.f56751h.setImageMatrix(matrix);
    }

    private void u0(Drawable drawable) {
        if (drawable != null) {
            float I = (float) I(this.f56751h);
            float H = (float) H(this.f56751h);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f56755l.reset();
            float f11 = (float) intrinsicWidth;
            float f12 = I / f11;
            float f13 = (float) intrinsicHeight;
            float f14 = H / f13;
            ImageView.ScaleType scaleType = this.f56767x;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f56755l.postTranslate((I - f11) / 2.0f, (H - f13) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f12, f14);
                this.f56755l.postScale(max, max);
                this.f56755l.postTranslate((I - (f11 * max)) / 2.0f, (H - (f13 * max)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f12, f14));
                this.f56755l.postScale(min, min);
                this.f56755l.postTranslate((I - (f11 * min)) / 2.0f, (H - (f13 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f11, f13);
                RectF rectF2 = new RectF(0.0f, 0.0f, I, H);
                if (((int) this.f56765v) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f13, f11);
                }
                int i11 = d.f56772a[this.f56767x.ordinal()];
                if (i11 == 1) {
                    this.f56755l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else if (i11 == 2) {
                    this.f56755l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i11 == 3) {
                    this.f56755l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i11 == 4) {
                    this.f56755l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            }
            S();
        }
    }

    private void z() {
        FlingRunnable flingRunnable = this.f56762s;
        if (flingRunnable != null) {
            flingRunnable.cancelFling();
            this.f56762s = null;
        }
    }

    public void C(Matrix matrix) {
        matrix.set(F());
    }

    public RectF D() {
        B();
        return E(F());
    }

    public Matrix G() {
        return this.f56756m;
    }

    public float J() {
        return this.f56748e;
    }

    public float K() {
        return this.f56747d;
    }

    public float L() {
        return this.f56746c;
    }

    public float M() {
        return (float) Math.sqrt((double) (((float) Math.pow((double) P(this.f56757n, 0), 2.0d)) + ((float) Math.pow((double) P(this.f56757n, 3), 2.0d))));
    }

    public ImageView.ScaleType N() {
        return this.f56767x;
    }

    public void O(Matrix matrix) {
        matrix.set(this.f56757n);
    }

    public boolean R() {
        return this.f56766w;
    }

    public void T(boolean z10) {
        this.f56749f = z10;
    }

    public boolean U(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f56751h.getDrawable() == null) {
            return false;
        } else {
            this.f56757n.set(matrix);
            A();
            return true;
        }
    }

    public void W(float f11) {
        o.a(this.f56746c, this.f56747d, f11);
        this.f56748e = f11;
    }

    public void X(float f11) {
        o.a(this.f56746c, f11, this.f56748e);
        this.f56747d = f11;
    }

    public void Y(float f11) {
        o.a(f11, this.f56747d, this.f56748e);
        this.f56746c = f11;
    }

    public void Z(View.OnClickListener onClickListener) {
        this.f56760q = onClickListener;
    }

    public void a0(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f56752i.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void b0(View.OnLongClickListener onLongClickListener) {
        this.f56761r = onLongClickListener;
    }

    public void j0(float f11) {
        this.f56757n.postRotate(f11 % 360.0f);
        A();
    }

    public void k0(float f11) {
        this.f56757n.setRotate(f11 % 360.0f);
        A();
    }

    public void l0(float f11) {
        n0(f11, false);
    }

    public void m0(float f11, float f12, float f13, boolean z10) {
        if (f11 < this.f56746c || f11 > this.f56748e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        } else if (z10) {
            this.f56751h.post(new AnimatedZoomRunnable(M(), f11, f12, f13));
        } else {
            this.f56757n.setScale(f11, f11, f12, f13);
            A();
        }
    }

    public void n0(float f11, boolean z10) {
        m0(f11, ((float) this.f56751h.getRight()) / 2.0f, ((float) this.f56751h.getBottom()) / 2.0f, z10);
    }

    public void o0(float f11, float f12, float f13) {
        o.a(f11, f12, f13);
        this.f56746c = f11;
        this.f56747d = f12;
        this.f56748e = f13;
    }

    public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (i11 != i15 || i12 != i16 || i13 != i17 || i14 != i18) {
            u0(this.f56751h.getDrawable());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.f56766w
            r1 = 0
            if (r0 == 0) goto L_0x00c6
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = com.transsion.photoview.o.d(r0)
            if (r0 == 0) goto L_0x00c6
            int r0 = r12.getAction()
            r2 = 1
            if (r0 == 0) goto L_0x0076
            if (r0 == r2) goto L_0x001c
            r3 = 3
            if (r0 == r3) goto L_0x001c
            goto L_0x0082
        L_0x001c:
            float r0 = r10.M()
            float r3 = r10.f56746c
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0045
            android.graphics.RectF r0 = r10.D()
            if (r0 == 0) goto L_0x006f
            com.transsion.photoview.PhotoViewAttachment$AnimatedZoomRunnable r9 = new com.transsion.photoview.PhotoViewAttachment$AnimatedZoomRunnable
            float r5 = r10.M()
            float r6 = r10.f56746c
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            goto L_0x006d
        L_0x0045:
            float r0 = r10.M()
            float r3 = r10.f56748e
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x006f
            android.graphics.RectF r0 = r10.D()
            if (r0 == 0) goto L_0x006f
            com.transsion.photoview.PhotoViewAttachment$AnimatedZoomRunnable r9 = new com.transsion.photoview.PhotoViewAttachment$AnimatedZoomRunnable
            float r5 = r10.M()
            float r6 = r10.f56748e
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
        L_0x006d:
            r11 = r2
            goto L_0x0070
        L_0x006f:
            r11 = r1
        L_0x0070:
            com.transsion.photoview.n r0 = r10.f56754k
            r0.d()
            goto L_0x0083
        L_0x0076:
            android.view.ViewParent r11 = r11.getParent()
            if (r11 == 0) goto L_0x007f
            r11.requestDisallowInterceptTouchEvent(r2)
        L_0x007f:
            r10.z()
        L_0x0082:
            r11 = r1
        L_0x0083:
            com.transsion.photoview.b r0 = r10.f56753j
            if (r0 == 0) goto L_0x00ba
            boolean r11 = r0.g()
            com.transsion.photoview.b r0 = r10.f56753j
            boolean r0 = r0.f()
            com.transsion.photoview.b r3 = r10.f56753j
            boolean r3 = r3.h(r12)
            if (r11 != 0) goto L_0x00a3
            com.transsion.photoview.b r11 = r10.f56753j
            boolean r11 = r11.g()
            if (r11 != 0) goto L_0x00a3
            r11 = r2
            goto L_0x00a4
        L_0x00a3:
            r11 = r1
        L_0x00a4:
            if (r0 != 0) goto L_0x00b0
            com.transsion.photoview.b r0 = r10.f56753j
            boolean r0 = r0.f()
            if (r0 != 0) goto L_0x00b0
            r0 = r2
            goto L_0x00b1
        L_0x00b0:
            r0 = r1
        L_0x00b1:
            if (r11 == 0) goto L_0x00b6
            if (r0 == 0) goto L_0x00b6
            r1 = r2
        L_0x00b6:
            r10.f56750g = r1
            r1 = r3
            goto L_0x00bb
        L_0x00ba:
            r1 = r11
        L_0x00bb:
            android.view.GestureDetector r11 = r10.f56752i
            if (r11 == 0) goto L_0x00c6
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto L_0x00c6
            r1 = r2
        L_0x00c6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.photoview.PhotoViewAttachment.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void p0(ImageView.ScaleType scaleType) {
        if (o.e(scaleType) && scaleType != this.f56767x) {
            this.f56767x = scaleType;
            t0();
        }
    }

    public void q0(i iVar) {
        n nVar = this.f56754k;
        if (nVar != null) {
            nVar.k(iVar);
        }
    }

    public void r0(int i11) {
        this.f56745b = i11;
    }

    public void s0(boolean z10) {
        this.f56766w = z10;
        t0();
    }

    public void t0() {
        if (this.f56766w) {
            u0(this.f56751h.getDrawable());
        } else {
            S();
        }
    }

    public void c0(d dVar) {
    }

    public void d0(e eVar) {
    }

    public void e0(f fVar) {
    }

    public void f0(g gVar) {
    }

    public void g0(h hVar) {
    }

    public void h0(j jVar) {
    }

    public void i0(k kVar) {
    }
}
