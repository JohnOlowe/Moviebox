/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.transsion.photoview.PhotoViewAttachment$AnimatedZoomRunnable;
import com.transsion.photoview.PhotoViewAttachment$FlingRunnable;
import com.transsion.photoview.PhotoViewAttachment$b;
import com.transsion.photoview.PhotoViewAttachment$c;
import com.transsion.photoview.PhotoViewAttachment$d;
import com.transsion.photoview.b;
import com.transsion.photoview.c;
import com.transsion.photoview.d;
import com.transsion.photoview.e;
import com.transsion.photoview.f;
import com.transsion.photoview.g;
import com.transsion.photoview.h;
import com.transsion.photoview.i;
import com.transsion.photoview.j;
import com.transsion.photoview.k;
import com.transsion.photoview.n;
import com.transsion.photoview.o;

public class PhotoViewAttachment
implements View.OnTouchListener,
View.OnLayoutChangeListener {
    private Interpolator a;
    private int b;
    private float c;
    private float d;
    private float e;
    private boolean f;
    private boolean g;
    private final ImageView h;
    private GestureDetector i;
    private b j;
    private n k;
    private final Matrix l;
    private final Matrix m;
    private final Matrix n;
    private final RectF o;
    private final float[] p;
    private View.OnClickListener q;
    private View.OnLongClickListener r;
    private PhotoViewAttachment$FlingRunnable s;
    private int t;
    private int u;
    private float v;
    private boolean w;
    private ImageView.ScaleType x;
    private final c y;

    public PhotoViewAttachment(ImageView imageView) {
        int n8;
        boolean bl;
        Object object = new AccelerateDecelerateInterpolator();
        this.a = object;
        this.b = 200;
        this.c = 1.0f;
        this.d = 1.75f;
        this.e = 3.0f;
        this.f = bl = true;
        this.g = false;
        Object object2 = new Matrix();
        this.l = object2;
        object2 = new Matrix();
        this.m = object2;
        object2 = new Matrix();
        this.n = object2;
        this.o = object2 = new RectF();
        object2 = new float[9];
        this.p = (float[])object2;
        this.t = n8 = 2;
        this.u = n8;
        this.w = bl;
        object = ImageView.ScaleType.FIT_CENTER;
        this.x = object;
        super(this);
        this.y = object;
        this.h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        n8 = imageView.isInEditMode() ? 1 : 0;
        if (n8 != 0) {
            return;
        }
        this.v = 0.0f;
        Context context = imageView.getContext();
        this.j = object2 = new b(context, (c)object);
        this.Q(imageView);
        super(imageView);
        this.k = object;
    }

    private void A() {
        boolean bl = this.B();
        if (bl) {
            Matrix matrix = this.F();
            this.V(matrix);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean B() {
        Object object = this.F();
        object = this.E((Matrix)object);
        int n8 = 0;
        int[] nArray = null;
        if (object == null) {
            return false;
        }
        float f9 = ((RectF)object).height();
        float f10 = ((RectF)object).width();
        ImageView imageView = this.h;
        int n9 = this.H(imageView);
        float f11 = n9;
        float f12 = f9 == f11 ? 0 : (f9 < f11 ? -1 : 1);
        int n10 = -1;
        float f13 = 2.0f;
        int n11 = 3;
        int n12 = 1;
        int n13 = 2;
        float f14 = 0.0f;
        if (f12 <= 0) {
            int[] nArray2 = PhotoViewAttachment$d.a;
            ImageView.ScaleType scaleType = this.x;
            int n14 = scaleType.ordinal();
            f12 = nArray2[n14];
            if (f12 != n13) {
                if (f12 != n11) {
                    f11 = (f11 - f9) / f13;
                    f9 = ((RectF)object).top;
                } else {
                    f11 -= f9;
                    f9 = ((RectF)object).top;
                }
                f11 -= f9;
            } else {
                f9 = ((RectF)object).top;
                f11 = -f9;
            }
            this.u = n13;
        } else {
            f9 = ((RectF)object).top;
            float f15 = f9 - 0.0f;
            f12 = f15 == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1);
            if (f12 > 0) {
                this.u = 0;
                f11 = -f9;
            } else {
                f9 = ((RectF)object).bottom;
                float f16 = f9 - f11;
                f12 = f16 == 0.0f ? 0 : (f16 < 0.0f ? -1 : 1);
                if (f12 < 0) {
                    this.u = n12;
                    f11 -= f9;
                } else {
                    this.u = n10;
                    n9 = 0;
                    imageView = null;
                    f11 = 0.0f;
                }
            }
        }
        ImageView imageView2 = this.h;
        int n15 = this.I(imageView2);
        f9 = n15;
        f12 = f10 == f9 ? 0 : (f10 < f9 ? -1 : 1);
        if (f12 <= 0) {
            nArray = PhotoViewAttachment$d.a;
            ImageView.ScaleType scaleType = this.x;
            f12 = scaleType.ordinal();
            n8 = nArray[f12];
            if (n8 != n13) {
                float f17;
                if (n8 != n11) {
                    f9 = (f9 - f10) / f13;
                    f17 = ((RectF)object).left;
                } else {
                    f9 -= f10;
                    f17 = ((RectF)object).left;
                }
                f14 = f9 -= f17;
            } else {
                float f18;
                f14 = f18 = -((RectF)object).left;
            }
            this.t = n13;
        } else {
            f10 = ((RectF)object).left;
            float f19 = f10 - 0.0f;
            f12 = f19 == 0.0f ? 0 : (f19 > 0.0f ? 1 : -1);
            if (f12 > 0) {
                this.t = 0;
                f14 = -f10;
            } else {
                float f20 = ((RectF)object).right;
                float f21 = f20 - f9;
                n8 = f21 == 0.0f ? 0 : (f21 < 0.0f ? -1 : 1);
                if (n8 < 0) {
                    f14 = f9 - f20;
                    this.t = n12;
                } else {
                    this.t = n10;
                }
            }
        }
        this.n.postTranslate(f14, f11);
        return n12 != 0;
    }

    private RectF E(Matrix matrix) {
        Object object = this.h.getDrawable();
        if (object != null) {
            RectF rectF = this.o;
            float f9 = ((Drawable)object).getIntrinsicWidth();
            float f10 = ((Drawable)object).getIntrinsicHeight();
            rectF.set(0.0f, 0.0f, f9, f10);
            object = this.o;
            matrix.mapRect((RectF)object);
            return this.o;
        }
        return null;
    }

    private Matrix F() {
        Matrix matrix = this.m;
        Matrix matrix2 = this.l;
        matrix.set(matrix2);
        matrix = this.m;
        matrix2 = this.n;
        matrix.postConcat(matrix2);
        return this.m;
    }

    private int H(ImageView imageView) {
        int n8 = imageView.getHeight();
        int n9 = imageView.getPaddingTop();
        int n10 = imageView.getPaddingBottom();
        return (n8 -= n9) - n10;
    }

    private int I(ImageView imageView) {
        int n8 = imageView.getWidth();
        int n9 = imageView.getPaddingStart();
        int n10 = imageView.getPaddingEnd();
        return (n8 -= n9) - n10;
    }

    private float P(Matrix matrix, int n8) {
        float[] fArray = this.p;
        matrix.getValues(fArray);
        return this.p[n8];
    }

    private void Q(ImageView object) {
        GestureDetector gestureDetector;
        object = ((View)object).getContext();
        PhotoViewAttachment$b photoViewAttachment$b = new PhotoViewAttachment$b(this);
        this.i = gestureDetector = new GestureDetector((Context)object, photoViewAttachment$b);
        object = new PhotoViewAttachment$c(this);
        gestureDetector.setOnDoubleTapListener((GestureDetector.OnDoubleTapListener)object);
    }

    private void S() {
        this.n.reset();
        float f9 = this.v;
        this.j0(f9);
        Matrix matrix = this.F();
        this.V(matrix);
        this.B();
    }

    private void V(Matrix matrix) {
        this.h.setImageMatrix(matrix);
    }

    static /* bridge */ /* synthetic */ boolean a(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.f;
    }

    static /* bridge */ /* synthetic */ boolean b(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.g;
    }

    static /* bridge */ /* synthetic */ PhotoViewAttachment$FlingRunnable c(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.s;
    }

    static /* bridge */ /* synthetic */ int d(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.t;
    }

    static /* bridge */ /* synthetic */ ImageView e(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.h;
    }

    static /* bridge */ /* synthetic */ Interpolator f(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.a;
    }

    static /* bridge */ /* synthetic */ View.OnLongClickListener g(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.r;
    }

    static /* bridge */ /* synthetic */ float h(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.e;
    }

    static /* bridge */ /* synthetic */ View.OnClickListener i(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.q;
    }

    static /* bridge */ /* synthetic */ j j(PhotoViewAttachment photoViewAttachment) {
        photoViewAttachment.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ e k(PhotoViewAttachment photoViewAttachment) {
        photoViewAttachment.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ f l(PhotoViewAttachment photoViewAttachment) {
        photoViewAttachment.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ g m(PhotoViewAttachment photoViewAttachment) {
        photoViewAttachment.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ b n(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.j;
    }

    static /* bridge */ /* synthetic */ h o(PhotoViewAttachment photoViewAttachment) {
        photoViewAttachment.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ Matrix p(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.n;
    }

    static /* bridge */ /* synthetic */ int q(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.u;
    }

    static /* bridge */ /* synthetic */ k r(PhotoViewAttachment photoViewAttachment) {
        photoViewAttachment.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ int s(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.b;
    }

    static /* bridge */ /* synthetic */ c t(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.y;
    }

    static /* bridge */ /* synthetic */ n u(PhotoViewAttachment photoViewAttachment) {
        return photoViewAttachment.k;
    }

    private void u0(Drawable object) {
        if (object == null) {
            return;
        }
        Object object2 = this.h;
        int n8 = this.I((ImageView)object2);
        float f9 = n8;
        ImageView imageView = this.h;
        int n9 = this.H(imageView);
        float f10 = n9;
        int n10 = ((Drawable)object).getIntrinsicWidth();
        Object object3 = ((Drawable)object).getIntrinsicHeight();
        Object object4 = this.l;
        ((Matrix)object4).reset();
        float f11 = n10;
        float f12 = f9 / f11;
        float f13 = object3;
        float f14 = f10 / f13;
        Object object5 = this.x;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        float f15 = 2.0f;
        if (object5 == scaleType) {
            object4 = this.l;
            f9 = (f9 - f11) / f15;
            f10 = (f10 - f13) / f15;
            ((Matrix)object4).postTranslate(f9, f10);
        } else {
            scaleType = ImageView.ScaleType.CENTER_CROP;
            if (object5 == scaleType) {
                f12 = Math.max(f12, f14);
                this.l.postScale(f12, f12);
                Matrix matrix = this.l;
                f9 = (f9 - (f11 *= f12)) / f15;
                f10 = (f10 - (f13 *= f12)) / f15;
                matrix.postTranslate(f9, f10);
            } else {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
                if (object5 == scaleType) {
                    float f16 = 1.0f;
                    f12 = Math.min(f12, f14);
                    f12 = Math.min(f16, f12);
                    this.l.postScale(f12, f12);
                    Matrix matrix = this.l;
                    f9 = (f9 - (f11 *= f12)) / f15;
                    f10 = (f10 - (f13 *= f12)) / f15;
                    matrix.postTranslate(f9, f10);
                } else {
                    f14 = 0.0f;
                    Object var18_20 = null;
                    object4 = new RectF(0.0f, 0.0f, f11, f13);
                    object5 = new RectF(0.0f, 0.0f, f9, f10);
                    f9 = this.v;
                    n8 = (int)f9 % 180;
                    if (n8 != 0) {
                        object4 = new RectF(0.0f, 0.0f, f13, f11);
                    }
                    object = PhotoViewAttachment$d.a;
                    object2 = this.x;
                    n8 = ((Enum)object2).ordinal();
                    object3 = object[n8];
                    n8 = 1;
                    f9 = Float.MIN_VALUE;
                    if (object3 != n8) {
                        n8 = 2;
                        f9 = 2.8E-45f;
                        if (object3 != n8) {
                            n8 = 3;
                            f9 = 4.2E-45f;
                            if (object3 != n8) {
                                n8 = 4;
                                f9 = 5.6E-45f;
                                if (object3 == n8) {
                                    object = this.l;
                                    object2 = Matrix.ScaleToFit.FILL;
                                    ((Matrix)object).setRectToRect((RectF)object4, (RectF)object5, (Matrix.ScaleToFit)((Object)object2));
                                }
                            } else {
                                object = this.l;
                                object2 = Matrix.ScaleToFit.END;
                                ((Matrix)object).setRectToRect((RectF)object4, (RectF)object5, (Matrix.ScaleToFit)((Object)object2));
                            }
                        } else {
                            object = this.l;
                            object2 = Matrix.ScaleToFit.START;
                            ((Matrix)object).setRectToRect((RectF)object4, (RectF)object5, (Matrix.ScaleToFit)((Object)object2));
                        }
                    } else {
                        object = this.l;
                        object2 = Matrix.ScaleToFit.CENTER;
                        ((Matrix)object).setRectToRect((RectF)object4, (RectF)object5, (Matrix.ScaleToFit)((Object)object2));
                    }
                }
            }
        }
        this.S();
    }

    static /* bridge */ /* synthetic */ void v(PhotoViewAttachment photoViewAttachment, PhotoViewAttachment$FlingRunnable photoViewAttachment$FlingRunnable) {
        photoViewAttachment.s = photoViewAttachment$FlingRunnable;
    }

    static /* bridge */ /* synthetic */ void w(PhotoViewAttachment photoViewAttachment) {
        photoViewAttachment.A();
    }

    static /* bridge */ /* synthetic */ int x(PhotoViewAttachment photoViewAttachment, ImageView imageView) {
        return photoViewAttachment.H(imageView);
    }

    static /* bridge */ /* synthetic */ int y(PhotoViewAttachment photoViewAttachment, ImageView imageView) {
        return photoViewAttachment.I(imageView);
    }

    private void z() {
        PhotoViewAttachment$FlingRunnable photoViewAttachment$FlingRunnable = this.s;
        if (photoViewAttachment$FlingRunnable != null) {
            photoViewAttachment$FlingRunnable.cancelFling();
            photoViewAttachment$FlingRunnable = null;
            this.s = null;
        }
    }

    public void C(Matrix matrix) {
        Matrix matrix2 = this.F();
        matrix.set(matrix2);
    }

    public RectF D() {
        this.B();
        Matrix matrix = this.F();
        return this.E(matrix);
    }

    public Matrix G() {
        return this.m;
    }

    public float J() {
        return this.e;
    }

    public float K() {
        return this.d;
    }

    public float L() {
        return this.c;
    }

    public float M() {
        Matrix matrix = this.n;
        double d9 = this.P(matrix, 0);
        double d10 = 2.0;
        float f9 = (float)Math.pow(d9, d10);
        Matrix matrix2 = this.n;
        float f10 = (float)Math.pow(this.P(matrix2, 3), d10);
        return (float)Math.sqrt(f9 + f10);
    }

    public ImageView.ScaleType N() {
        return this.x;
    }

    public void O(Matrix matrix) {
        Matrix matrix2 = this.n;
        matrix.set(matrix2);
    }

    public boolean R() {
        return this.w;
    }

    public void T(boolean bl) {
        this.f = bl;
    }

    public boolean U(Matrix object) {
        if (object != null) {
            Drawable drawable2 = this.h.getDrawable();
            if (drawable2 == null) {
                return false;
            }
            this.n.set((Matrix)object);
            this.A();
            return true;
        }
        object = new IllegalArgumentException("Matrix cannot be null");
        throw object;
    }

    public void W(float f9) {
        float f10 = this.c;
        float f11 = this.d;
        com.transsion.photoview.o.a(f10, f11, f9);
        this.e = f9;
    }

    public void X(float f9) {
        float f10 = this.c;
        float f11 = this.e;
        com.transsion.photoview.o.a(f10, f9, f11);
        this.d = f9;
    }

    public void Y(float f9) {
        float f10 = this.d;
        float f11 = this.e;
        com.transsion.photoview.o.a(f9, f10, f11);
        this.c = f9;
    }

    public void Z(View.OnClickListener onClickListener) {
        this.q = onClickListener;
    }

    public void a0(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.i.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void b0(View.OnLongClickListener onLongClickListener) {
        this.r = onLongClickListener;
    }

    public void c0(d d9) {
    }

    public void d0(e e9) {
    }

    public void e0(f f9) {
    }

    public void f0(g g9) {
    }

    public void g0(h h9) {
    }

    public void h0(j j8) {
    }

    public void i0(k k8) {
    }

    public void j0(float f9) {
        Matrix matrix = this.n;
        matrix.postRotate(f9 %= 360.0f);
        this.A();
    }

    public void k0(float f9) {
        Matrix matrix = this.n;
        matrix.setRotate(f9 %= 360.0f);
        this.A();
    }

    public void l0(float f9) {
        this.n0(f9, false);
    }

    public void m0(float f9, float f10, float f11, boolean bl) {
        float f12;
        float f13 = this.c;
        float f14 = f9 - f13;
        float f15 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
        if (f15 >= 0 && (f15 = (f12 = f9 - (f13 = this.e)) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1)) <= 0) {
            if (bl) {
                ImageView imageView = this.h;
                float f16 = this.M();
                PhotoViewAttachment$AnimatedZoomRunnable photoViewAttachment$AnimatedZoomRunnable = new PhotoViewAttachment$AnimatedZoomRunnable(this, f16, f9, f10, f11);
                imageView.post(photoViewAttachment$AnimatedZoomRunnable);
            } else {
                Matrix matrix = this.n;
                matrix.setScale(f9, f9, f10, f11);
                this.A();
            }
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        throw illegalArgumentException;
    }

    public void n0(float f9, boolean bl) {
        float f10 = this.h.getRight();
        float f11 = 2.0f;
        float f12 = (float)this.h.getBottom() / f11;
        this.m0(f9, f10 /= f11, f12, bl);
    }

    public void o0(float f9, float f10, float f11) {
        com.transsion.photoview.o.a(f9, f10, f11);
        this.c = f9;
        this.d = f10;
        this.e = f11;
    }

    public void onLayoutChange(View object, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15) {
        if (n8 != n12 || n9 != n13 || n10 != n14 || n11 != n15) {
            object = this.h.getDrawable();
            this.u0((Drawable)object);
        }
    }

    /*
     * Unable to fully structure code
     */
    public boolean onTouch(View var1_1, MotionEvent var2_2) {
        block11: {
            block16: {
                block14: {
                    block12: {
                        block15: {
                            block13: {
                                var3_3 = this.w;
                                var4_4 = 0;
                                if (var3_3 == 0) break block11;
                                var5_5 = var1_1;
                                var5_5 = (ImageView)var1_1;
                                var3_3 = com.transsion.photoview.o.d((ImageView)var5_5);
                                if (var3_3 == 0) break block11;
                                var3_3 = var2_2.getAction();
                                var6_6 = 1;
                                var7_7 = 1.4E-45f;
                                if (var3_3 == 0) break block12;
                                if (var3_3 == var6_6) break block13;
                                var8_8 = 3;
                                var9_9 = 4.2E-45f;
                                if (var3_3 != var8_8) break block14;
                            }
                            if ((var3_3 = (int)((cfr_temp_0 = (var10_10 = this.M()) - (var9_9 = this.c)) == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1))) >= 0) break block15;
                            var5_5 = this.D();
                            if (var5_5 == null) ** GOTO lbl-1000
                            var12_13 = this.M();
                            var13_15 = this.c;
                            var14_17 = var5_5.centerX();
                            var15_19 = var5_5.centerY();
                            var16_21 = var11_11;
                            var11_11 = new PhotoViewAttachment$AnimatedZoomRunnable(this, var12_13, var13_15, var14_17, var15_19);
                            var1_1.post(var11_11);
                            ** GOTO lbl42
                        }
                        var10_10 = this.M();
                        cfr_temp_1 = var10_10 - (var9_9 = this.e);
                        var3_3 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                        if (var3_3 > 0 && (var5_5 = this.D()) != null) {
                            var12_14 = this.M();
                            var13_16 = this.e;
                            var14_18 = var5_5.centerX();
                            var15_20 = var5_5.centerY();
                            var16_21 = var11_12;
                            var11_12 = new PhotoViewAttachment$AnimatedZoomRunnable(this, var12_14, var13_16, var14_18, var15_20);
                            var1_1.post(var11_12);
lbl42:
                            // 2 sources

                            var17_22 = var6_6;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var17_22 = 0;
                            var1_1 = null;
                        }
                        var5_5 = this.k;
                        var5_5.d();
                        break block16;
                    }
                    if ((var1_1 = var1_1.getParent()) != null) {
                        var1_1.requestDisallowInterceptTouchEvent((boolean)var6_6);
                    }
                    this.z();
                }
                var17_22 = 0;
                var1_1 = null;
            }
            var5_5 = this.j;
            if (var5_5 != null) {
                var17_22 = var5_5.g();
                var5_5 = this.j;
                var3_3 = (int)var5_5.f();
                var16_21 = this.j;
                var8_8 = (int)var16_21.h(var2_2);
                if (var17_22 == 0 && (var17_22 = (int)(var1_1 = this.j).g()) == 0) {
                    var17_22 = var6_6;
                } else {
                    var17_22 = 0;
                    var1_1 = null;
                }
                if (var3_3 == 0 && (var3_3 = (int)(var5_5 = this.j).f()) == 0) {
                    var3_3 = var6_6;
                    var10_10 = var7_7;
                } else {
                    var3_3 = 0;
                    var5_5 = null;
                    var10_10 = 0.0f;
                }
                if (var17_22 != 0 && var3_3 != 0) {
                    var4_4 = var6_6;
                }
                this.g = var4_4;
                var4_4 = var8_8;
            } else {
                var4_4 = var17_22;
            }
            var1_1 = this.i;
            if (var1_1 != null && (var17_22 = var1_1.onTouchEvent(var2_2)) != 0) {
                var4_4 = var6_6;
            }
        }
        return (boolean)var4_4;
    }

    public void p0(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2;
        boolean bl = com.transsion.photoview.o.e(scaleType);
        if (bl && scaleType != (scaleType2 = this.x)) {
            this.x = scaleType;
            this.t0();
        }
    }

    public void q0(i i8) {
        n n8 = this.k;
        if (n8 != null) {
            n8.k(i8);
        }
    }

    public void r0(int n8) {
        this.b = n8;
    }

    public void s0(boolean bl) {
        this.w = bl;
        this.t0();
    }

    public void t0() {
        boolean bl = this.w;
        if (bl) {
            Drawable drawable2 = this.h.getDrawable();
            this.u0(drawable2);
        } else {
            this.S();
        }
    }
}

