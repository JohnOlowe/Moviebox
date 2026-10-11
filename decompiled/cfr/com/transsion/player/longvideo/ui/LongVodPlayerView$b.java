/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;

public abstract class LongVodPlayerView$b {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        LongVodContentType longVodContentType;
        int n8;
        Enum enum_;
        int n9;
        int n10 = LongVodPlayerConfigType.values().length;
        int[] nArray = new int[n10];
        int n11 = 1;
        try {
            LongVodPlayerConfigType longVodPlayerConfigType = LongVodPlayerConfigType.BITRATE;
            n9 = longVodPlayerConfigType.ordinal();
            nArray[n9] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n9 = 2;
        try {
            enum_ = LongVodPlayerConfigType.SPEED;
            n8 = enum_.ordinal();
            nArray[n8] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
        n10 = LongVodContentType.values().length;
        nArray = new int[n10];
        try {
            enum_ = LongVodContentType.SUBJECT;
            n8 = enum_.ordinal();
            nArray[n8] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            longVodContentType = LongVodContentType.UGC_VIDEO_LOCAL;
            n11 = longVodContentType.ordinal();
            nArray[n11] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            longVodContentType = LongVodContentType.UGC_VIDEO_ONLINE;
            n11 = longVodContentType.ordinal();
            nArray[n11] = n9 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        b = nArray;
    }
}

