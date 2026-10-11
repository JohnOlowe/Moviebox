/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;

public final class a
implements WifiP2pManager.ConnectionInfoListener {
    public final /* synthetic */ DirectConnectAdapter a;

    public /* synthetic */ a(DirectConnectAdapter directConnectAdapter) {
        this.a = directConnectAdapter;
    }

    public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
        DirectConnectAdapter.n(this.a, wifiP2pInfo);
    }
}

