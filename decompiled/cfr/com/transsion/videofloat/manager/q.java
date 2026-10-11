/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.app.PictureInPictureParams;
import android.graphics.Rect;

public abstract class q {
    public static /* bridge */ /* synthetic */ PictureInPictureParams.Builder a(PictureInPictureParams.Builder builder, Rect rect) {
        return builder.setSourceRectHint(rect);
    }
}

