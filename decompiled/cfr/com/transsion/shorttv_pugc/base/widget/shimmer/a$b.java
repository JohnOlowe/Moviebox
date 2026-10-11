/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.shimmer;

import android.content.res.TypedArray;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv_pugc.base.widget.shimmer.a;

public abstract class a$b {
    final a a;

    public a$b() {
        a a9;
        this.a = a9 = new a();
    }

    private static float b(float f9, float f10, float f11) {
        f9 = Math.max(f9, f11);
        return Math.min(f10, f9);
    }

    public a a() {
        this.a.b();
        this.a.c();
        return this.a;
    }

    a$b c(TypedArray typedArray) {
        int n8;
        a a9;
        long l8;
        long l9;
        float f9;
        float f10;
        int n9;
        a a10;
        int n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_clip_to_children;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_clip_to_children;
            a10 = this.a;
            n9 = a10.o;
            n10 = typedArray.getBoolean(n10, n9 != 0) ? 1 : 0;
            this.g(n10 != 0);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_auto_start;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_auto_start;
            a10 = this.a;
            n9 = a10.p;
            n10 = typedArray.getBoolean(n10, n9 != 0) ? 1 : 0;
            this.e(n10 != 0);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_alpha;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_alpha;
            n9 = 1050253722;
            f10 = 0.3f;
            f9 = typedArray.getFloat(n10, f10);
            this.f(f9);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_alpha;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_alpha;
            n9 = 1065353216;
            f10 = 1.0f;
            f9 = typedArray.getFloat(n10, f10);
            this.n(f9);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_duration;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_duration;
            a10 = this.a;
            l9 = a10.t;
            n9 = (int)l9;
            n10 = typedArray.getInt(n10, n9);
            l8 = n10;
            this.j(l8);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_count;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_count;
            a10 = this.a;
            n9 = a10.r;
            n10 = typedArray.getInt(n10, n9);
            this.p(n10);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_delay;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_delay;
            a10 = this.a;
            l9 = a10.u;
            n9 = (int)l9;
            n10 = typedArray.getInt(n10, n9);
            l8 = n10;
            this.q(l8);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_mode;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_repeat_mode;
            a10 = this.a;
            n9 = a10.s;
            n10 = typedArray.getInt(n10, n9);
            this.r(n10);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_direction;
        n10 = typedArray.hasValue(n10) ? 1 : 0;
        n9 = 0;
        f10 = 0.0f;
        a10 = null;
        int n11 = 1;
        if (n10 != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_direction;
            a9 = this.a;
            n8 = a9.d;
            if ((n10 = typedArray.getInt(n10, n8)) != n11) {
                n8 = 2;
                if (n10 != n8) {
                    n8 = 3;
                    if (n10 != n8) {
                        this.h(0);
                    } else {
                        this.h(n8);
                    }
                } else {
                    this.h(n8);
                }
            } else {
                this.h(n11);
            }
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_shape;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_shape;
            a9 = this.a;
            n8 = a9.g;
            if ((n10 = typedArray.getInt(n10, n8)) != n11) {
                this.s(0);
            } else {
                this.s(n11);
            }
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_dropoff;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_dropoff;
            a10 = this.a;
            f10 = a10.m;
            f9 = typedArray.getFloat(n10, f10);
            this.i(f9);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_width;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_width;
            a10 = this.a;
            n9 = a10.h;
            n10 = typedArray.getDimensionPixelSize(n10, n9);
            this.l(n10);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_height;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_fixed_height;
            a10 = this.a;
            n9 = a10.i;
            n10 = typedArray.getDimensionPixelSize(n10, n9);
            this.k(n10);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_intensity;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_intensity;
            a10 = this.a;
            f10 = a10.l;
            f9 = typedArray.getFloat(n10, f10);
            this.o(f9);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_width_ratio;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_width_ratio;
            a10 = this.a;
            f10 = a10.j;
            f9 = typedArray.getFloat(n10, f10);
            this.u(f9);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_height_ratio;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_height_ratio;
            a10 = this.a;
            f10 = a10.k;
            f9 = typedArray.getFloat(n10, f10);
            this.m(f9);
        }
        n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_tilt;
        if ((n10 = (int)(typedArray.hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_tilt;
            a10 = this.a;
            f10 = a10.n;
            float f11 = typedArray.getFloat(n10, f10);
            this.t(f11);
        }
        return this.d();
    }

    protected abstract a$b d();

    public a$b e(boolean bl) {
        this.a.p = bl;
        return this.d();
    }

    public a$b f(float f9) {
        int n8 = (int)(a$b.b(0.0f, 1.0f, f9) * 255.0f);
        a a9 = this.a;
        n8 <<= 24;
        int n9 = a9.f & 0xFFFFFF;
        a9.f = n8 |= n9;
        return this.d();
    }

    public a$b g(boolean bl) {
        this.a.o = bl;
        return this.d();
    }

    public a$b h(int n8) {
        this.a.d = n8;
        return this.d();
    }

    public a$b i(float f9) {
        IllegalArgumentException illegalArgumentException = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (f11 >= 0) {
            this.a.m = f9;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given invalid dropoff value: ");
        stringBuilder.append(f9);
        String string2 = stringBuilder.toString();
        illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public a$b j(long l8) {
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 >= 0) {
            this.a.t = l8;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given a negative duration: ");
        stringBuilder.append(l8);
        String string2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public a$b k(int n8) {
        if (n8 >= 0) {
            this.a.i = n8;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given invalid height: ");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public a$b l(int n8) {
        if (n8 >= 0) {
            this.a.h = n8;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given invalid width: ");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public a$b m(float f9) {
        IllegalArgumentException illegalArgumentException = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (f11 >= 0) {
            this.a.k = f9;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given invalid height ratio: ");
        stringBuilder.append(f9);
        String string2 = stringBuilder.toString();
        illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public a$b n(float f9) {
        int n8 = (int)(a$b.b(0.0f, 1.0f, f9) * 255.0f);
        a a9 = this.a;
        n8 <<= 24;
        int n9 = a9.e & 0xFFFFFF;
        a9.e = n8 |= n9;
        return this.d();
    }

    public a$b o(float f9) {
        IllegalArgumentException illegalArgumentException = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (f11 >= 0) {
            this.a.l = f9;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given invalid intensity value: ");
        stringBuilder.append(f9);
        String string2 = stringBuilder.toString();
        illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public a$b p(int n8) {
        this.a.r = n8;
        return this.d();
    }

    public a$b q(long l8) {
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 >= 0) {
            this.a.u = l8;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given a negative repeat delay: ");
        stringBuilder.append(l8);
        String string2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public a$b r(int n8) {
        this.a.s = n8;
        return this.d();
    }

    public a$b s(int n8) {
        this.a.g = n8;
        return this.d();
    }

    public a$b t(float f9) {
        this.a.n = f9;
        return this.d();
    }

    public a$b u(float f9) {
        IllegalArgumentException illegalArgumentException = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (f11 >= 0) {
            this.a.j = f9;
            return this.d();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given invalid width ratio: ");
        stringBuilder.append(f9);
        String string2 = stringBuilder.toString();
        illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }
}

