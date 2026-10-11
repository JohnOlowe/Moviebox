/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui;

import com.transsion.player.enum.PipStatus;

public abstract class ORVideoView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        PipStatus pipStatus;
        int n10 = PipStatus.values().length;
        int[] nArray = new int[n10];
        try {
            pipStatus = PipStatus.DEFAULT;
            n9 = pipStatus.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            pipStatus = PipStatus.PIP;
            n9 = pipStatus.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            pipStatus = PipStatus.FLOAT;
            n9 = pipStatus.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

