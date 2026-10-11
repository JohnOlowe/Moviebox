/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import com.transsion.subtitle.helper.LocalVideoUiType;

public abstract class f$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        LocalVideoUiType localVideoUiType;
        int n10 = LocalVideoUiType.values().length;
        int[] nArray = new int[n10];
        try {
            localVideoUiType = LocalVideoUiType.MIDDLE;
            n9 = localVideoUiType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            localVideoUiType = LocalVideoUiType.LAND;
            n9 = localVideoUiType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            localVideoUiType = LocalVideoUiType.PORTRAIT;
            n9 = localVideoUiType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

