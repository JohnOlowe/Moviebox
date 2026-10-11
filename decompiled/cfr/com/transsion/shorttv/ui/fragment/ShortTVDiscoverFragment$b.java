/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.ShortTvItemType;

public abstract class ShortTVDiscoverFragment$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ShortTvItemType shortTvItemType;
        int n10 = ShortTvItemType.values().length;
        int[] nArray = new int[n10];
        try {
            shortTvItemType = ShortTvItemType.FILTER;
            n9 = shortTvItemType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            shortTvItemType = ShortTvItemType.APPOINTMENT_LIST;
            n9 = shortTvItemType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            shortTvItemType = ShortTvItemType.CUSTOM_DATA;
            n9 = shortTvItemType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            shortTvItemType = ShortTvItemType.OP_SUBJECTS_MOVIE;
            n9 = shortTvItemType.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            shortTvItemType = ShortTvItemType.PLAY_LIST;
            n9 = shortTvItemType.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

