/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.shimmer;

import android.content.res.TypedArray;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv_pugc.base.widget.shimmer.a;
import com.transsion.shorttv_pugc.base.widget.shimmer.a$b;

public class a$c
extends a$b {
    public a$c() {
        this.a.q = false;
    }

    a$c v(TypedArray typedArray) {
        int n8;
        a a9;
        super.c(typedArray);
        int n9 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_color;
        n9 = typedArray.hasValue(n9) ? 1 : 0;
        if (n9 != 0) {
            n9 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_base_color;
            a9 = this.a;
            n8 = a9.f;
            n9 = typedArray.getColor(n9, n8);
            this.x(n9);
        }
        n9 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_color;
        if ((n9 = (int)(typedArray.hasValue(n9) ? 1 : 0)) != 0) {
            n9 = R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_highlight_color;
            a9 = this.a;
            n8 = a9.e;
            int n10 = typedArray.getColor(n9, n8);
            this.y(n10);
        }
        return this.w();
    }

    protected a$c w() {
        return this;
    }

    public a$c x(int n8) {
        a a9 = this.a;
        int n9 = a9.f & 0xFF000000;
        a9.f = n8 = n8 & 0xFFFFFF | n9;
        return this.w();
    }

    public a$c y(int n8) {
        this.a.e = n8;
        return this.w();
    }
}

