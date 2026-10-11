/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import com.transsion.postdetail.ui.adapter.PostAdapterFrom;

public abstract class i$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        PostAdapterFrom postAdapterFrom;
        int n10 = PostAdapterFrom.values().length;
        int[] nArray = new int[n10];
        try {
            postAdapterFrom = PostAdapterFrom.DEFAULT;
            n9 = postAdapterFrom.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postAdapterFrom = PostAdapterFrom.NEARBY;
            n9 = postAdapterFrom.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postAdapterFrom = PostAdapterFrom.DETAIL;
            n9 = postAdapterFrom.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postAdapterFrom = PostAdapterFrom.STAGGERED;
            n9 = postAdapterFrom.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

