/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pConfig;

public abstract class g {
    public static /* bridge */ /* synthetic */ WifiP2pConfig.Builder a(WifiP2pConfig.Builder builder, int n8) {
        return builder.setGroupOperatingBand(n8);
    }
}

