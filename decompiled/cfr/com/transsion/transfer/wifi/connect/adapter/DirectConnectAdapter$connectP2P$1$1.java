/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter$connectP2P$1$1$onFailure$1;
import com.transsion.transfer.wifi.util.g;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class DirectConnectAdapter$connectP2P$1$1
implements WifiP2pManager.ActionListener {
    final /* synthetic */ DirectConnectAdapter a;

    DirectConnectAdapter$connectP2P$1$1(DirectConnectAdapter directConnectAdapter) {
        this.a = directConnectAdapter;
    }

    public void onFailure(int n8) {
        g g9 = g.a;
        String string2 = this.a.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> connectP2P() --> onFailure() --> reason = ");
        stringBuilder.append(n8);
        stringBuilder.append(" --> \u91cd\u8bd5");
        Object object = stringBuilder.toString();
        string2 = null;
        int n9 = 2;
        g.d(g9, (String)object, false, n9, null);
        DirectConnectAdapter.w(this.a, false);
        object = this.a;
        n0 n02 = ((BaseWifiConnectAdapter)object).g();
        if (n02 != null) {
            object = this.a;
            DirectConnectAdapter$connectP2P$1$1$onFailure$1 directConnectAdapter$connectP2P$1$1$onFailure$1 = new DirectConnectAdapter$connectP2P$1$1$onFailure$1((DirectConnectAdapter)object, null);
            int n10 = 3;
            i.d(n02, null, null, directConnectAdapter$connectP2P$1$1$onFailure$1, n10, null);
        }
    }

    public void onSuccess() {
        g g9 = g.a;
        String string2 = this.a.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> connectP2P() --> onSuccess() --> \u7b49\u5f85\u5e7f\u64ad\u901a\u77e5");
        string2 = stringBuilder.toString();
        g.b(g9, string2, false, 2, null);
    }
}

