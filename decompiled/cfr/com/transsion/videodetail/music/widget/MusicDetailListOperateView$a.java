/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.widget;

import com.transsion.videodetail.music.bean.MusicStateEnum;

public abstract class MusicDetailListOperateView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        MusicStateEnum musicStateEnum;
        int n10 = MusicStateEnum.values().length;
        int[] nArray = new int[n10];
        try {
            musicStateEnum = MusicStateEnum.CLOSE;
            n9 = musicStateEnum.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            musicStateEnum = MusicStateEnum.OPEN;
            n9 = musicStateEnum.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            musicStateEnum = MusicStateEnum.NORMAL;
            n9 = musicStateEnum.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

