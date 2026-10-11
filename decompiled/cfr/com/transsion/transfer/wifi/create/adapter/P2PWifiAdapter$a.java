/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import android.content.Context;
import android.net.wifi.p2p.WifiP2pManager;
import android.provider.Settings;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.i;

public final class P2PWifiAdapter$a
implements WifiP2pManager.ActionListener {
    final /* synthetic */ P2PWifiAdapter a;

    P2PWifiAdapter$a(P2PWifiAdapter p2PWifiAdapter) {
        this.a = p2PWifiAdapter;
    }

    public void onFailure(int n8) {
        g g9 = g.a;
        String string2 = this.a.b();
        String string3 = i.a.b(n8);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> setDeviceName() --> \u53cd\u5c04\u521b\u5efa --> onFailure() --> reason = ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> \u5931\u8d25\u91cd\u8bd5");
        string3 = stringBuilder.toString();
        g.b(g9, string3, false, 2, null);
        P2PWifiAdapter.p(this.a);
    }

    public void onSuccess() {
        String string2 = Settings.Global.getString(((Context)Utils.a()).getApplicationContext().getContentResolver(), "wifi_p2p_device_name");
        g g9 = g.a;
        String string3 = this.a.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> setDeviceName() --> \u53cd\u5c04\u521b\u5efa --> onSuccess() --> deviceName = ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        g.b(g9, string2, false, 2, null);
        P2PWifiAdapter.m(this.a);
    }
}

