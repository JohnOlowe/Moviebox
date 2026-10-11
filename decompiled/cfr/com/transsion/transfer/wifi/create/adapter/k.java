/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;

public final class k
implements WifiP2pManager.GroupInfoListener {
    public final /* synthetic */ P2PWifiAdapter a;

    public /* synthetic */ k(P2PWifiAdapter p2PWifiAdapter) {
        this.a = p2PWifiAdapter;
    }

    public final void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
        P2PWifiAdapter.j(this.a, wifiP2pGroup);
    }
}

