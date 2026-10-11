/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.bean.FloatActionType;

public abstract class VideoPipManagerImp$c {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        FloatActionType floatActionType;
        int n10 = FloatActionType.values().length;
        int[] nArray = new int[n10];
        try {
            floatActionType = FloatActionType.ICON;
            n9 = floatActionType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            floatActionType = FloatActionType.BACK;
            n9 = floatActionType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            floatActionType = FloatActionType.HOME;
            n9 = floatActionType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

