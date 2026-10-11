/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.enum.HomeTabType;

public abstract class HomeFragment$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        HomeTabType homeTabType;
        int n10 = HomeTabType.values().length;
        int[] nArray = new int[n10];
        try {
            homeTabType = HomeTabType.SUB_OPERATION;
            n9 = homeTabType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            homeTabType = HomeTabType.SUBJECT;
            n9 = homeTabType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            homeTabType = HomeTabType.H5TAB;
            n9 = homeTabType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            homeTabType = HomeTabType.TRENDING;
            n9 = homeTabType.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            homeTabType = HomeTabType.SHORT_TV_TAB;
            n9 = homeTabType.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            homeTabType = HomeTabType.SUB_ROOM;
            n9 = homeTabType.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            homeTabType = HomeTabType.TV_CHANNEL_TAB;
            n9 = homeTabType.ordinal();
            nArray[n9] = n8 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

