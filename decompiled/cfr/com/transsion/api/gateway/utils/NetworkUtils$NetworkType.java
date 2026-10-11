/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

public final class NetworkUtils$NetworkType
extends Enum {
    private static final /* synthetic */ NetworkUtils$NetworkType[] $VALUES;
    public static final /* enum */ NetworkUtils$NetworkType NETWORK_2G;
    public static final /* enum */ NetworkUtils$NetworkType NETWORK_3G;
    public static final /* enum */ NetworkUtils$NetworkType NETWORK_4G;
    public static final /* enum */ NetworkUtils$NetworkType NETWORK_5G;
    public static final /* enum */ NetworkUtils$NetworkType NETWORK_ETHERNET;
    public static final /* enum */ NetworkUtils$NetworkType NETWORK_UNKNOWN;
    public static final /* enum */ NetworkUtils$NetworkType NETWORK_WIFI;

    static {
        NetworkUtils$NetworkType networkUtils$NetworkType;
        NetworkUtils$NetworkType networkUtils$NetworkType2;
        NetworkUtils$NetworkType networkUtils$NetworkType3;
        NetworkUtils$NetworkType networkUtils$NetworkType4;
        NetworkUtils$NetworkType networkUtils$NetworkType5;
        NetworkUtils$NetworkType networkUtils$NetworkType6;
        NetworkUtils$NetworkType networkUtils$NetworkType7;
        NETWORK_UNKNOWN = networkUtils$NetworkType7 = new NetworkUtils$NetworkType("NETWORK_UNKNOWN", 0);
        int n8 = 1;
        NETWORK_WIFI = networkUtils$NetworkType6 = new NetworkUtils$NetworkType("NETWORK_WIFI", n8);
        int n9 = 2;
        NETWORK_2G = networkUtils$NetworkType5 = new NetworkUtils$NetworkType("NETWORK_2G", n9);
        int n10 = 3;
        NETWORK_3G = networkUtils$NetworkType4 = new NetworkUtils$NetworkType("NETWORK_3G", n10);
        int n11 = 4;
        NETWORK_4G = networkUtils$NetworkType3 = new NetworkUtils$NetworkType("NETWORK_4G", n11);
        int n12 = 5;
        NETWORK_5G = networkUtils$NetworkType2 = new NetworkUtils$NetworkType("NETWORK_5G", n12);
        int n13 = 6;
        NETWORK_ETHERNET = networkUtils$NetworkType = new NetworkUtils$NetworkType("NETWORK_ETHERNET", n13);
        NetworkUtils$NetworkType[] networkUtils$NetworkTypeArray = new NetworkUtils$NetworkType[7];
        networkUtils$NetworkTypeArray[0] = networkUtils$NetworkType7;
        networkUtils$NetworkTypeArray[n8] = networkUtils$NetworkType6;
        networkUtils$NetworkTypeArray[n9] = networkUtils$NetworkType5;
        networkUtils$NetworkTypeArray[n10] = networkUtils$NetworkType4;
        networkUtils$NetworkTypeArray[n11] = networkUtils$NetworkType3;
        networkUtils$NetworkTypeArray[n12] = networkUtils$NetworkType2;
        networkUtils$NetworkTypeArray[n13] = networkUtils$NetworkType;
        $VALUES = networkUtils$NetworkTypeArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NetworkUtils$NetworkType() {
        void var2_-1;
        void var1_-1;
    }

    public static NetworkUtils$NetworkType valueOf(String string2) {
        return Enum.valueOf(NetworkUtils$NetworkType.class, string2);
    }

    public static NetworkUtils$NetworkType[] values() {
        return (NetworkUtils$NetworkType[])$VALUES.clone();
    }
}

