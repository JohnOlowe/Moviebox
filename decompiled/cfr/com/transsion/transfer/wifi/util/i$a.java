/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.i;

public final class i$a
implements WifiP2pManager.ActionListener {
    i$a() {
    }

    public void onFailure(int n8) {
        g g9 = g.a;
        Object object = i.a;
        String string2 = i.a((i)object);
        String string3 = ((i)object).b(n8);
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(" --> release() --> clearLocalServices() --> onFailure() --> reason = ");
        ((StringBuilder)object).append(string3);
        string3 = ((StringBuilder)object).toString();
        g.b(g9, string3, false, 2, null);
    }

    public void onSuccess() {
        g g9 = g.a;
        String string2 = i.a(i.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> release() --> clearLocalServices() --> onSuccess()");
        string2 = stringBuilder.toString();
        g.b(g9, string2, false, 2, null);
    }
}

