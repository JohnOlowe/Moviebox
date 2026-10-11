/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC;

import com.transsion.moviedetailapi.bean.PostItemType;

public abstract class b$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8 = PostItemType.values().length;
        int[] nArray = new int[n8];
        try {
            int n9;
            PostItemType postItemType = PostItemType.UGC_CUSTOM;
            int n10 = postItemType.ordinal();
            nArray[n10] = n9 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

