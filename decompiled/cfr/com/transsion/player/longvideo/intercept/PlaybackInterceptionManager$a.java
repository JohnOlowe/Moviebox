/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.ui.LongVodUiType;

public abstract class PlaybackInterceptionManager$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        LongVodUiType longVodUiType;
        int n10 = LongVodUiType.values().length;
        int[] nArray = new int[n10];
        try {
            longVodUiType = LongVodUiType.LAND;
            n9 = longVodUiType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            longVodUiType = LongVodUiType.PORTRAIT;
            n9 = longVodUiType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            longVodUiType = LongVodUiType.MIDDLE;
            n9 = longVodUiType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

