/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.AdTaskState;

public abstract class StageTaskAdView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        AdTaskState adTaskState;
        int n10 = AdTaskState.values().length;
        int[] nArray = new int[n10];
        try {
            adTaskState = AdTaskState.NORMAL;
            n9 = adTaskState.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adTaskState = AdTaskState.DOWNLOADING;
            n9 = adTaskState.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adTaskState = AdTaskState.INSTALLED;
            n9 = adTaskState.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adTaskState = AdTaskState.CLAIMED_STAGE1;
            n9 = adTaskState.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adTaskState = AdTaskState.PLAYING;
            n9 = adTaskState.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adTaskState = AdTaskState.PLAYED;
            n9 = adTaskState.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adTaskState = AdTaskState.COMPLETED;
            n9 = adTaskState.ordinal();
            nArray[n9] = n8 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

