/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;

public abstract class LongVdPlayerConfigDialog$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        LongVodPlayerConfigType longVodPlayerConfigType;
        int n10 = LongVodPlayerConfigType.values().length;
        int[] nArray = new int[n10];
        try {
            longVodPlayerConfigType = LongVodPlayerConfigType.SPEED;
            n9 = longVodPlayerConfigType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            longVodPlayerConfigType = LongVodPlayerConfigType.BITRATE;
            n9 = longVodPlayerConfigType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

