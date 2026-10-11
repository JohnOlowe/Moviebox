/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$createGroupQ$1$1$onSuccess$1;
import com.transsion.transfer.wifi.create.adapter.b;
import com.transsion.transfer.wifi.util.g;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class P2PWifiAdapter$createGroupQ$1$1
implements WifiP2pManager.ActionListener {
    final /* synthetic */ P2PWifiAdapter a;

    P2PWifiAdapter$createGroupQ$1$1(P2PWifiAdapter p2PWifiAdapter) {
        this.a = p2PWifiAdapter;
    }

    public void onFailure(int n8) {
        g g9 = g.a;
        String string2 = this.a.b();
        String string3 = com.transsion.transfer.wifi.util.i.a.b(n8);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> createWifiP2pGroup() --> createGroup() --> \u521b\u5efa\u7fa4\u7ec4\u5931\u8d25 -- reason = ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> \u5931\u8d25\u91cd\u8bd5");
        string3 = stringBuilder.toString();
        g.d(g9, string3, false, 2, null);
        P2PWifiAdapter.p(this.a);
    }

    public void onSuccess() {
        Object object = g.a;
        String string2 = this.a.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> createWifiP2pGroup() --> createGroup() --> onSuccess() --> \u521b\u5efa\u7fa4\u7ec4\u6210\u529f");
        string2 = stringBuilder.toString();
        stringBuilder = null;
        int n8 = 2;
        g.b((g)object, string2, false, n8, null);
        object = this.a;
        n0 n02 = ((b)object).c();
        if (n02 != null) {
            object = this.a;
            P2PWifiAdapter$createGroupQ$1$1$onSuccess$1 p2PWifiAdapter$createGroupQ$1$1$onSuccess$1 = new P2PWifiAdapter$createGroupQ$1$1$onSuccess$1((P2PWifiAdapter)object, null);
            int n9 = 3;
            i.d(n02, null, null, p2PWifiAdapter$createGroupQ$1$1$onSuccess$1, n9, null);
        }
    }
}

