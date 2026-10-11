/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import com.transsion.rewardscenter.prize.PrizeButtonState;

public abstract class k$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        PrizeButtonState prizeButtonState;
        int n10 = PrizeButtonState.values().length;
        int[] nArray = new int[n10];
        try {
            prizeButtonState = PrizeButtonState.ACTIVE;
            n9 = prizeButtonState.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            prizeButtonState = PrizeButtonState.CLAIMED;
            n9 = prizeButtonState.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            prizeButtonState = PrizeButtonState.CLAIMING;
            n9 = prizeButtonState.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

