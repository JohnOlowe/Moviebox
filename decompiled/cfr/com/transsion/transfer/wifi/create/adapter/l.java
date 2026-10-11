/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;

public final class l
implements WifiP2pManager.ConnectionInfoListener {
    public final /* synthetic */ P2PWifiAdapter a;
    public final /* synthetic */ WifiP2pGroup b;

    public /* synthetic */ l(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup wifiP2pGroup) {
        this.a = p2PWifiAdapter;
        this.b = wifiP2pGroup;
    }

    public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
        P2PWifiAdapter p2PWifiAdapter = this.a;
        WifiP2pGroup wifiP2pGroup = this.b;
        P2PWifiAdapter.k(p2PWifiAdapter, wifiP2pGroup, wifiP2pInfo);
    }
}

