package com.transsion.baseui.widget.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.transsion.baseui.R$styleable;

/* compiled from: source */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final float[] f52883a = new float[4];

    /* renamed from: b  reason: collision with root package name */
    final int[] f52884b = new int[4];

    /* renamed from: c  reason: collision with root package name */
    final RectF f52885c = new RectF();

    /* renamed from: d  reason: collision with root package name */
    int f52886d = 0;

    /* renamed from: e  reason: collision with root package name */
    int f52887e = -1;

    /* renamed from: f  reason: collision with root package name */
    int f52888f = 1291845631;

    /* renamed from: g  reason: collision with root package name */
    int f52889g = 0;

    /* renamed from: h  reason: collision with root package name */
    int f52890h = 0;

    /* renamed from: i  reason: collision with root package name */
    int f52891i = 0;

    /* renamed from: j  reason: collision with root package name */
    float f52892j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    float f52893k = 1.0f;

    /* renamed from: l  reason: collision with root package name */
    float f52894l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    float f52895m = 0.5f;

    /* renamed from: n  reason: collision with root package name */
    float f52896n = 20.0f;

    /* renamed from: o  reason: collision with root package name */
    boolean f52897o = true;

    /* renamed from: p  reason: collision with root package name */
    boolean f52898p = true;

    /* renamed from: q  reason: collision with root package name */
    boolean f52899q = true;

    /* renamed from: r  reason: collision with root package name */
    int f52900r = -1;

    /* renamed from: s  reason: collision with root package name */
    int f52901s = 1;

    /* renamed from: t  reason: collision with root package name */
    long f52902t = 1000;

    /* renamed from: u  reason: collision with root package name */
    long f52903u;

    /* compiled from: source */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final a f52904a = new a();

        private static float b(float f11, float f12, float f13) {
            return Math.min(f12, Math.max(f11, f13));
        }

        public a a() {
            this.f52904a.b();
            this.f52904a.c();
            return this.f52904a;
        }

        /* access modifiers changed from: package-private */
        public b c(TypedArray typedArray) {
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_clip_to_children)) {
                g(typedArray.getBoolean(R$styleable.ShimmerFrameLayout_shimmer_clip_to_children, this.f52904a.f52897o));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_auto_start)) {
                e(typedArray.getBoolean(R$styleable.ShimmerFrameLayout_shimmer_auto_start, this.f52904a.f52898p));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_base_alpha)) {
                f(typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_base_alpha, 0.3f));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_highlight_alpha)) {
                n(typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_highlight_alpha, 1.0f));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_duration)) {
                j((long) typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_duration, (int) this.f52904a.f52902t));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_repeat_count)) {
                p(typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_repeat_count, this.f52904a.f52900r));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_repeat_delay)) {
                q((long) typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_repeat_delay, (int) this.f52904a.f52903u));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_repeat_mode)) {
                r(typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_repeat_mode, this.f52904a.f52901s));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_direction)) {
                int i11 = typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_direction, this.f52904a.f52886d);
                if (i11 == 1) {
                    h(1);
                } else if (i11 == 2) {
                    h(2);
                } else if (i11 != 3) {
                    h(0);
                } else {
                    h(3);
                }
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_shape)) {
                if (typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_shape, this.f52904a.f52889g) != 1) {
                    s(0);
                } else {
                    s(1);
                }
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_dropoff)) {
                i(typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_dropoff, this.f52904a.f52895m));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_fixed_width)) {
                l(typedArray.getDimensionPixelSize(R$styleable.ShimmerFrameLayout_shimmer_fixed_width, this.f52904a.f52890h));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_fixed_height)) {
                k(typedArray.getDimensionPixelSize(R$styleable.ShimmerFrameLayout_shimmer_fixed_height, this.f52904a.f52891i));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_intensity)) {
                o(typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_intensity, this.f52904a.f52894l));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_width_ratio)) {
                u(typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_width_ratio, this.f52904a.f52892j));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_height_ratio)) {
                m(typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_height_ratio, this.f52904a.f52893k));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_tilt)) {
                t(typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_tilt, this.f52904a.f52896n));
            }
            return d();
        }

        /* access modifiers changed from: protected */
        public abstract b d();

        public b e(boolean z10) {
            this.f52904a.f52898p = z10;
            return d();
        }

        public b f(float f11) {
            a aVar = this.f52904a;
            aVar.f52888f = (((int) (b(0.0f, 1.0f, f11) * 255.0f)) << 24) | (aVar.f52888f & 16777215);
            return d();
        }

        public b g(boolean z10) {
            this.f52904a.f52897o = z10;
            return d();
        }

        public b h(int i11) {
            this.f52904a.f52886d = i11;
            return d();
        }

        public b i(float f11) {
            if (f11 >= 0.0f) {
                this.f52904a.f52895m = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f11);
        }

        public b j(long j11) {
            if (j11 >= 0) {
                this.f52904a.f52902t = j11;
                return d();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j11);
        }

        public b k(int i11) {
            if (i11 >= 0) {
                this.f52904a.f52891i = i11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height: " + i11);
        }

        public b l(int i11) {
            if (i11 >= 0) {
                this.f52904a.f52890h = i11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width: " + i11);
        }

        public b m(float f11) {
            if (f11 >= 0.0f) {
                this.f52904a.f52893k = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f11);
        }

        public b n(float f11) {
            a aVar = this.f52904a;
            aVar.f52887e = (((int) (b(0.0f, 1.0f, f11) * 255.0f)) << 24) | (aVar.f52887e & 16777215);
            return d();
        }

        public b o(float f11) {
            if (f11 >= 0.0f) {
                this.f52904a.f52894l = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f11);
        }

        public b p(int i11) {
            this.f52904a.f52900r = i11;
            return d();
        }

        public b q(long j11) {
            if (j11 >= 0) {
                this.f52904a.f52903u = j11;
                return d();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j11);
        }

        public b r(int i11) {
            this.f52904a.f52901s = i11;
            return d();
        }

        public b s(int i11) {
            this.f52904a.f52889g = i11;
            return d();
        }

        public b t(float f11) {
            this.f52904a.f52896n = f11;
            return d();
        }

        public b u(float f11) {
            if (f11 >= 0.0f) {
                this.f52904a.f52892j = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f11);
        }
    }

    a() {
    }

    /* access modifiers changed from: package-private */
    public int a(int i11) {
        int i12 = this.f52891i;
        if (i12 > 0) {
            return i12;
        }
        return Math.round(this.f52893k * ((float) i11));
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (this.f52889g != 1) {
            int[] iArr = this.f52884b;
            int i11 = this.f52888f;
            iArr[0] = i11;
            int i12 = this.f52887e;
            iArr[1] = i12;
            iArr[2] = i12;
            iArr[3] = i11;
            return;
        }
        int[] iArr2 = this.f52884b;
        int i13 = this.f52887e;
        iArr2[0] = i13;
        iArr2[1] = i13;
        int i14 = this.f52888f;
        iArr2[2] = i14;
        iArr2[3] = i14;
    }

    /* access modifiers changed from: package-private */
    public void c() {
        if (this.f52889g != 1) {
            this.f52883a[0] = Math.max(((1.0f - this.f52894l) - this.f52895m) / 2.0f, 0.0f);
            this.f52883a[1] = Math.max(((1.0f - this.f52894l) - 0.001f) / 2.0f, 0.0f);
            this.f52883a[2] = Math.min(((this.f52894l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.f52883a[3] = Math.min(((this.f52894l + 1.0f) + this.f52895m) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.f52883a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.f52894l, 1.0f);
        this.f52883a[2] = Math.min(this.f52894l + this.f52895m, 1.0f);
        this.f52883a[3] = 1.0f;
    }

    /* access modifiers changed from: package-private */
    public int d(int i11) {
        int i12 = this.f52890h;
        if (i12 > 0) {
            return i12;
        }
        return Math.round(this.f52892j * ((float) i11));
    }

    /* renamed from: com.transsion.baseui.widget.shimmer.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static class C0670a extends b {
        public C0670a() {
            this.f52904a.f52899q = true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: v */
        public C0670a d() {
            return this;
        }
    }

    /* compiled from: source */
    public static class c extends b {
        public c() {
            this.f52904a.f52899q = false;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: v */
        public c c(TypedArray typedArray) {
            super.c(typedArray);
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_base_color)) {
                x(typedArray.getColor(R$styleable.ShimmerFrameLayout_shimmer_base_color, this.f52904a.f52888f));
            }
            if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_highlight_color)) {
                y(typedArray.getColor(R$styleable.ShimmerFrameLayout_shimmer_highlight_color, this.f52904a.f52887e));
            }
            return d();
        }

        public c x(int i11) {
            a aVar = this.f52904a;
            aVar.f52888f = (i11 & 16777215) | (aVar.f52888f & ViewCompat.MEASURED_STATE_MASK);
            return d();
        }

        public c y(int i11) {
            this.f52904a.f52887e = i11;
            return d();
        }

        /* access modifiers changed from: protected */
        /* renamed from: w */
        public c d() {
            return this;
        }
    }
}
