/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaTaskState;

public abstract class DadaActivateView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        DadaTaskState dadaTaskState;
        int n10 = DadaTaskState.values().length;
        int[] nArray = new int[n10];
        try {
            dadaTaskState = DadaTaskState.NORMAL;
            n9 = dadaTaskState.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            dadaTaskState = DadaTaskState.DOWNLOADING;
            n9 = dadaTaskState.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            dadaTaskState = DadaTaskState.INSTALLED;
            n9 = dadaTaskState.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            dadaTaskState = DadaTaskState.CLAIMED_STAGE1;
            n9 = dadaTaskState.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            dadaTaskState = DadaTaskState.SETTING;
            n9 = dadaTaskState.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            dadaTaskState = DadaTaskState.SET_DEFAULT;
            n9 = dadaTaskState.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            dadaTaskState = DadaTaskState.COMPLETED;
            n9 = dadaTaskState.ordinal();
            nArray[n9] = n8 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

