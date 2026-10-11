package com.transsion.shorttv.base.widget.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.transsion.shorttv.R$styleable;

/* compiled from: source */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final float[] f65141a = new float[4];

    /* renamed from: b  reason: collision with root package name */
    final int[] f65142b = new int[4];

    /* renamed from: c  reason: collision with root package name */
    final RectF f65143c = new RectF();

    /* renamed from: d  reason: collision with root package name */
    int f65144d = 0;

    /* renamed from: e  reason: collision with root package name */
    int f65145e = -1;

    /* renamed from: f  reason: collision with root package name */
    int f65146f = 1291845631;

    /* renamed from: g  reason: collision with root package name */
    int f65147g = 0;

    /* renamed from: h  reason: collision with root package name */
    int f65148h = 0;

    /* renamed from: i  reason: collision with root package name */
    int f65149i = 0;

    /* renamed from: j  reason: collision with root package name */
    float f65150j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    float f65151k = 1.0f;

    /* renamed from: l  reason: collision with root package name */
    float f65152l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    float f65153m = 0.5f;

    /* renamed from: n  reason: collision with root package name */
    float f65154n = 20.0f;

    /* renamed from: o  reason: collision with root package name */
    boolean f65155o = true;

    /* renamed from: p  reason: collision with root package name */
    boolean f65156p = true;

    /* renamed from: q  reason: collision with root package name */
    boolean f65157q = true;

    /* renamed from: r  reason: collision with root package name */
    int f65158r = -1;

    /* renamed from: s  reason: collision with root package name */
    int f65159s = 1;

    /* renamed from: t  reason: collision with root package name */
    long f65160t = 1000;

    /* renamed from: u  reason: collision with root package name */
    long f65161u;

    /* compiled from: source */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final a f65162a = new a();

        private static float b(float f11, float f12, float f13) {
            return Math.min(f12, Math.max(f11, f13));
        }

        public a a() {
            this.f65162a.b();
            this.f65162a.c();
            return this.f65162a;
        }

        /* access modifiers changed from: package-private */
        public b c(TypedArray typedArray) {
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_clip_to_children)) {
                g(typedArray.getBoolean(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_clip_to_children, this.f65162a.f65155o));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_auto_start)) {
                e(typedArray.getBoolean(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_auto_start, this.f65162a.f65156p));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_alpha)) {
                f(typedArray.getFloat(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_alpha, 0.3f));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_alpha)) {
                n(typedArray.getFloat(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_alpha, 1.0f));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_duration)) {
                j((long) typedArray.getInt(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_duration, (int) this.f65162a.f65160t));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_count)) {
                p(typedArray.getInt(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_count, this.f65162a.f65158r));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_delay)) {
                q((long) typedArray.getInt(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_delay, (int) this.f65162a.f65161u));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_mode)) {
                r(typedArray.getInt(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_mode, this.f65162a.f65159s));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_direction)) {
                int i11 = typedArray.getInt(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_direction, this.f65162a.f65144d);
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
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_shape)) {
                if (typedArray.getInt(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_shape, this.f65162a.f65147g) != 1) {
                    s(0);
                } else {
                    s(1);
                }
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_dropoff)) {
                i(typedArray.getFloat(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_dropoff, this.f65162a.f65153m));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_width)) {
                l(typedArray.getDimensionPixelSize(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_width, this.f65162a.f65148h));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_height)) {
                k(typedArray.getDimensionPixelSize(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_height, this.f65162a.f65149i));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_intensity)) {
                o(typedArray.getFloat(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_intensity, this.f65162a.f65152l));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_width_ratio)) {
                u(typedArray.getFloat(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_width_ratio, this.f65162a.f65150j));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_height_ratio)) {
                m(typedArray.getFloat(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_height_ratio, this.f65162a.f65151k));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_tilt)) {
                t(typedArray.getFloat(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_tilt, this.f65162a.f65154n));
            }
            return d();
        }

        /* access modifiers changed from: protected */
        public abstract b d();

        public b e(boolean z10) {
            this.f65162a.f65156p = z10;
            return d();
        }

        public b f(float f11) {
            a aVar = this.f65162a;
            aVar.f65146f = (((int) (b(0.0f, 1.0f, f11) * 255.0f)) << 24) | (aVar.f65146f & 16777215);
            return d();
        }

        public b g(boolean z10) {
            this.f65162a.f65155o = z10;
            return d();
        }

        public b h(int i11) {
            this.f65162a.f65144d = i11;
            return d();
        }

        public b i(float f11) {
            if (f11 >= 0.0f) {
                this.f65162a.f65153m = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f11);
        }

        public b j(long j11) {
            if (j11 >= 0) {
                this.f65162a.f65160t = j11;
                return d();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j11);
        }

        public b k(int i11) {
            if (i11 >= 0) {
                this.f65162a.f65149i = i11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height: " + i11);
        }

        public b l(int i11) {
            if (i11 >= 0) {
                this.f65162a.f65148h = i11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width: " + i11);
        }

        public b m(float f11) {
            if (f11 >= 0.0f) {
                this.f65162a.f65151k = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f11);
        }

        public b n(float f11) {
            a aVar = this.f65162a;
            aVar.f65145e = (((int) (b(0.0f, 1.0f, f11) * 255.0f)) << 24) | (aVar.f65145e & 16777215);
            return d();
        }

        public b o(float f11) {
            if (f11 >= 0.0f) {
                this.f65162a.f65152l = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f11);
        }

        public b p(int i11) {
            this.f65162a.f65158r = i11;
            return d();
        }

        public b q(long j11) {
            if (j11 >= 0) {
                this.f65162a.f65161u = j11;
                return d();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j11);
        }

        public b r(int i11) {
            this.f65162a.f65159s = i11;
            return d();
        }

        public b s(int i11) {
            this.f65162a.f65147g = i11;
            return d();
        }

        public b t(float f11) {
            this.f65162a.f65154n = f11;
            return d();
        }

        public b u(float f11) {
            if (f11 >= 0.0f) {
                this.f65162a.f65150j = f11;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f11);
        }
    }

    a() {
    }

    /* access modifiers changed from: package-private */
    public int a(int i11) {
        int i12 = this.f65149i;
        if (i12 > 0) {
            return i12;
        }
        return Math.round(this.f65151k * ((float) i11));
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (this.f65147g != 1) {
            int[] iArr = this.f65142b;
            int i11 = this.f65146f;
            iArr[0] = i11;
            int i12 = this.f65145e;
            iArr[1] = i12;
            iArr[2] = i12;
            iArr[3] = i11;
            return;
        }
        int[] iArr2 = this.f65142b;
        int i13 = this.f65145e;
        iArr2[0] = i13;
        iArr2[1] = i13;
        int i14 = this.f65146f;
        iArr2[2] = i14;
        iArr2[3] = i14;
    }

    /* access modifiers changed from: package-private */
    public void c() {
        if (this.f65147g != 1) {
            this.f65141a[0] = Math.max(((1.0f - this.f65152l) - this.f65153m) / 2.0f, 0.0f);
            this.f65141a[1] = Math.max(((1.0f - this.f65152l) - 0.001f) / 2.0f, 0.0f);
            this.f65141a[2] = Math.min(((this.f65152l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.f65141a[3] = Math.min(((this.f65152l + 1.0f) + this.f65153m) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.f65141a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.f65152l, 1.0f);
        this.f65141a[2] = Math.min(this.f65152l + this.f65153m, 1.0f);
        this.f65141a[3] = 1.0f;
    }

    /* access modifiers changed from: package-private */
    public int d(int i11) {
        int i12 = this.f65148h;
        if (i12 > 0) {
            return i12;
        }
        return Math.round(this.f65150j * ((float) i11));
    }

    /* renamed from: com.transsion.shorttv.base.widget.shimmer.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static class C0745a extends b {
        public C0745a() {
            this.f65162a.f65157q = true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: v */
        public C0745a d() {
            return this;
        }
    }

    /* compiled from: source */
    public static class c extends b {
        public c() {
            this.f65162a.f65157q = false;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: v */
        public c c(TypedArray typedArray) {
            super.c(typedArray);
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_color)) {
                x(typedArray.getColor(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_color, this.f65162a.f65146f));
            }
            if (typedArray.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_color)) {
                y(typedArray.getColor(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_color, this.f65162a.f65145e));
            }
            return d();
        }

        public c x(int i11) {
            a aVar = this.f65162a;
            aVar.f65146f = (i11 & 16777215) | (aVar.f65146f & ViewCompat.MEASURED_STATE_MASK);
            return d();
        }

        public c y(int i11) {
            this.f65162a.f65145e = i11;
            return d();
        }

        /* access modifiers changed from: protected */
        /* renamed from: w */
        public c d() {
            return this;
        }
    }
}
