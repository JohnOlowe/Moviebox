/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.widget.ImageView;

abstract class PhotoViewAttachment$d {
    static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ImageView.ScaleType scaleType;
        int n10 = ImageView.ScaleType.values().length;
        int[] nArray = new int[n10];
        a = nArray;
        try {
            scaleType = ImageView.ScaleType.FIT_CENTER;
            n9 = scaleType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            scaleType = ImageView.ScaleType.FIT_START;
            n9 = scaleType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            scaleType = ImageView.ScaleType.FIT_END;
            n9 = scaleType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            scaleType = ImageView.ScaleType.FIT_XY;
            n9 = scaleType.ordinal();
            nArray[n9] = n8 = 4;
            return;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            return;
        }
    }
}

