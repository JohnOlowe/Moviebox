/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.transsion.home.fragment.filter.UGCFilterFragment$TabType;

public abstract class UGCFilterFragment$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        UGCFilterFragment$TabType uGCFilterFragment$TabType;
        int n10 = UGCFilterFragment$TabType.values().length;
        int[] nArray = new int[n10];
        try {
            uGCFilterFragment$TabType = UGCFilterFragment$TabType.FOR_U;
            n9 = uGCFilterFragment$TabType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            uGCFilterFragment$TabType = UGCFilterFragment$TabType.LATEST;
            n9 = uGCFilterFragment$TabType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            uGCFilterFragment$TabType = UGCFilterFragment$TabType.HOTTEST;
            n9 = uGCFilterFragment$TabType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

