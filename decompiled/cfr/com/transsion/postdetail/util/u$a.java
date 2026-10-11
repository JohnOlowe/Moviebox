/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.tn.lib.util.networkinfo.NetworkType;
import com.transsion.postdetail.layer.local.LocalUiType;

public abstract class u$a {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        LocalUiType localUiType;
        int n8;
        int n9;
        Enum enum_;
        int n10;
        int n11;
        int n12 = NetworkType.values().length;
        int[] nArray = new int[n12];
        int n13 = 1;
        try {
            NetworkType networkType = NetworkType.NETWORK_WIFI;
            n11 = networkType.ordinal();
            nArray[n11] = n13;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n11 = 2;
        try {
            NetworkType networkType = NetworkType.NETWORK_5G;
            n10 = networkType.ordinal();
            nArray[n10] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n10 = 3;
        try {
            enum_ = NetworkType.NETWORK_4G;
            n9 = enum_.ordinal();
            nArray[n9] = n10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            enum_ = NetworkType.NETWORK_3G;
            n9 = enum_.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            enum_ = NetworkType.NETWORK_2G;
            n9 = enum_.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
        n12 = LocalUiType.values().length;
        nArray = new int[n12];
        try {
            enum_ = LocalUiType.LAND;
            n9 = enum_.ordinal();
            nArray[n9] = n13;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            localUiType = LocalUiType.MIDDLE;
            n13 = localUiType.ordinal();
            nArray[n13] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            localUiType = LocalUiType.PORTRAIT;
            n13 = localUiType.ordinal();
            nArray[n13] = n10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        b = nArray;
    }
}

