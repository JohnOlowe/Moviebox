/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.player.enum.ScaleMode;

public abstract class ImmScaleView$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ScaleMode scaleMode;
        int n10 = ScaleMode.values().length;
        int[] nArray = new int[n10];
        try {
            scaleMode = ScaleMode.SCALE_TO_FILL;
            n9 = scaleMode.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            scaleMode = ScaleMode.SCALE_ASPECT_FIT;
            n9 = scaleMode.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            scaleMode = ScaleMode.SCALE_ASPECT_FILL;
            n9 = scaleMode.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

