/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import com.transsion.postdetail.layer.local.LocalUiType;

public abstract class a0$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        LocalUiType localUiType;
        int n10 = LocalUiType.values().length;
        int[] nArray = new int[n10];
        try {
            localUiType = LocalUiType.MIDDLE;
            n9 = localUiType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            localUiType = LocalUiType.LAND;
            n9 = localUiType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            localUiType = LocalUiType.PORTRAIT;
            n9 = localUiType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

