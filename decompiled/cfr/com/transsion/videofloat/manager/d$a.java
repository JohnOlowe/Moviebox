/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.bean.FloatPlayType;

public abstract class d$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        FloatPlayType floatPlayType;
        int n10 = FloatPlayType.values().length;
        int[] nArray = new int[n10];
        try {
            floatPlayType = FloatPlayType.SHORT_TV;
            n9 = floatPlayType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            floatPlayType = FloatPlayType.STREAM;
            n9 = floatPlayType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            floatPlayType = FloatPlayType.LOCAL;
            n9 = floatPlayType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

