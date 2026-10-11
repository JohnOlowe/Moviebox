/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import com.transsion.search.fragment.result.ResultType;

public abstract class SearchResultTabFragment$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ResultType resultType;
        int n10 = ResultType.values().length;
        int[] nArray = new int[n10];
        try {
            resultType = ResultType.SUBJECT;
            n9 = resultType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            resultType = ResultType.STAFF;
            n9 = resultType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            resultType = ResultType.GROUP;
            n9 = resultType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            resultType = ResultType.VERTICAL_RANK;
            n9 = resultType.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            resultType = ResultType.MORE;
            n9 = resultType.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

