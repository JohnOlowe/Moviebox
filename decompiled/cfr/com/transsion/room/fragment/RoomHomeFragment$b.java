/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.tn.lib.util.networkinfo.NetworkType;

public abstract class RoomHomeFragment$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        NetworkType networkType;
        int n10 = NetworkType.values().length;
        int[] nArray = new int[n10];
        try {
            networkType = NetworkType.NETWORK_2G;
            n9 = networkType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            networkType = NetworkType.NETWORK_3G;
            n9 = networkType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            networkType = NetworkType.NETWORK_4G;
            n9 = networkType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            networkType = NetworkType.NETWORK_5G;
            n9 = networkType.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

