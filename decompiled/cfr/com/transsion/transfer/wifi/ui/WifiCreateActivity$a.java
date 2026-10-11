/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import com.transsion.transfer.wifi.create.a;
import com.transsion.transfer.wifi.ui.WifiCreateActivity;
import com.transsion.transfer.wifi.util.g;
import gv.d;

public final class WifiCreateActivity$a
implements a {
    final /* synthetic */ WifiCreateActivity a;

    WifiCreateActivity$a(WifiCreateActivity wifiCreateActivity) {
        this.a = wifiCreateActivity;
    }

    public void a(lv.a a9, long l8) {
        WifiCreateActivity.P0(this.a, a9, l8);
    }

    public void b(int n8, long l8) {
        WifiCreateActivity.O0(this.a, n8, l8);
    }

    public void onStart() {
        g g9 = g.a;
        String string2 = this.a.getClassTag();
        int n8 = this.a.hashCode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> createWifi() --> start .... --> WifiCreateActivity.hashCode() = ");
        stringBuilder.append(n8);
        string2 = stringBuilder.toString();
        g.b(g9, string2, false, 2, null);
        ((d)this.a.getMViewBinding()).h.setVisibility(0);
        ((d)this.a.getMViewBinding()).e.setImageBitmap(null);
        ((d)this.a.getMViewBinding()).b.setVisibility(8);
        ((d)this.a.getMViewBinding()).c.setVisibility(0);
    }
}

