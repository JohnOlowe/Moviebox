/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.aliyun.player.nativeclass.TrackInfo$Type;
import com.transsion.player.enum.ScaleMode;

public abstract class w$d {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        ScaleMode scaleMode;
        int n8;
        Enum enum_;
        int n9;
        int n10 = TrackInfo$Type.values().length;
        int[] nArray = new int[n10];
        int n11 = 1;
        try {
            TrackInfo$Type trackInfo$Type = TrackInfo$Type.TYPE_VIDEO;
            n9 = trackInfo$Type.ordinal();
            nArray[n9] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n9 = 2;
        try {
            enum_ = TrackInfo$Type.TYPE_AUDIO;
            n8 = enum_.ordinal();
            nArray[n8] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
        n10 = ScaleMode.values().length;
        nArray = new int[n10];
        try {
            enum_ = ScaleMode.SCALE_ASPECT_FILL;
            n8 = enum_.ordinal();
            nArray[n8] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            scaleMode = ScaleMode.SCALE_TO_FILL;
            n11 = scaleMode.ordinal();
            nArray[n11] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            scaleMode = ScaleMode.SCALE_ASPECT_FIT;
            n11 = scaleMode.ordinal();
            nArray[n11] = n9 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        b = nArray;
    }
}

