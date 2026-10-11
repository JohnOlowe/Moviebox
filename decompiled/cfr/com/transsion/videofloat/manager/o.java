/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.app.PictureInPictureParams;
import android.util.Rational;

public abstract class o {
    public static /* bridge */ /* synthetic */ PictureInPictureParams.Builder a(PictureInPictureParams.Builder builder, Rational rational) {
        return builder.setAspectRatio(rational);
    }
}

