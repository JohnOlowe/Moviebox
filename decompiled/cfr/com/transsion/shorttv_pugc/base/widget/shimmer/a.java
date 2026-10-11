/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.shimmer;

import android.graphics.RectF;

public class a {
    final float[] a;
    final int[] b;
    final RectF c;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    float j;
    float k;
    float l;
    float m;
    float n;
    boolean o;
    boolean p;
    boolean q;
    int r;
    int s;
    long t;
    long u;

    a() {
        float f9;
        int n8;
        int n9 = 4;
        float[] fArray = new float[n9];
        this.a = fArray;
        Object object = new int[n9];
        this.b = object;
        object = new RectF;
        this.c = object;
        this.d = 0;
        this.e = n8 = -1;
        this.f = 0x4CFFFFFF;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = f9 = 1.0f;
        this.k = f9;
        this.l = 0.0f;
        this.m = 0.5f;
        this.n = 20.0f;
        n9 = 1;
        this.o = n9;
        this.p = n9;
        this.q = n9;
        this.r = n8;
        this.s = n9;
        this.t = 1000L;
    }

    int a(int n8) {
        int n9 = this.i;
        if (n9 <= 0) {
            float f9 = this.k;
            float f10 = n8;
            n9 = Math.round(f9 *= f10);
        }
        return n9;
    }

    void b() {
        int n8 = this.g;
        int n9 = 3;
        int n10 = 2;
        int n11 = 0;
        int n12 = 1;
        if (n8 != n12) {
            int n13;
            int[] nArray = this.b;
            nArray[0] = n13 = this.f;
            nArray[n12] = n11 = this.e;
            nArray[n10] = n11;
            nArray[n9] = n13;
        } else {
            int n14;
            int[] nArray = this.b;
            nArray[0] = n14 = this.e;
            nArray[n12] = n14;
            nArray[n10] = n11 = this.f;
            nArray[n9] = n11;
        }
    }

    void c() {
        int n8 = this.g;
        int n9 = 3;
        int n10 = 2;
        float f9 = 2.8E-45f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 1.0f;
        int n11 = 1;
        if (n8 != n11) {
            float[] fArray = this.a;
            float f13 = this.l;
            f13 = f12 - f13;
            float f14 = this.m;
            f13 -= f14;
            f14 = 2.0f;
            fArray[0] = f13 = Math.max(f13 / f14, 0.0f);
            fArray = this.a;
            f10 = this.l;
            f10 = f12 - f10;
            f13 = 0.001f;
            fArray[n11] = f10 = Math.max((f10 - f13) / f14, 0.0f);
            fArray = this.a;
            fArray[n10] = f10 = Math.min((this.l + f12 + f13) / f14, f12);
            fArray = this.a;
            f9 = this.l + f12;
            f10 = this.m;
            fArray[n9] = f9 = Math.min((f9 + f10) / f14, f12);
        } else {
            float[] fArray = this.a;
            fArray[0] = 0.0f;
            fArray[n11] = f10 = Math.min(this.l, f12);
            fArray = this.a;
            f10 = this.l;
            f11 = this.m;
            fArray[n10] = f10 = Math.min(f10 + f11, f12);
            fArray = this.a;
            fArray[n9] = f12;
        }
    }

    int d(int n8) {
        int n9 = this.h;
        if (n9 <= 0) {
            float f9 = this.j;
            float f10 = n8;
            n9 = Math.round(f9 *= f10);
        }
        return n9;
    }
}

