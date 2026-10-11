/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import com.transsion.shorttv_pugc.bean.ShortTvItemType;

public abstract class d$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8 = ShortTvItemType.values().length;
        int[] nArray = new int[n8];
        try {
            int n9;
            ShortTvItemType shortTvItemType = ShortTvItemType.RANKING_MOVIE_HORIZONTAL;
            int n10 = shortTvItemType.ordinal();
            nArray[n10] = n9 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

