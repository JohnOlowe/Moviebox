/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.bean.SubtitleAppType;

public abstract class GetInStationSubtitleListTask$download$1$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        SubtitleAppType subtitleAppType;
        int n10 = SubtitleAppType.values().length;
        int[] nArray = new int[n10];
        try {
            subtitleAppType = SubtitleAppType.NOVEL;
            n9 = subtitleAppType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            subtitleAppType = SubtitleAppType.MB;
            n9 = subtitleAppType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

