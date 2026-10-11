package com.transsion.transfer.wifi.connect.adapter;

import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;

/* compiled from: source */
public final /* synthetic */ class a implements WifiP2pManager.ConnectionInfoListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DirectConnectAdapter f68014a;

    public /* synthetic */ a(DirectConnectAdapter directConnectAdapter) {
        this.f68014a = directConnectAdapter;
    }

    public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
        DirectConnectAdapter.H(this.f68014a, wifiP2pInfo);
    }
}
