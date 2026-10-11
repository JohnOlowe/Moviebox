package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pManager;

/* compiled from: source */
public final /* synthetic */ class k implements WifiP2pManager.GroupInfoListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ P2PWifiAdapter f68032a;

    public /* synthetic */ k(P2PWifiAdapter p2PWifiAdapter) {
        this.f68032a = p2PWifiAdapter;
    }

    public final void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
        P2PWifiAdapter.C(this.f68032a, wifiP2pGroup);
    }
}
