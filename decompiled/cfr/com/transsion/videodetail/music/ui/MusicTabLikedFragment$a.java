/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.videodetail.music.bean.MusicLoopEnum;

public abstract class MusicTabLikedFragment$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        MusicLoopEnum musicLoopEnum;
        int n10 = MusicLoopEnum.values().length;
        int[] nArray = new int[n10];
        try {
            musicLoopEnum = MusicLoopEnum.NORMAL;
            n9 = musicLoopEnum.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            musicLoopEnum = MusicLoopEnum.LIST_LOOP;
            n9 = musicLoopEnum.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            musicLoopEnum = MusicLoopEnum.SINGLE_LOOP;
            n9 = musicLoopEnum.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

