/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.widget.ImageView;

abstract class o {
    static void a(float f9, float f10, float f11) {
        float f12 = f9 == f10 ? 0 : (f9 > f10 ? 1 : -1);
        if (f12 < 0) {
            f12 = f10 == f11 ? 0 : (f10 > f11 ? 1 : -1);
            if (f12 < 0) {
                return;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
            throw illegalArgumentException;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        throw illegalArgumentException;
    }

    static int b(int n8) {
        return (n8 & 0xFF00) >> 8;
    }

    static int c(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity)context).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    static boolean d(ImageView object) {
        boolean bl;
        if ((object = ((ImageView)object).getDrawable()) != null) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    static boolean e(ImageView.ScaleType object) {
        if (object == null) {
            return false;
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (object != scaleType) {
            return true;
        }
        object = new IllegalStateException("Matrix scale type is not supported");
        throw object;
    }
}

