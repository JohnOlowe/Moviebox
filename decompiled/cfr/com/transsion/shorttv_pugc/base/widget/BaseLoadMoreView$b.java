/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import com.chad.library.adapter.base.loadmore.LoadMoreStatus;

public abstract class BaseLoadMoreView$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8 = LoadMoreStatus.values().length;
        int[] nArray = new int[n8];
        try {
            int n9;
            LoadMoreStatus loadMoreStatus = LoadMoreStatus.Loading;
            int n10 = loadMoreStatus.ordinal();
            nArray[n10] = n9 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

