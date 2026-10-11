/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.adapter;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.h;

class CenterLayoutManager$a
extends h {
    public CenterLayoutManager$a(Context context) {
        super(context);
    }

    public int s(int n8, int n9, int n10, int n11, int n12) {
        n11 = (n11 - n10) / 2;
        n9 = (n9 - n8) / 2;
        return (n10 += n11) - (n8 += n9);
    }

    protected float v(DisplayMetrics displayMetrics) {
        float f9 = displayMetrics.densityDpi;
        return 100.0f / f9;
    }
}

