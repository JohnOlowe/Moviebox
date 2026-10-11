package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;

/* compiled from: source */
public final /* synthetic */ class l implements WifiP2pManager.ConnectionInfoListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ P2PWifiAdapter f68033a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WifiP2pGroup f68034b;

    public /* synthetic */ l(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup wifiP2pGroup) {
        this.f68033a = p2PWifiAdapter;
        this.f68034b = wifiP2pGroup;
    }

    public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
        P2PWifiAdapter.A(this.f68033a, this.f68034b, wifiP2pInfo);
    }
}
